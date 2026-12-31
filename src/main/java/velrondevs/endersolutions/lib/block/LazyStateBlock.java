package velrondevs.endersolutions.lib.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.ApiStatus;

import java.util.LinkedHashMap;
import java.util.Map;

import static velrondevs.endersolutions.lib.quack.util.SneakyUtils.unsafeCast;

@ApiStatus.Experimental
public abstract class LazyStateBlock extends Block {

    private final Map<Property<?>, Comparable<?>> propMap = new LinkedHashMap<>();
    private boolean computedState = false;

    public LazyStateBlock(Properties props) {
        super(props);
    }

    protected final <T extends Comparable<T>, V extends T> void addProperty(Property<T> prop, V default_) {
        if (computedState) throw new IllegalStateException("State has already been computed.");

        propMap.put(prop, default_);
    }

    protected BlockState processDefault(BlockState state) {
        return state;
    }

    @Override
    public StateDefinition<Block, BlockState> getStateDefinition() {
        computeState();
        return super.getStateDefinition();
    }

    @Override
    public BlockState defaultBlockState() {
        computeState();
        return super.defaultBlockState();
    }

    private void computeState() {
        if (computedState) return;

        BlockState defaultState;
        if (!propMap.isEmpty()) {
            StateDefinition.Builder<Block, BlockState> builder = new StateDefinition.Builder<>(this);
            propMap.keySet().forEach(builder::add);
            stateDefinition = builder.create(Block::defaultBlockState, BlockState::new);
            defaultState = stateDefinition.any();

            for (Map.Entry<Property<?>, Comparable<?>> entry : propMap.entrySet()) {
                defaultState = defaultState.setValue(entry.getKey(), unsafeCast(entry.getValue()));
            }
        } else {
            defaultState = stateDefinition.any();
        }

        registerDefaultState(processDefault(defaultState));
        computedState = true;
        propMap.clear();
    }

    @Override
    protected final void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
    }
}
