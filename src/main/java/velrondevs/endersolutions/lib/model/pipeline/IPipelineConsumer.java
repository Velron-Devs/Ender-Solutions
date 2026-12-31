package velrondevs.endersolutions.lib.model.pipeline;

import velrondevs.endersolutions.lib.model.CachedFormat;
import velrondevs.endersolutions.lib.model.IVertexConsumer;
import velrondevs.endersolutions.lib.model.Quad;
import velrondevs.endersolutions.lib.model.pipeline.transformers.QuadReInterpolator;
import org.jetbrains.annotations.Nullable;

public interface IPipelineConsumer extends IVertexConsumer {

    void setInputQuad(Quad quad);

    void reset(CachedFormat format);

    void setParent(@Nullable IVertexConsumer parent);
}
