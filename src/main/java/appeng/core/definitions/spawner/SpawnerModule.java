/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.core.definitions.spawner;

import static appeng.block.AEBaseBlock.metalProps;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import appeng.api.upgrades.Upgrades;
import appeng.blockentity.spawner.ExperienceLiquefierBlockEntity;
import appeng.blockentity.spawner.MESpawnerBlockEntity;
import appeng.blockentity.spawner.SpawnerControllerBlockEntity;
import appeng.blockentity.spawner.SpawnerMachineBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.definitions.ItemDefinition;
import appeng.core.localization.SpawnerText;
import appeng.block.spawner.SpawnerMachineBlock;
import appeng.init.client.spawner.SpawnerClient;
import appeng.block.spawner.ExperienceFluid;
import appeng.recipes.spawner.DiskEggRecipe;
import appeng.items.spawner.ExperienceCrystalBlockItem;
import appeng.items.spawner.ExperienceCrystalItem;
import appeng.items.spawner.MonsterDiskItem;
import appeng.menu.spawner.ExperienceLiquefierMenu;
import appeng.menu.spawner.MESpawnerMenu;
import appeng.menu.spawner.SpawnerControllerMenu;
import appeng.helpers.spawner.ExtraDropsStorage;
import appeng.helpers.spawner.LootExpander;

/**
 * The ME Spawner, the Spawner Controller, the Experience Liquefier and their items. They only need AE2, so they are
 * always registered. Apotheosis, Draconic Evolution and Allthemodium add extra drops if present.
 */
public final class SpawnerModule {
    private static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister
            .create(NeoForgeRegistries.Keys.FLUID_TYPES, AppEng.MOD_ID);
    private static final DeferredRegister<net.minecraft.world.level.material.Fluid> FLUIDS = DeferredRegister
            .create(Registries.FLUID, AppEng.MOD_ID);
    private static final DeferredRegister.Blocks FLUID_BLOCKS = DeferredRegister.createBlocks(AppEng.MOD_ID);
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister
            .create(Registries.RECIPE_SERIALIZER, AppEng.MOD_ID);

