package velrondevs.endersolutions.lib.internal.network;

import velrondevs.endersolutions.lib.EnderLib;
import velrondevs.endersolutions.lib.packet.PacketCustomChannel;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;

import static velrondevs.endersolutions.lib.EnderLib.MOD_ID;

public class ESNetwork {

    public static final ResourceLocation NET_CHANNEL = ResourceLocation.fromNamespaceAndPath(MOD_ID, "internal");
    public static final PacketCustomChannel channel = new PacketCustomChannel(NET_CHANNEL)
            .optional()
            .versioned(EnderLib.container().getModInfo().getVersion().toString())
            .clientConfiguration(() -> ClientConfigurationPacketHandler::new)
            .client(() -> ClientPacketHandler::new)
            .server(() -> ServerPacketHandler::new);

    public static final int C_ADD_LANDING_EFFECTS = 1;
    public static final int C_GUI_SYNC = 20;

    public static final int S_GUI_SYNC = 20;

    public static final int L_CONFIG_SYNC = 1;

    public static void init(IEventBus modBus) {
        channel.init(modBus);
    }
}
