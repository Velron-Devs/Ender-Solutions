package velrondevs.endersolutions.lib.render;

import velrondevs.endersolutions.lib.colour.Colour;
import velrondevs.endersolutions.lib.colour.ColourRGBA;
import velrondevs.endersolutions.lib.model.CachedFormat;
import velrondevs.endersolutions.lib.render.buffer.ISpriteAwareVertexConsumer;
import velrondevs.endersolutions.lib.render.buffer.TransformingVertexConsumer;
import velrondevs.endersolutions.lib.render.lighting.LC;
import velrondevs.endersolutions.lib.render.lighting.LightMatrix;
import velrondevs.endersolutions.lib.render.lighting.PlanarLightModel;
import velrondevs.endersolutions.lib.render.pipeline.ESRenderPipeline;
import velrondevs.endersolutions.lib.render.pipeline.IVertexOperation;
import velrondevs.endersolutions.lib.render.pipeline.IVertexSource;
import velrondevs.endersolutions.lib.render.pipeline.VertexAttribute;
import velrondevs.endersolutions.lib.render.pipeline.attribute.*;
import velrondevs.endersolutions.lib.vec.Matrix4;
import velrondevs.endersolutions.lib.vec.Vector3;
import velrondevs.endersolutions.lib.vec.Vertex5;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import com.mojang.renderpearl.api.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Minecraft;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.client.renderer.block.FluidModel;
import net.neoforged.neoforge.client.fluid.FluidTintSource;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Function;

import static java.util.Objects.requireNonNull;

public class ESRenderState {

    private static final ThreadLocal<ESRenderState> instances = ThreadLocal.withInitial(ESRenderState::new);

    public final VertexAttribute<Vector3[]> normalAttrib = new NormalAttribute();
    public final VertexAttribute<int[]> colourAttrib = new ColourAttribute();
    public final VertexAttribute<int[]> lightingAttrib = new LightingAttribute();
    public final VertexAttribute<int[]> sideAttrib = new SideAttribute();
    public final VertexAttribute<LC[]> lightCoordAttrib = new LightCoordAttribute();

    public @Nullable IVertexSource model;
    public int firstVertexIndex;
    public int lastVertexIndex;
    public int vertexIndex;
    public ESRenderPipeline pipeline;
    public @Nullable VertexConsumer r;
    public @Nullable VertexFormat fmt;
    public @Nullable CachedFormat cFmt;

    public int baseColour;
    public int alphaOverride;
    public boolean computeLighting;
    public LightMatrix lightMatrix = new LightMatrix();

    @Deprecated (forRemoval = true)
    public boolean hackyReallyDontComputeLighting;

    public final Vertex5 vert = new Vertex5();
    public final Vector3 normal = new Vector3();
    public int colour;
    public int brightness;
    public int overlay;
    public float lineWidth = 1F;

    public int side;
    public LC lc = new LC();
    public @Nullable TextureAtlasSprite sprite;

    private ESRenderState() {
        pipeline = new ESRenderPipeline(this);
    }

    public static ESRenderState instance() {
        return instances.get();
    }

    public void bind(BufferBuilder r) {
        bind(r, r.format);
    }

    public void bind(VertexConsumer consumer, VertexFormat format) {
        r = consumer;
        fmt = format;
        cFmt = CachedFormat.lookup(format);
    }

    public void bind(RenderType renderType, Function<RenderType, VertexConsumer> source) {
        bind(source.apply(renderType), renderType.format());
    }

    public void bind(RenderType renderType, Function<RenderType, VertexConsumer> source, PoseStack mStack) {
        bind(new TransformingVertexConsumer(source.apply(renderType), mStack), renderType.format());
    }

    public void bind(RenderType renderType, Function<RenderType, VertexConsumer> getter, Matrix4 mat) {
        bind(new TransformingVertexConsumer(getter.apply(renderType), mat), renderType.format());
    }

    public void reset() {
        model = null;
        pipeline.reset();
        computeLighting = !hackyReallyDontComputeLighting;
        colour = baseColour = alphaOverride = -1;
    }

    public void preRenderWorld(BlockAndLightGetter world, BlockPos pos) {
        this.reset();
        this.colour = 0xFFFFFFFF;
        this.setBrightness(world, pos);
    }

    public void setPipeline(IVertexOperation... ops) {
        pipeline.setPipeline(ops);
    }

