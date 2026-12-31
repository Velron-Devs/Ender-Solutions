package velrondevs.endersolutions.lib.model.pipeline;

import velrondevs.endersolutions.lib.model.CachedFormat;
import velrondevs.endersolutions.lib.model.IVertexConsumer;
import velrondevs.endersolutions.lib.model.Quad;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class BakedPipeline implements IVertexConsumer {

    private final PipelineElement<?>[] elements;
    private final Map<String, PipelineElement<?>> nameLookup;
    private @Nullable IPipelineConsumer first;

    private final Quad unpacker = new Quad();

    private BakedPipeline(PipelineElement<?>[] elements) {
        this.elements = elements;
        nameLookup = Arrays.stream(elements).collect(Collectors.toMap(e -> e.name, e -> e));
    }

    public static Builder builder() {
        return new Builder();
    }

    public void reset(VertexFormat format) {
        reset(CachedFormat.lookup(format));
    }

    public void reset(CachedFormat format) {
        unpacker.reset(format);
        for (PipelineElement<?> element : elements) {
            element.reset(format);
        }
        first = null;
    }

    public <T extends IPipelineConsumer> T getElement(String name, Class<T> clazz) {
        PipelineElement<?> element = nameLookup.get(name);
        if (element != null) {
            if (!clazz.isAssignableFrom(element.consumer.getClass())) {
                throw new IllegalArgumentException("Element with name " + name + " is not assignable from reference class.");
            }
            return clazz.cast(element.consumer);
        }
        throw new IllegalArgumentException("Element with name " + name + " does not exist.");
    }

    public void enableElement(String name) {
        setElementState(name, true);
    }

    public void disableElement(String name) {
        setElementState(name, false);
    }

    public void setElementState(String name, boolean enabled) {
        PipelineElement<?> element = nameLookup.get(name);
        if (element != null) {
            element.isEnabled = enabled;
            return;
        }
        throw new IllegalArgumentException("Element with name " + name + " does not exist.");
    }

    public void prepare(IVertexConsumer collector) {
        if (elements.length == 0) throw new IllegalStateException("No elements in the pipeline.");

        IPipelineConsumer next = null;
        for (PipelineElement<?> element : elements) {
            if (element.isEnabled) {
                if (first == null) {
                    first = element.consumer;
                } else {
                    assert next != null;
                    next.setParent(element.consumer);
                }
                next = element.consumer;
            }
        }
        assert next != null;
        next.setParent(collector);
    }

    @Override
    public VertexFormat getVertexFormat() {
        check();
        assert first != null;
        return first.getVertexFormat();
    }

    @Override
    public void setQuadTint(int tint) {
        check();
        unpacker.setQuadTint(tint);
    }

    @Override
    public void setQuadOrientation(Direction orientation) {
        check();
        unpacker.setQuadOrientation(orientation);
    }

    @Override
    public void setApplyDiffuseLighting(boolean diffuse) {
        check();
        unpacker.setApplyDiffuseLighting(diffuse);
    }

    @Override
    public void setTexture(TextureAtlasSprite texture) {
        check();
        unpacker.setTexture(texture);
    }

    @Override
    public void put(int element, float... data) {
        check();
        unpacker.put(element, data);
        if (unpacker.full) {
            onFull();
        }
    }

    @Override
    public void put(Quad quad) {
        check();
        unpacker.put(quad);
    }

    private void check() {
        if (first == null) {
            throw new IllegalStateException("Pipeline used before prepare was called.");
        }
    }

    private void onFull() {
        assert first != null;
        first.setInputQuad(unpacker);
        first.put(unpacker);
    }

    public static class PipelineElement<T extends IPipelineConsumer> {

        public final String name;
        public final boolean defaultState;
        public final T consumer;
        public boolean isEnabled;

        public PipelineElement(String name, boolean defaultState, T consumer) {
            this.name = name;
            this.defaultState = defaultState;
            this.consumer = consumer;
        }

        public void reset(CachedFormat format) {
            isEnabled = defaultState;
            consumer.setParent(null);
            consumer.reset(format);
        }
    }

    public static class Builder {

        private final LinkedList<PipelineElement<?>> elements = new LinkedList<>();

        public Builder addFirst(String name, IPipelineElementFactory<?> factory) {
            return addFirst(name, factory, true);
        }

        public Builder addFirst(String name, IPipelineElementFactory<?> factory, boolean defaultState) {
            return addFirst(name, factory, defaultState, e -> {
            });
        }

        public <T extends IPipelineConsumer> Builder addFirst(String name, IPipelineElementFactory<T> factory, boolean defaultState, Consumer<T> defaultsSetter) {
            PipelineElement<T> element = makeElement(name, factory, defaultState);
            defaultsSetter.accept(element.consumer);
            elements.addFirst(element);
            return this;
        }

        public Builder addElement(String name, IPipelineElementFactory<?> factory) {
            return addElement(name, factory, true);
        }

        public Builder addElement(String name, IPipelineElementFactory<?> factory, boolean defaultState) {
            return addElement(name, factory, defaultState, e -> {
            });
        }

        public <T extends IPipelineConsumer> Builder addElement(String name, IPipelineElementFactory<T> factory, boolean defaultState, Consumer<T> defaultsSetter) {
            PipelineElement<T> element = makeElement(name, factory, defaultState);
            defaultsSetter.accept(element.consumer);
            elements.add(element);
            return this;
        }

        private <T extends IPipelineConsumer> PipelineElement<T> makeElement(String name, IPipelineElementFactory<T> factory, boolean defaultState) {
            if (elements.stream().anyMatch(p -> p.name.equals(name))) {
                throw new IllegalArgumentException("Unable to add element with duplicate name: " + name);
            }
            return new PipelineElement<>(name, defaultState, factory.create());
        }

        public BakedPipeline build() {
            return new BakedPipeline(elements.toArray(new PipelineElement[0]));
        }
    }
}
