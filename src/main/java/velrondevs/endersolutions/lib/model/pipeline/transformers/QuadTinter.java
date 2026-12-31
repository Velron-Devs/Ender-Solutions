package velrondevs.endersolutions.lib.model.pipeline.transformers;

import velrondevs.endersolutions.lib.model.IVertexConsumer;
import velrondevs.endersolutions.lib.model.Quad.Vertex;
import velrondevs.endersolutions.lib.model.pipeline.IPipelineElementFactory;
import velrondevs.endersolutions.lib.model.pipeline.QuadTransformer;

public class QuadTinter extends QuadTransformer {

    public static final IPipelineElementFactory<QuadTinter> FACTORY = QuadTinter::new;

    private int tint;

    QuadTinter() {
        super();
    }

    public QuadTinter(IVertexConsumer consumer, int tint) {
        super(consumer);
        this.tint = tint;
    }

    public QuadTinter setTint(int tint) {
        this.tint = tint;
        return this;
    }

    @Override
    public boolean transform() {
        quad.tintIndex = -1;
        if (format.hasColor) {
            float r = (tint >> 0x10 & 0xFF) / 255F;
            float g = (tint >> 0x08 & 0xFF) / 255F;
            float b = (tint & 0xFF) / 255F;
            for (Vertex v : quad.vertices) {
                v.color()[0] *= r;
                v.color()[1] *= g;
                v.color()[2] *= b;
            }
        }
        return true;
    }
}