    public void setPipeline(IVertexSource model, int start, int end, IVertexOperation... ops) {
        pipeline.reset();
        setModel(model, start, end);
        pipeline.setPipeline(ops);
    }

    public void bindModel(IVertexSource model) {
        if (this.model != model) {
            this.model = model;
            pipeline.rebuild();
        }
    }

    public void setModel(IVertexSource source) {
        setModel(source, 0, source.getVertexCount());
    }

    public void setModel(IVertexSource source, int start, int end) {
        bindModel(source);
        setVertexRange(start, end);
    }

    public void setVertexRange(int start, int end) {
        firstVertexIndex = start;
        lastVertexIndex = end;
    }

    public void render(IVertexOperation... ops) {
        setPipeline(ops);
        render();
    }

    public void render() {
        if (r == null) throw new IllegalStateException("VertexConsumer is not bound.");
        if (fmt == null) throw new IllegalStateException("VertexFormat is not bound?");
        if (model == null) throw new IllegalStateException("Model is not set.");

        Vertex5[] verts = model.getVertices();
        for (vertexIndex = firstVertexIndex; vertexIndex < lastVertexIndex; vertexIndex++) {
            model.prepareVertex(this);
            vert.set(verts[vertexIndex]);
            runPipeline();
            writeVert();
        }
    }

    public void runPipeline() {
        pipeline.operate();
    }

    public void writeVert() {
        assert r != null;
        assert fmt != null;
        assert cFmt != null;
        if (sprite != null && r instanceof ISpriteAwareVertexConsumer cons) {
            cons.sprite(sprite);
        }
        List<VertexFormatElement> elements = fmt.getElements();
        r.addVertex((float) vert.vec.x, (float) vert.vec.y, (float) vert.vec.z);
        for (VertexFormatElement fmte : elements) {
            String name = fmte.name();
            if (DefaultVertexFormat.POSITION_SEMANTIC_NAME.equals(name)) {
                continue;
            } else if (DefaultVertexFormat.UV0_SEMANTIC_NAME.equals(name)) {
                r.setUv((float) vert.uv.u, (float) vert.uv.v);
            } else if (DefaultVertexFormat.UV1_SEMANTIC_NAME.equals(name)) {
                r.setOverlay(overlay);
            } else if (DefaultVertexFormat.UV2_SEMANTIC_NAME.equals(name)) {
                r.setLight(brightness);
            } else if (DefaultVertexFormat.COLOR_SEMANTIC_NAME.equals(name)) {
                r.setColor(colour >>> 24, colour >> 16 & 0xFF, colour >> 8 & 0xFF, alphaOverride >= 0 ? alphaOverride : colour & 0xFF);
            } else if (DefaultVertexFormat.NORMAL_SEMANTIC_NAME.equals(name)) {
                r.setNormal((float) normal.x, (float) normal.y, (float) normal.z);
            } else if (DefaultVertexFormat.LINE_WIDTH_SEMANTIC_NAME.equals(name)) {
                r.setLineWidth(lineWidth);
            } else {
                throw new UnsupportedOperationException("Generic vertex format element: " + fmte);
            }
        }
    }

    public void setBrightness(BlockAndLightGetter world, BlockPos pos) {
        brightness = LightCoordsUtil.getLightCoords(world, pos);
    }

    public void setBrightness(Entity entity, float frameDelta) {
        brightness = Minecraft.getInstance().getEntityRenderDispatcher().getPackedLightCoords(entity, frameDelta);
    }

    public void setFluidColour(FluidStack fluidStack) {
        setFluidColour(fluidStack, 0xFF);
    }

    public void setFluidColour(FluidStack fluidStack, int alpha) {
        FluidModel model = Minecraft.getInstance().getModelManager().getFluidStateModelSet().get(fluidStack.getFluid().defaultFluidState());
        FluidTintSource tintSource = model.fluidTintSource();
        int tint = tintSource != null ? tintSource.colorAsStack(fluidStack) : 0xFFFFFF;
        this.baseColour = tint << 8 | alpha;
    }

    public void setColour(Colour colour) {
        this.colour = colour.rgba();
    }

    public ColourRGBA getColour() {
        return new ColourRGBA(colour);
    }

    public VertexConsumer getConsumer() {
        return requireNonNull(r, "VertexConsumer is not bound.");
    }

    public VertexFormat getVertexFormat() {
        return requireNonNull(fmt, "VertexFormat is not bound.");
    }
}
