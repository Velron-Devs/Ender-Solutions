package velrondevs.endersolutions.lib.render.particle;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.extensions.IBlockExtension;

public interface ICustomParticleBlock extends IBlockExtension {

    @Override
    default boolean addLandingEffects(BlockState state1, ServerLevel worldserver, BlockPos pos, BlockState state2, LivingEntity entity, int numberOfParticles) {
        CustomParticleHandler.handleLandingEffects(worldserver, pos, entity, numberOfParticles);
        return true;
    }

    @Override
    default boolean addRunningEffects(BlockState state, Level world, BlockPos pos, Entity entity) {
        return world.isClientSide && CustomParticleHandler.handleRunningEffects(world, pos, state, entity);
    }

}
