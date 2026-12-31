package velrondevs.endersolutions.lib.model.pipeline.transformers;

import velrondevs.endersolutions.lib.model.IVertexConsumer;
import velrondevs.endersolutions.lib.model.Quad.Vertex;
import velrondevs.endersolutions.lib.model.pipeline.IPipelineElementFactory;
import velrondevs.endersolutions.lib.model.pipeline.QuadTransformer;
import velrondevs.endersolutions.lib.vec.Cuboid6;
import net.minecraft.world.phys.AABB;

public class QuadClamper extends QuadTransformer {

    public static IPipelineElementFactory<QuadClamper> FACTORY = QuadClamper::new;

    private final Cuboid6 clampBounds = new Cuboid6();

    QuadClamper() {
        super();
    }

    public QuadClamper(IVertexConsumer parent, AABB bounds) {
        super(parent);
        clampBounds.set(bounds);
    }

    public QuadClamper(IVertexConsumer parent, Cuboid6 bounds) {
        super(parent);
        clampBounds.set(bounds);
    }

    public void setClampBounds(AABB bounds) {
        clampBounds.set(bounds);
    }

    public void setClampBounds(Cuboid6 bounds) {
        clampBounds.set(bounds);
    }

    @Override
    public boolean transform() {
        assert quad.orientation != null;
        int s = quad.orientation.ordinal() >> 1;

        quad.clamp(clampBounds);

        Vertex[] vertices = quad.vertices;
        float x1 = vertices[0].dx(s);
        float x2 = vertices[1].dx(s);
        float x3 = vertices[2].dx(s);
        float x4 = vertices[3].dx(s);

        float y1 = vertices[0].dy(s);
        float y2 = vertices[1].dy(s);
        float y3 = vertices[2].dy(s);
        float y4 = vertices[3].dy(s);

        boolean flag1 = x1 == x2 && x2 == x3 && x3 == x4;
        boolean flag2 = y1 == y2 && y2 == y3 && y3 == y4;
        return !flag1 && !flag2;
    }
}
