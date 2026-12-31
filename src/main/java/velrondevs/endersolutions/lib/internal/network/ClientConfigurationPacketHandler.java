package velrondevs.endersolutions.lib.internal.network;

import velrondevs.endersolutions.lib.config.ConfigSyncManager;
import velrondevs.endersolutions.lib.packet.ICustomPacketHandler;
import velrondevs.endersolutions.lib.packet.PacketCustom;
import net.minecraft.client.Minecraft;

import static velrondevs.endersolutions.lib.internal.network.ESNetwork.L_CONFIG_SYNC;

public class ClientConfigurationPacketHandler implements ICustomPacketHandler.IClientConfigurationPacketHandler {

    @Override
    public void handlePacket(PacketCustom packet, Minecraft mc) {
        switch (packet.getType()) {
            case L_CONFIG_SYNC -> ConfigSyncManager.readSyncPacket(packet);
        }
    }
}
