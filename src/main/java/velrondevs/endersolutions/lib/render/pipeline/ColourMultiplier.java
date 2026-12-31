package velrondevs.endersolutions.lib.render.pipeline;

import velrondevs.endersolutions.lib.colour.ColourRGBA;
import velrondevs.endersolutions.lib.render.ESRenderState;

public class ColourMultiplier implements IVertexOperation {

    private static final ThreadLocal<ColourMultiplier> instances = ThreadLocal.withInitial(() -> new ColourMultiplier(-1));

    public static ColourMultiplier instance(int colour) {
        ColourMultiplier instance = instances.get();
        instance.colour = colour;
        return instance;
    }

    public static final int operationIndex = IVertexOperation.registerOperation();
    public int colour;

    public ColourMultiplier(int colour) {
        this.colour = colour;
    }

    @Override
    public boolean load(ESRenderState ccrs) {
        if (colour == -1) {
            return false;
        }

        ccrs.pipeline.addDependency(ccrs.colourAttrib);
        return true;
    }

    @Override
    public void operate(ESRenderState ccrs) {
        ccrs.colour = ColourRGBA.multiply(ccrs.colour, colour);
    }

    @Override
    public int operationID() {
        return operationIndex;
    }
}
