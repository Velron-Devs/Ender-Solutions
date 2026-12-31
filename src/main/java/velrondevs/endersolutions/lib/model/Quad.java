package velrondevs.endersolutions.lib.model;

import velrondevs.endersolutions.lib.math.InterpHelper;
import velrondevs.endersolutions.lib.math.MathHelper;
import velrondevs.endersolutions.lib.util.VertexUtils;
import velrondevs.endersolutions.lib.vec.Cuboid6;
import velrondevs.endersolutions.lib.vec.Vector3;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import static java.util.Objects.requireNonNull;

public class Quad implements IVertexProducer, IVertexConsumer {

    private @Nullable CachedFormat format;

    public int tintIndex = -1;
    public @Nullable Direction orientation;
    public boolean diffuseLighting = true;
    public @Nullable TextureAtlasSprite sprite;

    public Vertex[] vertices = new Vertex[4];
    public boolean full;

    private int vertexIndex = 0;

    private final Vector3 v1 = new Vector3();
    private final Vector3 v2 = new Vector3();
    private final Vector3 t = new Vector3();
    private final Cuboid6 c = new Cuboid6();

    public Quad() {
    }

    public Quad(CachedFormat format) {
        this.format = format;
    }

    public final CachedFormat format() {
        return requireNonNull(format, "Quad does not have a format assigned yet.");
    }

    @Override
    public VertexFormat getVertexFormat() {
        return format().format;
    }

    @Override
    public void setQuadTint(int tint) {
        tintIndex = tint;
    }

    @Override
    public void setQuadOrientation(Direction orientation) {
        this.orientation = orientation;
    }

    @Override
    public void setApplyDiffuseLighting(boolean diffuse) {
        diffuseLighting = diffuse;
    }

    @Override
    public void setTexture(TextureAtlasSprite texture) {
        sprite = texture;
    }

    @Override
    public void put(int element, float... data) {
        if (full) {
            throw new RuntimeException("Unable to add data when full.");
        }
        Vertex v = vertices[vertexIndex];
        if (v == null) {
            v = new Vertex(format());
            vertices[vertexIndex] = v;
        }
        System.arraycopy(data, 0, v.raw[element], 0, data.length);
        if (element == (format().elementCount - 1)) {
            vertexIndex++;
            if (vertexIndex == 4) {
                vertexIndex = 0;
                full = true;
                if (orientation == null) {
                    calculateOrientation(false);
                }
            }
        }
    }

    @Override
    public void put(Quad quad) {
        copyFrom(quad);
    }

    @Override
    public void pipe(IVertexConsumer consumer) {
        if (consumer instanceof IVertexConsumer) {
            consumer.put(this);
        } else {
            consumer.setQuadTint(tintIndex);
            consumer.setQuadOrientation(orientation);
            consumer.setApplyDiffuseLighting(diffuseLighting);
            consumer.setTexture(sprite);
            for (Vertex v : vertices) {
                for (int e = 0; e < format.elementCount; e++) {
                    consumer.put(e, v.raw[e]);
                }
            }
        }
    }

    public InterpHelper resetInterp(InterpHelper helper, int s) {
        helper.reset(
                vertices[0].dx(s), vertices[0].dy(s),
                vertices[1].dx(s), vertices[1].dy(s),
                vertices[2].dx(s), vertices[2].dy(s),
                vertices[3].dx(s), vertices[3].dy(s)
        );
        return helper;
    }

    public void clamp(AABB bb) {
        clamp(c.set(bb));
    }

    public void clamp(Cuboid6 cuboid) {
        for (Vertex vertex : vertices) {
            float[] vec = vertex.vec();
            vec[0] = (float) MathHelper.clip(vec[0], cuboid.min.x, cuboid.max.x);
            vec[1] = (float) MathHelper.clip(vec[1], cuboid.min.y, cuboid.max.y);
            vec[2] = (float) MathHelper.clip(vec[2], cuboid.min.z, cuboid.max.z);
        }
        calculateOrientation(true);
    }

    public void calculateOrientation(boolean setNormal) {
        v1.set(vertices[3].vec()).subtract(t.set(vertices[1].vec()));
        v2.set(vertices[2].vec()).subtract(t.set(vertices[0].vec()));

        Vector3 normal = v2.crossProduct(v1).normalize();

        if (format().hasNormal && setNormal) {
            for (Vertex vertex : vertices) {
                vertex.normal()[0] = (float) normal.x;
                vertex.normal()[1] = (float) normal.y;
                vertex.normal()[2] = (float) normal.z;
                vertex.normal()[3] = 0;
            }
        }
        orientation = Direction.getNearest(normal.x, normal.y, normal.z);
    }

    public Quad copy() {
        if (!full) {
            throw new RuntimeException("Only copying full quads is supported.");
        }
        Quad quad = new Quad(format());
        quad.tintIndex = tintIndex;
        quad.orientation = orientation;
        quad.diffuseLighting = diffuseLighting;
        quad.sprite = sprite;
        quad.full = true;
        for (int i = 0; i < 4; i++) {
            quad.vertices[i] = vertices[i].copy();
        }
        return quad;
    }

    public Quad copyFrom(Quad quad) {
        tintIndex = quad.tintIndex;
        orientation = quad.orientation;
        diffuseLighting = quad.diffuseLighting;
        sprite = quad.sprite;
        full = quad.full;
        for (int v = 0; v < 4; v++) {
            for (int e = 0; e < format().elementCount; e++) {
                System.arraycopy(quad.vertices[v].raw[e], 0, vertices[v].raw[e], 0, 4);
            }
        }
        return this;
    }

