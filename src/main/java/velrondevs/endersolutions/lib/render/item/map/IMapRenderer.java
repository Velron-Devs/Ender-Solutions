package velrondevs.endersolutions.lib.render.item.map;

import net.minecraft.world.item.ItemStack;

public interface IMapRenderer {

    boolean shouldHandle(ItemStack stack, boolean inFrame);

    void renderMap(ItemStack stack, boolean inFrame);

}
