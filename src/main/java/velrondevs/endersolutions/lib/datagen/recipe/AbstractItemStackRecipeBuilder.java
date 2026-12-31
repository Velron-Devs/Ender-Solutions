package velrondevs.endersolutions.lib.datagen.recipe;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;

public abstract class AbstractItemStackRecipeBuilder<T extends AbstractRecipeBuilder<ItemStack, T>> extends AbstractRecipeBuilder<ItemStack, T> {

    protected AbstractItemStackRecipeBuilder(ResourceLocation id, ItemStack result) {
        super(id, result);
    }

    @Override
    public abstract Recipe<?> _build();
}
