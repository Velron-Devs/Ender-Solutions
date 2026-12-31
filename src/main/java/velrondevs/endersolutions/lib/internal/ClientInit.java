package velrondevs.endersolutions.lib.internal;

import velrondevs.endersolutions.lib.EnderLib;
import velrondevs.endersolutions.lib.config.ConfigCategory;
import velrondevs.endersolutions.lib.config.ConfigSyncManager;
import velrondevs.endersolutions.lib.model.ClassModelLoader;
import velrondevs.endersolutions.lib.model.CompositeItemModel;
import velrondevs.endersolutions.lib.render.ESRenderEventHandler;
import velrondevs.endersolutions.lib.quack.util.CrashLock;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.common.NeoForge;

import static velrondevs.endersolutions.lib.EnderLib.MOD_ID;

public class ClientInit {

    private static final CrashLock LOCK = new CrashLock("Already Initialized.");

    public static boolean catchBlockRenderExceptions;
    public static boolean messagePlayerOnRenderExceptionCaught;

    public static void init(IEventBus modBus) {
        LOCK.lock();

        loadClientConfig();
        ESRenderEventHandler.init();
        HighlightHandler.init();
        ExceptionMessageEventHandler.init();


        modBus.addListener(ClientInit::onRegisterGeometryLoaders);
    }


    private static void loadClientConfig() {
        ConfigCategory clientTag = EnderLib.config.getCategory("client");
        clientTag.delete("block_renderer_dispatcher_misc");
        clientTag.delete("catchItemRenderExceptions");
        clientTag.delete("attemptRecoveryOnItemRenderException");

        catchBlockRenderExceptions = clientTag.getValue("catchBlockRenderExceptions")
                .setComment(
                        "With this enabled, CCL will catch all exceptions thrown whilst rendering blocks.",
                        "If an exception is caught, the block will not be rendered."
                )
                .setDefaultBoolean(true)
                .getBoolean();
        messagePlayerOnRenderExceptionCaught = clientTag.getValue("messagePlayerOnRenderExceptionCaught")
                .setComment(
                        "With this enabled, CCL will message the player upon an exception from rendering blocks or items.",
                        "Messages are Rate-Limited to one per 5 seconds in the event that the exception continues."
                )
                .setDefaultBoolean(true)
                .getBoolean();

        clientTag.save();
    }

    private static void onRegisterGeometryLoaders(ModelEvent.RegisterGeometryLoaders event) {
        event.register(ResourceLocation.fromNamespaceAndPath(MOD_ID, "item_composite"), new CompositeItemModel());
        event.register(ResourceLocation.fromNamespaceAndPath(MOD_ID, "class"), new ClassModelLoader());
    }

}
