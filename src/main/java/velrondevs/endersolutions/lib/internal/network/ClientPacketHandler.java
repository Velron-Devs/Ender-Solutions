package velrondevs.endersolutions.lib.internal.network;

import velrondevs.endersolutions.lib.packet.ICustomPacketHandler.IClientPacketHandler;
import velrondevs.endersolutions.lib.packet.PacketCustom;
import velrondevs.endersolutions.lib.render.particle.CustomParticleHandler;
import velrondevs.endersolutions.lib.vec.Vector3;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

import static velrondevs.endersolutions.lib.internal.network.ESNetwork.C_ADD_LANDING_EFFECTS;
import static java.util.Objects.requireNonNull;

public class ClientPacketHandler implements IClientPacketHandler {

    @Override
    public void handlePacket(PacketCustom packet, Minecraft mc) {
        switch (packet.getType()) {
            case C_ADD_LANDING_EFFECTS -> {
                BlockPos pos = packet.readPos();
                Vector3 vec = packet.readVector();
                int numParticles = packet.readVarInt();
                BlockState state = requireNonNull(mc.level).getBlockState(pos);
                CustomParticleHandler.addLandingEffects(mc.level, pos, state, vec, numParticles);
            }
        }
    }
}
