package velrondevs.endersolutions.client.render.item;

import velrondevs.endersolutions.api.Frequency;
import velrondevs.endersolutions.client.render.tile.RenderTileEnderTank;
import velrondevs.endersolutions.network.TankSynchroniser;
import velrondevs.endersolutions.lib.math.MathHelper;
import velrondevs.endersolutions.lib.model.PerspectiveModelState;
import velrondevs.endersolutions.lib.render.ESRenderState;
import velrondevs.endersolutions.lib.render.item.IItemRenderer;
import velrondevs.endersolutions.lib.util.TransformUtils;
import velrondevs.endersolutions.lib.vec.Matrix4;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

public class EnderTankItemRender implements IItemRenderer {

    @Override
    public void renderItem(ItemStack stack, ItemDisplayContext context, PoseStack poseStack, MultiBufferSource source, int packedLight, int packedOverlay) {
        ESRenderState ccrs = ESRenderState.instance();
        ccrs.reset();
        ccrs.brightness = packedLight;
        ccrs.overlay = packedOverlay;
        Frequency freq = Frequency.readFromStack(stack);
        FluidStack fluid = TankSynchroniser.getClientLiquid(freq);
        Matrix4 mat = new Matrix4(poseStack);
        RenderTileEnderTank.renderTank(ccrs, mat, source, 2, (float) (MathHelper.torad * 90F), freq, 0);
        mat.translate(-0.5, 0, -0.5);
        RenderTileEnderTank.renderFluid(ccrs, mat, source, fluid);
    }

    @Override
    public PerspectiveModelState getModelState() {
        return TransformUtils.DEFAULT_BLOCK;
    }

    @Override
    public boolean useAmbientOcclusion() {
        return false;
    }

    @Override
    public boolean isGui3d() {
        return false;
    }

    @Override
    public boolean usesBlockLight() {
        return false;
    }
}