    public void reset(CachedFormat format) {
        this.format = format;
        tintIndex = -1;
        orientation = null;
        diffuseLighting = true;
        sprite = null;
        for (int i = 0; i < vertices.length; i++) {
            Vertex v = vertices[i];
            if (v == null) {
                vertices[i] = v = new Vertex(format);
            }
            v.reset(format);
        }
        vertexIndex = 0;
        full = false;
    }

    public void rewind() {
        vertexIndex = 0;
        full = false;
    }

    public BakedQuad bake() {
        int[] packedData = new int[format().format.getVertexSize()];
        for (int v = 0; v < 4; v++) {
            for (int e = 0; e < format().elementCount; e++) {
                VertexUtils.pack(vertices[v].raw[e], packedData, format().format, v, e);
            }
        }

        return makeQuad(packedData);
    }

    private BakedQuad makeQuad(int[] packedData) {
        if (format().format != DefaultVertexFormat.BLOCK) {
            throw new IllegalStateException("Unable to bake this quad to the specified format. " + format().format);
        }
        requireNonNull(orientation, "Quad requires an orientation.");
        requireNonNull(sprite, "Quad requires a sprite.");
        return new BakedQuad(packedData, tintIndex, orientation, sprite, diffuseLighting);
    }

    public static class Vertex {

        public CachedFormat format;

        public float[][] raw;

        private float @Nullable [] vec;
        private float @Nullable [] normal;
        private float @Nullable [] color;
        private float @Nullable [] uv;
        private float @Nullable [] overlay;
        private float @Nullable [] lightmap;

        public Vertex(CachedFormat format) {
            this.format = format;
            raw = new float[format.elementCount][4];
            preProcess();
        }

        public Vertex(Vertex other) {
            format = other.format;
            raw = other.raw.clone();
            for (int v = 0; v < format.elementCount; v++) {
                raw[v] = other.raw[v].clone();
            }
            preProcess();
        }

        public void preProcess() {
            if (format.hasPosition) {
                vec = raw[format.positionIndex];
            }
            if (format.hasNormal) {
                normal = raw[format.normalIndex];
            }
            if (format.hasColor) {
                color = raw[format.colorIndex];
            }
            if (format.hasUV) {
                uv = raw[format.uvIndex];
            }
            if (format.hasOverlay) {
                overlay = raw[format.overlayIndex];
            }
            if (format.hasLightMap) {
                lightmap = raw[format.lightMapIndex];
            }
        }

        public final float[] vec() { return requireNonNull(vec, "Vertex does not have the position element.");}
        public final float[] normal() { return requireNonNull(normal, "Vertex does not have the normal element.");}
        public final float[] color() { return requireNonNull(color, "Vertex does not have the colour element.");}
        public final float[] uv() { return requireNonNull(uv, "Vertex does not have the uv element.");}
        public final float[] overlay() { return requireNonNull(overlay, "Vertex does not have the overlay element.");}
        public final float[] lightmap() { return requireNonNull(lightmap, "Vertex does not have the lightmap element.");}

        public float dx(int s) {
            if (s <= 1) {
                return vec()[0];
            } else {
                return vec()[2];
            }
        }

        public float dy(int s) {
            if (s > 0) {
                return vec()[1];
            } else {
                return vec()[2];
            }
        }

        public Vertex interpColorFrom(InterpHelper interpHelper, Vertex[] others) {
            for (int e = 0; e < 4; e++) {
                float p1 = others[0].color()[e];
                float p2 = others[1].color()[e];
                float p3 = others[2].color()[e];
                float p4 = others[3].color()[e];
                if (p1 != p2 || p2 != p3 || p3 != p4) {
                    color()[e] = interpHelper.interpolate(p1, p2, p3, p4);
                }
            }
            return this;
        }

        public Vertex interpUVFrom(InterpHelper interpHelper, Vertex[] others) {
            for (int e = 0; e < 2; e++) {
                float p1 = others[0].uv()[e];
                float p2 = others[1].uv()[e];
                float p3 = others[2].uv()[e];
                float p4 = others[3].uv()[e];
                if (p1 != p2 || p2 != p3 || p3 != p4) {
                    uv()[e] = interpHelper.interpolate(p1, p2, p3, p4);
                }
            }
            return this;
        }

        public Vertex interpLightMapFrom(InterpHelper interpHelper, Vertex[] others) {
            for (int e = 0; e < 2; e++) {
                float p1 = others[0].lightmap()[e];
                float p2 = others[1].lightmap()[e];
                float p3 = others[2].lightmap()[e];
                float p4 = others[3].lightmap()[e];
                if (p1 != p2 || p2 != p3 || p3 != p4) {
                    lightmap()[e] = interpHelper.interpolate(p1, p2, p3, p4);
                }
            }
            return this;
        }

        public Vertex copy() {
            return new Vertex(this);
        }

        public void reset(CachedFormat format) {
            if (!this.format.equals(format) && format.elementCount > raw.length) {
                raw = new float[format.elementCount][4];
            }
            this.format = format;

            vec = null;
            normal = null;
            color = null;
            uv = null;
            lightmap = null;

            preProcess();
        }
    }
}
