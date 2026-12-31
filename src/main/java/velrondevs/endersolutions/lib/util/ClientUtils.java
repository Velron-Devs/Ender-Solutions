package velrondevs.endersolutions.lib.util;

import velrondevs.endersolutions.lib.render.ESRenderEventHandler;
import net.minecraft.client.Minecraft;

public class ClientUtils {

    public static boolean inWorld() {
        return Minecraft.getInstance().getConnection() != null;
    }

    public static float getRenderFrame() {
        return ESRenderEventHandler.renderFrame;
    }

    public static double getRenderTime() {
        return ESRenderEventHandler.renderTime + getRenderFrame();
    }
}
