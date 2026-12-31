package velrondevs.endersolutions.lib.vec.uv;

import velrondevs.endersolutions.lib.render.ESRenderState;
import velrondevs.endersolutions.lib.render.pipeline.IVertexOperation;
import velrondevs.endersolutions.lib.vec.ITransformation;

public abstract class UVTransformation extends ITransformation<UV, UVTransformation> implements IVertexOperation {

    public static final int operationIndex = IVertexOperation.registerOperation();

    public UVTransformation at(UV point) {
        return new UVTransformationList(new UVTranslation(-point.u, -point.v), this, new UVTranslation(point.u, point.v));
    }

    public UVTransformationList with(UVTransformation t) {
        return new UVTransformationList(this, t);
    }

    @Override
    public boolean load(ESRenderState ccrs) {
        return !isRedundant();
    }

    @Override
    public void operate(ESRenderState ccrs) {
        apply(ccrs.vert.uv);
        ccrs.sprite = null;
    }

    @Override
    public int operationID() {
        return operationIndex;
    }
}
