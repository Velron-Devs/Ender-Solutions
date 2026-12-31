package velrondevs.endersolutions.lib.block.component.data;

import velrondevs.endersolutions.lib.block.ModularBlock;
import net.minecraft.data.DataProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public abstract class DataGenComponent extends ModularBlock.Component {

    protected abstract void addToProvider(DataProvider provider);

    public static void addToProvider(ModularBlock block, DataProvider provider) {
        for (DataGenComponent component : block.getDatagenComponents()) {
            component.addToProvider(provider);
        }
    }

    public static void addAllToProvider(DeferredRegister<Block> blocks, DataProvider provider) {
        for (DeferredHolder<Block, ?> entry : blocks.getEntries()) {
            if (entry.get() instanceof ModularBlock block) {
                addToProvider(block, provider);
            }
        }
    }
}