    public static final DeferredHolder<FluidType, FluidType> EXPERIENCE_TYPE = FLUID_TYPES.register("experience",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId(SpawnerText.ExperienceFluid.getTranslationKey())
                    .canHydrate(false)
                    .density(1000)
                    .viscosity(1000)
                    .temperature(300)));
    public static final DeferredHolder<net.minecraft.world.level.material.Fluid, FlowingFluid> EXPERIENCE = FLUIDS
            .register("experience", ExperienceFluid.Source::new);
    public static final DeferredHolder<net.minecraft.world.level.material.Fluid, FlowingFluid> EXPERIENCE_FLOWING = FLUIDS
            .register("experience_flowing", ExperienceFluid.Flowing::new);
    public static final net.neoforged.neoforge.registries.DeferredBlock<LiquidBlock> EXPERIENCE_FLUID_BLOCK = FLUID_BLOCKS
            .register("experience_fluid_block", () -> new LiquidBlock(EXPERIENCE_FLOWING.get(),
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.WATER)
                            .replaceable()
                            .noCollission()
                            .strength(100f)
                            .noLootTable()
                            .liquid()
                            .pushReaction(PushReaction.DESTROY)));
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<DiskEggRecipe>> DISK_EGG_SERIALIZER = SERIALIZERS
            .register("disk_egg_crafting", () -> new SimpleCraftingRecipeSerializer<>(DiskEggRecipe::new));

    public static final BlockDefinition<SpawnerMachineBlock<MESpawnerBlockEntity>> ME_SPAWNER = machine(
            "ME Spawner", "me_spawner", () -> new SpawnerMachineBlock<>(metalProps(), () -> MESpawnerMenu.TYPE));
    public static final BlockDefinition<SpawnerMachineBlock<SpawnerControllerBlockEntity>> SPAWNER_CONTROLLER = machine(
            "Spawner Controller", "spawner_controller",
            () -> new SpawnerMachineBlock<>(metalProps(), () -> SpawnerControllerMenu.TYPE));
    public static final BlockDefinition<SpawnerMachineBlock<ExperienceLiquefierBlockEntity>> EXPERIENCE_LIQUEFIER = machine(
            "Experience Liquefier", "experience_liquefier",
            () -> new SpawnerMachineBlock<>(metalProps(), () -> ExperienceLiquefierMenu.TYPE));

    public static final ItemDefinition<ExperienceCrystalItem> EXPERIENCE_CRYSTAL = AEItems.item("Experience Crystal",
            AppEng.makeId("experience_crystal"), ExperienceCrystalItem::new);
    public static final ItemDefinition<ExperienceCrystalBlockItem> EXPERIENCE_CRYSTAL_BLOCK = AEItems.item(
            "Experience Crystal Block", AppEng.makeId("experience_crystal_block"), ExperienceCrystalBlockItem::new);

    public static final ItemDefinition<Item> EXPERIENCE_CONVERSION_CARD = card("Experience Conversion Card",
            "experience_conversion_card");
    public static final ItemDefinition<Item> EXPERIENCE_DIFFERENTIATION_CARD = card("Experience Differentiation Card",
            "experience_differentiation_card");
    public static final ItemDefinition<Item> PROBABILITY_CARD = card("Probability Card", "probability_card");
    public static final ItemDefinition<Item> LOOTING_CARD = card("Looting Card", "looting_card");
    public static final ItemDefinition<Item> COMPRESSED_LOOTING_CARD = card("Compressed Looting Card",
            "compressed_looting_card");
    public static final ItemDefinition<Item> ULTIMATE_LOOTING_CARD = card("Ultimate Looting Card",
            "ultimate_looting_card");

    /** Spawner cells and monster disks, both from 1k to 256k. */
    public static final List<ItemDefinition<Item>> SPAWNER_CELLS = new ArrayList<>();
    public static final List<ItemDefinition<MonsterDiskItem>> MONSTER_DISKS = new ArrayList<>();
    public static final List<String> SIZES = List.of("1k", "4k", "16k", "64k", "256k");

    static {
        for (var size : SIZES) {
            var multiplier = Integer.parseInt(size.substring(0, size.length() - 1));
            SPAWNER_CELLS.add(AEItems.item(multiplier + "x Spawner Cell", AppEng.makeId("spawner_cell_" + size),
                    p -> new Item(p.stacksTo(1))));
        }
        for (var size : SIZES) {
            var capacity = Integer.parseInt(size.substring(0, size.length() - 1));
            MONSTER_DISKS.add(AEItems.item(capacity + "x Monster Disk", AppEng.makeId("monster_disk_" + size),
                    p -> new MonsterDiskItem(p.stacksTo(1), capacity)));
        }
    }

    public static final DeferredBlockEntityType<MESpawnerBlockEntity> ME_SPAWNER_ENTITY = AEBlockEntities
            .create("me_spawner", MESpawnerBlockEntity.class, MESpawnerBlockEntity::new, ME_SPAWNER);
    public static final DeferredBlockEntityType<SpawnerControllerBlockEntity> SPAWNER_CONTROLLER_ENTITY = AEBlockEntities
            .create("spawner_controller", SpawnerControllerBlockEntity.class, SpawnerControllerBlockEntity::new,
                    SPAWNER_CONTROLLER);
    public static final DeferredBlockEntityType<ExperienceLiquefierBlockEntity> EXPERIENCE_LIQUEFIER_ENTITY = AEBlockEntities
            .create("experience_liquefier", ExperienceLiquefierBlockEntity.class, ExperienceLiquefierBlockEntity::new,
                    EXPERIENCE_LIQUEFIER);

    private SpawnerModule() {
    }

    private static <T extends SpawnerMachineBlockEntity> BlockDefinition<SpawnerMachineBlock<T>> machine(String name,
            String id, Supplier<SpawnerMachineBlock<T>> factory) {
        return AEBlocks.block(name, AppEng.makeId(id), factory);
    }

    private static ItemDefinition<Item> card(String name, String id) {
        return AEItems.item(name, AppEng.makeId(id), Upgrades::createUpgradeCardItem);
    }

    public static void init(IEventBus modEventBus) {
        FLUID_TYPES.register(modEventBus);
        FLUIDS.register(modEventBus);
        FLUID_BLOCKS.register(modEventBus);
        SERIALIZERS.register(modEventBus);

        // Loads the classes, which queues the menu types for registration
        Objects.requireNonNull(MESpawnerMenu.TYPE);
        Objects.requireNonNull(SpawnerControllerMenu.TYPE);
        Objects.requireNonNull(ExperienceLiquefierMenu.TYPE);

        modEventBus.addListener((RegisterCapabilitiesEvent event) -> event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK, EXPERIENCE_LIQUEFIER_ENTITY.get(),
                (be, side) -> be.getFluidHandler()));
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(SpawnerModule::initUpgrades));

        NeoForge.EVENT_BUS.addListener(SpawnerModule::storeEntityInDisk);
        NeoForge.EVENT_BUS.addListener((AddReloadListenerEvent event) -> event.addListener(
                (net.minecraft.server.packs.resources.ResourceManagerReloadListener) manager -> LootExpander
                        .clearCache()));
        NeoForge.EVENT_BUS.addListener((ServerStoppingEvent event) -> {
            LootExpander.clearCache();
            ExtraDropsStorage.clearCache();
        });

        if (FMLEnvironment.dist.isClient()) {
            SpawnerClient.register(modEventBus);
        }
    }

    private static void initUpgrades() {
        var group = SpawnerText.UpgradeGroupLooting.getTranslationKey();
        for (var host : List.of(ME_SPAWNER, SPAWNER_CONTROLLER)) {
            Upgrades.add(LOOTING_CARD, host, 3, group);
            Upgrades.add(COMPRESSED_LOOTING_CARD, host, 3, group);
            Upgrades.add(ULTIMATE_LOOTING_CARD, host, 3, group);
        }
        Upgrades.add(PROBABILITY_CARD, ME_SPAWNER, 1);
        Upgrades.add(AEItems.SPEED_CARD, ME_SPAWNER, 4);

        Upgrades.add(AEItems.INVERTER_CARD, SPAWNER_CONTROLLER, 1);
        Upgrades.add(AEItems.CAPACITY_CARD, SPAWNER_CONTROLLER, 1);
        Upgrades.add(EXPERIENCE_CONVERSION_CARD, SPAWNER_CONTROLLER, 1);

        Upgrades.add(AEItems.SPEED_CARD, EXPERIENCE_LIQUEFIER, 4);
        Upgrades.add(EXPERIENCE_DIFFERENTIATION_CARD, EXPERIENCE_LIQUEFIER, 1);
    }

    /** Sneak-right-clicking a mob with a monster disk adds its type to the disk. */
    private static void storeEntityInDisk(PlayerInteractEvent.EntityInteract event) {
        var stack = event.getItemStack();
        var player = event.getEntity();
        if (!(stack.getItem() instanceof MonsterDiskItem disk) || !player.isShiftKeyDown()) {
            return;
        }

        var target = event.getTarget().getType();
        var result = disk.tryStoreEntity(stack, target);
        if (!event.getLevel().isClientSide()) {
            if (result == MonsterDiskItem.StoreResult.STORED) {
                player.displayClientMessage(SpawnerText.DiskStored.text(target.getDescription()), true);
            } else if (result == MonsterDiskItem.StoreResult.FULL) {
                player.displayClientMessage((Component) SpawnerText.DiskFull.text(), true);
            }
        }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide()));
    }
}
