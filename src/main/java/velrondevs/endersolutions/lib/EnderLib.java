package velrondevs.endersolutions.lib;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.loading.FMLEnvironment;
import velrondevs.endersolutions.lib.config.ConfigCategory;
import velrondevs.endersolutions.lib.config.ConfigFile;
import velrondevs.endersolutions.lib.config.ConfigSyncManager;
import velrondevs.endersolutions.lib.internal.ClientInit;
import velrondevs.endersolutions.lib.internal.TileChunkLoadHook;
import velrondevs.endersolutions.lib.internal.network.ESNetwork;

import java.nio.file.Paths;

import static java.util.Objects.requireNonNull;

public class EnderLib {

    public static final String MOD_ID = "endersolutions";

    private static ModContainer container;

    public static ConfigCategory config;

    public static void init(ModContainer container, IEventBus modBus) {
        EnderLib.container = container;
        config = new ConfigFile(MOD_ID)
                .path(Paths.get("config/endersolutions-lib.cfg"))
                .load();
        if (FMLEnvironment.dist.isClient()) {
            ClientInit.init(modBus);
        }

        ConfigSyncManager.init(modBus);
        ESNetwork.init(modBus);
        TileChunkLoadHook.init();
    }

    public static ModContainer container() {
        return requireNonNull(container);
    }
}
