package velrondevs.endersolutions.lib.render;

import com.mojang.blaze3d.vertex.PoseStack;
import velrondevs.endersolutions.lib.quack.util.CrashLock;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.ARGB;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.client.CustomBlockOutlineRenderer;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;
import net.neoforged.neoforge.client.event.RenderFrameEvent;
import net.neoforged.neoforge.common.NeoForge;
import velrondevs.endersolutions.lib.raytracer.VoxelShapeBlockHitResult;

public class ESRenderEventHandler {

    private static final CrashLock LOCK = new CrashLock("Already Initialized");

    public static int renderTime;
    public static float renderFrame;

    public static void init() {
        LOCK.lock();
        NeoForge.EVENT_BUS.addListener(ESRenderEventHandler::clientTick);
        NeoForge.EVENT_BUS.addListener(ESRenderEventHandler::renderTick);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOW, ESRenderEventHandler::onExtractBlockOutline);
    }

    private static void clientTick(ClientTickEvent.Post event) {
        renderTime++;
    }

    private static void renderTick(RenderFrameEvent.Pre event) {
        renderFrame = event.getPartialTick().getGameTimeDeltaPartialTick(true);
    }

    private static void onExtractBlockOutline(ExtractBlockOutlineRenderStateEvent event) {
        if (event.getHitResult() instanceof VoxelShapeBlockHitResult voxelHit) {
            VoxelShape shape = voxelHit.shape;
            BlockPos pos = voxelHit.getBlockPos();
            event.addCustomRenderer(new ShapeOutlineRenderer(pos, shape));
        }
    }

    private record ShapeOutlineRenderer(BlockPos pos, VoxelShape shape) implements CustomBlockOutlineRenderer {

        @Override
        public boolean render(BlockOutlineRenderState renderState, SubmitNodeCollector collector, PoseStack poseStack, LevelRenderState levelRenderState) {
            Vec3 cameraPos = levelRenderState.cameraRenderState.pos;
            poseStack.pushPose();
            poseStack.translate(pos.getX() - cameraPos.x, pos.getY() - cameraPos.y, pos.getZ() - cameraPos.z);
            collector.submitShapeOutline(poseStack, shape, RenderTypes.lines(), ARGB.black(102), RenderUtils.getLineWidth(), renderState.isTranslucent());
            poseStack.popPose();
            return true;
        }
    }
}
