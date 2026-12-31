package velrondevs.endersolutions.lib.block.component;

import velrondevs.endersolutions.lib.block.ModularBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Experimental
public abstract class StateAwareComponent extends ModularBlock.Component {

    @Nullable
    public BlockState getStateForPlacement(BlockState state, BlockPlaceContext ctx) {
        return state;
    }

    public BlockState rotate(BlockState state, LevelAccessor level, BlockPos pos, Rotation rotation) {
        return state;
    }
}
