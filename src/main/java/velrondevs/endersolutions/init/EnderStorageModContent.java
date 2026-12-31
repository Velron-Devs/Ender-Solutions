package velrondevs.endersolutions.init;

import velrondevs.endersolutions.api.Frequency;
import velrondevs.endersolutions.block.BlockEnderChest;
import velrondevs.endersolutions.block.BlockEnderTank;
import velrondevs.endersolutions.container.ContainerEnderItemStorage;
import velrondevs.endersolutions.item.ItemEnderPouch;
import velrondevs.endersolutions.item.ItemEnderStorage;
import velrondevs.endersolutions.recipe.CreateRecipe;
import velrondevs.endersolutions.recipe.ReColourRecipe;
import velrondevs.endersolutions.tile.TileEnderChest;
import velrondevs.endersolutions.tile.TileEnderTank;
import velrondevs.endersolutions.lib.inventory.container.ESMenuType;
import velrondevs.endersolutions.lib.quack.util.CrashLock;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static velrondevs.endersolutions.EnderSolutions.MOD_ID;

public class EnderStorageModContent {

    private static final CrashLock LOCK = new CrashLock("Already Initialized.");
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, MOD_ID);
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MOD_ID);
    private static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, MOD_ID);
    private static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(Registries.MENU, MOD_ID);
    private static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, MOD_ID);

    private static final BlockBehaviour.Properties blockProps = Block.Properties.of()
            .mapColor(MapColor.STONE)
            .strength(20, 100);
    public static final DeferredHolder<Block, BlockEnderChest> ENDER_CHEST_BLOCK = BLOCKS.register("ender_chest", () -> new BlockEnderChest(blockProps));
    public static final DeferredHolder<Block, BlockEnderTank> ENDER_TANK_BLOCK = BLOCKS.register("ender_tank", () -> new BlockEnderTank(blockProps));

    public static final DeferredHolder<Item, ItemEnderStorage> ENDER_CHEST_ITEM = ITEMS.register("ender_chest", () -> new ItemEnderStorage(ENDER_CHEST_BLOCK.get()));
    public static final DeferredHolder<Item, ItemEnderStorage> ENDER_TANK_ITEM = ITEMS.register("ender_tank", () -> new ItemEnderStorage(ENDER_TANK_BLOCK.get()));

    public static final DeferredHolder<Item, ItemEnderPouch> ENDER_POUCH = ITEMS.register("ender_pouch", ItemEnderPouch::new);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TileEnderChest>> ENDER_CHEST_TILE = BLOCK_ENTITY_TYPES.register("ender_chest", () ->
            BlockEntityType.Builder.of(TileEnderChest::new, ENDER_CHEST_BLOCK.get()).build(null)
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TileEnderTank>> ENDER_TANK_TILE = BLOCK_ENTITY_TYPES.register("ender_tank", () ->
            BlockEntityType.Builder.of(TileEnderTank::new, ENDER_TANK_BLOCK.get()).build(null)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Frequency>> FREQUENCY_DATA_COMPONENT = DATA_COMPONENTS.register("frequency", () ->
            DataComponentType.<Frequency>builder()
                    .persistent(Frequency.CODEC)
                    .networkSynchronized(Frequency.STREAM_CODEC)
                    .build()
    );

    public static final DeferredHolder<MenuType<?>, MenuType<ContainerEnderItemStorage>> ENDER_ITEM_STORAGE = MENU_TYPES.register("ender_item_storage", () ->
            ESMenuType.create(ContainerEnderItemStorage::new)
    );

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CreateRecipe>> CREATE_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("create_recipe",
            CreateRecipe.Serializer::new
    );
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ReColourRecipe>> RECOLOUR_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("recolour_recipe",
            ReColourRecipe.Serializer::new
    );

    public static void init(IEventBus modBus) {
        LOCK.lock();
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        BLOCK_ENTITY_TYPES.register(modBus);
        DATA_COMPONENTS.register(modBus);
        MENU_TYPES.register(modBus);
        RECIPE_SERIALIZERS.register(modBus);
        modBus.addListener(EnderStorageModContent::onCreativeTabBuild);
        modBus.addListener(EnderStorageModContent::onRegisterCaps);
    }

    private static void onCreativeTabBuild(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ENDER_POUCH.get());
            event.accept(ENDER_CHEST_BLOCK.get());
            event.accept(ENDER_TANK_BLOCK.get());
        }
    }

    private static void onRegisterCaps(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ENDER_CHEST_TILE.get(), (object, context) -> object.getItemHandler());
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, ENDER_TANK_TILE.get(), (object, context) -> object.getFluidHandler());
    }
}
