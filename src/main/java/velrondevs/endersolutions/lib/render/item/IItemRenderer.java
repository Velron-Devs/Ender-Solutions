package velrondevs.endersolutions.lib.render.item;

import velrondevs.endersolutions.lib.model.PerspectiveModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public interface IItemRenderer extends PerspectiveModel {

    void renderItem(ItemStack stack, ItemDisplayContext ctx, PoseStack mStack, SubmitNodeCollector collector, int packedLight, int packedOverlay);
}
