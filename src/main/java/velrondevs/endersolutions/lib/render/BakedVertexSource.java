package velrondevs.endersolutions.lib.render;

import velrondevs.endersolutions.lib.colour.Colour;
import velrondevs.endersolutions.lib.model.CachedFormat;
import velrondevs.endersolutions.lib.model.IVertexConsumer;
import velrondevs.endersolutions.lib.model.Quad;
import velrondevs.endersolutions.lib.render.lighting.LC;
import velrondevs.endersolutions.lib.render.pipeline.IVertexSource;
import velrondevs.endersolutions.lib.render.pipeline.attribute.AttributeKey;
import velrondevs.endersolutions.lib.render.pipeline.attribute.AttributeKey.AttributeKeyRegistry;
import velrondevs.endersolutions.lib.render.pipeline.attribute.ColourAttribute;
import velrondevs.endersolutions.lib.render.pipeline.attribute.LightCoordAttribute;
import velrondevs.endersolutions.lib.render.pipeline.attribute.NormalAttribute;
import velrondevs.endersolutions.lib.vec.Vector3;
import velrondevs.endersolutions.lib.vec.Vertex5;
import com.google.common.annotations.VisibleForTesting;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;

import java.util.Arrays;
import java.util.function.Supplier;

import static velrondevs.endersolutions.lib.quack.util.SneakyUtils.unsafeCast;

public class BakedVertexSource implements IVertexSource, IVertexConsumer {

    private static final ThreadLocal<BakedVertexSource> instances = ThreadLocal.withInitial(BakedVertexSource::new);

    private final Quad unpacker = new Quad(CachedFormat.lookup(DefaultVertexFormat.BLOCK));

    private int vertexIndex = 0;
    private Vertex5[] vertices = new Vertex5[0];
    private Object[] attributes = new Object[0];
    private TextureAtlasSprite[] sprites = new TextureAtlasSprite[0];

    @VisibleForTesting
    BakedVertexSource() {
        ensureAttr(AttributeKeyRegistry.numAttributes() - 1);
        ensureSpace(24);
    }

    public static BakedVertexSource instance() {
        return instances.get();
    }

    @Override
    public Vertex5[] getVertices() {
        return vertices;
    }

    @Override
    public int getVertexCount() {
        return vertexIndex;
    }

    @Override
    public <T> T getAttribute(AttributeKey<T> attr) {
        ensureAttr(attr.attributeKeyIndex);
        return unsafeCast(attributes[attr.attributeKeyIndex]);
    }

    @Override
    public boolean hasAttribute(AttributeKey<?> attr) {
        return attr == NormalAttribute.attributeKey || attr == ColourAttribute.attributeKey || attr == LightCoordAttribute.attributeKey;
    }

    @Override
    public void prepareVertex(ESRenderState ccrs) {
        ccrs.sprite = sprites[ccrs.vertexIndex];
    }

    public void reset() {
        reset(CachedFormat.lookup(DefaultVertexFormat.BLOCK));
    }

    public void reset(CachedFormat format) {
        vertexIndex = 0;
        unpacker.reset(format);
    }

    @Deprecated(forRemoval = true, since = "1.18.2")
    public int availableVertices() {
        return vertexIndex;
    }

    private void onFull() {
        ensureSpace(getVertexCount() + 4);
        for (int i = 0; i < 4; i++) {
            int v = vertexIndex++;
            Quad.Vertex vertex = unpacker.vertices[i];
            Vertex5 vertex5 = vertices[v];
            vertex5.vec.set(vertex.vec());
            vertex5.uv.set(vertex.uv());

            Vector3 normal = getAttr(NormalAttribute.attributeKey)[v];
            normal.set(vertex.normal());
            getAttr(LightCoordAttribute.attributeKey)[v].compute(vertex5.vec, normal);

            getAttr(ColourAttribute.attributeKey)[v] = Colour.packRGBA(vertex.color());

            sprites[v] = unpacker.sprite;
        }
        unpacker.rewind();
    }

    private void ensureAttr(int aIdx) {
        if (attributes.length <= aIdx) {
            attributes = Arrays.copyOf(attributes, aIdx + 1);
        }
    }

    @VisibleForTesting
    void ensureSpace(int numVertices) {
        if (vertices.length < numVertices) {
            int prevLen = vertices.length;
            int fillStart = vertexIndex;
            vertices = Arrays.copyOf(vertices, numVertices);
            fill(vertices, fillStart, numVertices, Vertex5::new);
            for (int aIdx = 0; aIdx < attributes.length; aIdx++) {
                Object attr = attributes[aIdx];
                AttributeKey<?> key = AttributeKeyRegistry.getAttributeKey(aIdx);
                if (attr == null) {
                    attr = key.createDefault(numVertices);
                } else {
                    attr = key.copy(unsafeCast(attr), numVertices);
                }
                attributes[aIdx] = attr;
                if (key == NormalAttribute.attributeKey) {
                    fill((Object[]) attr, fillStart, numVertices, Vector3::new);
                } else if (key == LightCoordAttribute.attributeKey) {
                    fill((Object[]) attr, fillStart, numVertices, LC::new);
                }
            }
            sprites = Arrays.copyOf(sprites, numVertices);
        }
    }

    private <T> T getAttr(AttributeKey<T> key) {
        return unsafeCast(attributes[key.attributeKeyIndex]);
    }

    @Override
    public void put(Quad quad) {
        unpacker.put(quad);
        onFull();
    }

    @Override
    public void put(int element, float... data) {
        unpacker.put(element, data);
        if (unpacker.full) {
            onFull();
        }
    }

    @Override public VertexFormat getVertexFormat() { return DefaultVertexFormat.BLOCK; }
    @Override public void setQuadTint(int tint) { unpacker.setQuadTint(tint); }
    @Override public void setQuadOrientation(Direction orientation) { unpacker.setQuadOrientation(orientation); }
    @Override public void setApplyDiffuseLighting(boolean diffuse) { unpacker.setApplyDiffuseLighting(diffuse); }
    @Override public void setTexture(TextureAtlasSprite texture) { unpacker.setTexture(texture); }

    private static void fill(Object[] arr, int start, int end, Supplier<Object> supplier) {
        for (int i = start; i < end; i++) {
            arr[i] = supplier.get();
        }
    }
}
