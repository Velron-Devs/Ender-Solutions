package velrondevs.endersolutions.lib.render.pipeline;

import velrondevs.endersolutions.lib.render.ESRenderState;

public interface IVertexOperation {

    static int registerOperation() {
        return VertexOperationRegistry.nextOperationIndex();
    }

    static int operationCount() {
        return VertexOperationRegistry.nextOperationIndex;
    }

    boolean load(ESRenderState ccrs);

    void operate(ESRenderState ccrs);

    int operationID();

    class VertexOperationRegistry {

        static int nextOperationIndex;

        private static synchronized int nextOperationIndex() {
            return VertexOperationRegistry.nextOperationIndex++;
        }
    }
}
