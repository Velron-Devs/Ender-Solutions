package velrondevs.endersolutions.lib.internal.network;

import velrondevs.endersolutions.lib.packet.ICustomPacketHandler.IServerPacketHandler;
import velrondevs.endersolutions.lib.packet.PacketCustom;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;


public class ServerPacketHandler implements IServerPacketHandler {

    @Override
    public void handlePacket(PacketCustom packet, ServerPlayer sender) {
    }
}
