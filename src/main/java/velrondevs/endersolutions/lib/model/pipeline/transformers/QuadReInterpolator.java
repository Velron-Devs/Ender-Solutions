package velrondevs.endersolutions.lib.model.pipeline.transformers;

import velrondevs.endersolutions.lib.math.InterpHelper;
import velrondevs.endersolutions.lib.model.CachedFormat;
import velrondevs.endersolutions.lib.model.Quad;
import velrondevs.endersolutions.lib.model.Quad.Vertex;
import velrondevs.endersolutions.lib.model.pipeline.IPipelineElementFactory;
import velrondevs.endersolutions.lib.model.pipeline.QuadTransformer;

public class QuadReInterpolator extends QuadTransformer {

    public static final IPipelineElementFactory<QuadReInterpolator> FACTORY = QuadReInterpolator::new;

    private final Quad interpCache = new Quad();
    private final InterpHelper interpHelper = new InterpHelper();

    QuadReInterpolator() {
        super();
    }

    @Override
    public void reset(CachedFormat format) {
        super.reset(format);
        interpCache.reset(format);
    }

    @Override
    public void setInputQuad(Quad quad) {
        super.setInputQuad(quad);
        assert quad.orientation != null;
        quad.resetInterp(interpHelper, quad.orientation.ordinal() >> 1);
    }

    @Override
    public boolean transform() {
        assert quad.orientation != null;
        int s = quad.orientation.ordinal() >> 1;
        if (format.hasColor || format.hasUV || format.hasLightMap) {
            interpCache.copyFrom(quad);
            interpHelper.setup();
            for (Vertex v : quad.vertices) {
                interpHelper.locate(v.dx(s), v.dy(s));
                if (format.hasColor) {
                    v.interpColorFrom(interpHelper, interpCache.vertices);
                }
                if (format.hasUV) {
                    v.interpUVFrom(interpHelper, interpCache.vertices);
                }
                if (format.hasLightMap) {
                    v.interpLightMapFrom(interpHelper, interpCache.vertices);
                }
            }
        }
        return true;
    }
}
