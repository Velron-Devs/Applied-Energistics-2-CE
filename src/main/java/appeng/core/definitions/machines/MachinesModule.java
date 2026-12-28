package appeng.core.definitions.machines;

import static appeng.block.AEBaseBlock.metalProps;

import java.util.Objects;
import java.util.function.Function;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import appeng.api.AECapabilities;
import appeng.api.upgrades.Upgrades;
import appeng.blockentity.misc.InscriberBlockEntity;
import appeng.core.AppEng;
import appeng.core.MachinesConfig;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.block.machines.AEBrewingBlock;
import appeng.blockentity.machines.AEBrewingBlockEntity;
import appeng.menu.machines.AEBrewingMenu;
import appeng.block.machines.AEEnchantingTableBlock;
import appeng.blockentity.machines.AEEnchantingTableBlockEntity;
import appeng.menu.machines.AEEnchantingTableMenu;
import appeng.block.machines.AEFishBlock;
import appeng.blockentity.machines.AEFishBlockEntity;
import appeng.menu.machines.AEFishMenu;
import appeng.block.machines.ParallelInscriberBlock;
import appeng.blockentity.machines.ParallelInscriberBlockEntity;
import appeng.block.machines.AEContainerProtectionBlock;
import appeng.blockentity.machines.AEContainerProtectionBlockEntity;
import appeng.menu.machines.AEContainerProtectionMenu;
import appeng.me.protection.ProtectionNetwork;
import appeng.helpers.protection.ProtectionService;
import appeng.init.client.machines.MachinesClient;

/**
 * Extra machines ported from Applied More Machines by XinXi. They are disabled by default: nothing is registered unless
 * {@link MachinesConfig} enables them (except during data generation), so check {@link #isActive()} before using any
 * definition.
 */
public final class MachinesModule {
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister
            .create(Registries.BLOCK_ENTITY_TYPE, AppEng.MOD_ID);
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, AppEng.MOD_ID);

    private static boolean active;

    @Nullable
    private static BlockDefinition<AEEnchantingTableBlock> enchantingTable;
    @Nullable
    private static BlockDefinition<AEFishBlock> fishingMachine;
    @Nullable
    private static BlockDefinition<AEBrewingBlock> brewingMachine;
    @Nullable
    private static BlockDefinition<AEContainerProtectionBlock> containerProtection;
    @Nullable
    private static BlockDefinition<ParallelInscriberBlock> inscriber8;
    @Nullable
    private static BlockDefinition<ParallelInscriberBlock> inscriber64;
    @Nullable
    private static DeferredBlockEntityType<InscriberBlockEntity> inscriberEntity;

    public static DeferredHolder<BlockEntityType<?>, BlockEntityType<AEEnchantingTableBlockEntity>> ENCHANTING_TABLE_ENTITY;
    public static DeferredHolder<BlockEntityType<?>, BlockEntityType<AEFishBlockEntity>> FISH_ENTITY;
    public static DeferredHolder<BlockEntityType<?>, BlockEntityType<AEBrewingBlockEntity>> BREWING_ENTITY;
    public static DeferredHolder<BlockEntityType<?>, BlockEntityType<AEContainerProtectionBlockEntity>> CONTAINER_PROTECTION_ENTITY;

    public static DeferredHolder<MenuType<?>, MenuType<AEEnchantingTableMenu>> ENCHANTING_TABLE_MENU;
    public static DeferredHolder<MenuType<?>, MenuType<AEFishMenu>> FISH_MENU;
    public static DeferredHolder<MenuType<?>, MenuType<AEBrewingMenu>> BREWING_MENU;
    public static DeferredHolder<MenuType<?>, MenuType<AEContainerProtectionMenu>> CONTAINER_PROTECTION_MENU;

    private MachinesModule() {
    }

    public static boolean isActive() {
        return active;
    }

    public static void init(IEventBus modBus, ModContainer container) {
        MachinesConfig.register(container);
        active = DatagenModLoader.isRunningDataGen() || MachinesConfig.enabled();
        if (!active) {
            return;
        }

        enchantingTable = AEBlocks.block("AE Enchanting Table", AppEng.makeId("ae_enchanting_table"),
                () -> new AEEnchantingTableBlock(machineProps()));
        fishingMachine = AEBlocks.block("AE Fishing Machine", AppEng.makeId("ae_fish"),
                () -> new AEFishBlock(machineProps()));
        brewingMachine = AEBlocks.block("AE Brewing Machine", AppEng.makeId("ae_brewing"),
                () -> new AEBrewingBlock(machineProps()));
        containerProtection = AEBlocks.block("AE Container Protection", AppEng.makeId("ae_container_protection"),
                () -> new AEContainerProtectionBlock(machineProps()));
        inscriber8 = AEBlocks.block("Inscriber x8", AppEng.makeId("inscriber_x8"),
                () -> new ParallelInscriberBlock(metalProps().noOcclusion(), 8));
        inscriber64 = AEBlocks.block("Inscriber x64", AppEng.makeId("inscriber_x64"),
                () -> new ParallelInscriberBlock(metalProps().noOcclusion(), 64));

        inscriberEntity = AEBlockEntities.create("parallel_inscriber", InscriberBlockEntity.class,
                ParallelInscriberBlockEntity::new, inscriber8, inscriber64);

        ENCHANTING_TABLE_ENTITY = blockEntity("ae_enchanting_table", AEEnchantingTableBlockEntity::new,
                enchantingTable);
        FISH_ENTITY = blockEntity("ae_fish", AEFishBlockEntity::new, fishingMachine);
        BREWING_ENTITY = blockEntity("ae_brewing", AEBrewingBlockEntity::new, brewingMachine);
        CONTAINER_PROTECTION_ENTITY = blockEntity("ae_container_protection", AEContainerProtectionBlockEntity::new,
                containerProtection);

        ENCHANTING_TABLE_MENU = menu("ae_enchanting_table", AEEnchantingTableMenu::new);
        FISH_MENU = menu("ae_fish", AEFishMenu::new);
        BREWING_MENU = menu("ae_brewing", AEBrewingMenu::new);
        CONTAINER_PROTECTION_MENU = menu("ae_container_protection", AEContainerProtectionMenu::new);

        BLOCK_ENTITIES.register(modBus);
        MENUS.register(modBus);

        modBus.addListener(MachinesModule::registerCapabilities);
        modBus.addListener(ProtectionNetwork::register);
        modBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> {
            Upgrades.add(AEItems.SPEED_CARD, fishingMachine, 4);
            Upgrades.add(AEItems.SPEED_CARD, brewingMachine, 4);
            Upgrades.add(AEItems.SPEED_CARD, inscriber8, 4);
            Upgrades.add(AEItems.SPEED_CARD, inscriber64, 4);
        }));

        NeoForge.EVENT_BUS.addListener(ProtectionNetwork::tick);
        NeoForge.EVENT_BUS.addListener(ProtectionNetwork::logout);
        NeoForge.EVENT_BUS.addListener(ProtectionNetwork::stopped);
        NeoForge.EVENT_BUS.addListener(EventPriority.HIGHEST, ProtectionService::leftClick);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, ProtectionService::breaking);
        NeoForge.EVENT_BUS.addListener(ProtectionService::stopped);

        if (FMLEnvironment.dist.isClient()) {
            MachinesClient.register(modBus);
        }
    }

    private static BlockBehaviour.Properties machineProps() {
        return BlockBehaviour.Properties.of().strength(3.5F).sound(SoundType.METAL);
    }

    private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> blockEntity(
            String name, BlockEntityType.BlockEntitySupplier<T> factory, BlockDefinition<? extends Block> block) {
        return BLOCK_ENTITIES.register(name, () -> BlockEntityType.Builder.of(factory, block.block()).build(null));
    }

    private static <T extends net.minecraft.world.inventory.AbstractContainerMenu> DeferredHolder<MenuType<?>, MenuType<T>> menu(
            String name, MenuType.MenuSupplier<T> factory) {
        return MENUS.register(name, () -> new MenuType<>(factory, FeatureFlags.DEFAULT_FLAGS));
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST, ENCHANTING_TABLE_ENTITY.get(),
                (be, context) -> be);
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ENCHANTING_TABLE_ENTITY.get(),
                (be, side) -> be.getForgeEnergyStorage());

        event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST, FISH_ENTITY.get(), (be, context) -> be);
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, FISH_ENTITY.get(),
                (be, side) -> be.getForgeEnergyStorage());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, FISH_ENTITY.get(),
                (be, side) -> be.getAutomationInventory());

        event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST, BREWING_ENTITY.get(), (be, context) -> be);
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, BREWING_ENTITY.get(),
                (be, side) -> be.getForgeEnergyStorage());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BREWING_ENTITY.get(),
                (be, side) -> be.getAutomationInventory());
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, BREWING_ENTITY.get(),
                (be, side) -> be.getWaterDisplay());

        event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST, CONTAINER_PROTECTION_ENTITY.get(),
                (be, context) -> be);
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, CONTAINER_PROTECTION_ENTITY.get(),
                (be, side) -> be.getForgeEnergyStorage());

        event.registerBlockEntity(AECapabilities.CRANKABLE, inscriberEntity.get(), InscriberBlockEntity::getCrankable);
    }

    public static BlockDefinition<AEEnchantingTableBlock> enchantingTable() {
        return Objects.requireNonNull(enchantingTable);
    }

    public static BlockDefinition<AEFishBlock> fishingMachine() {
        return Objects.requireNonNull(fishingMachine);
    }

    public static BlockDefinition<AEBrewingBlock> brewingMachine() {
        return Objects.requireNonNull(brewingMachine);
    }

    public static BlockDefinition<AEContainerProtectionBlock> containerProtection() {
        return Objects.requireNonNull(containerProtection);
    }

    public static BlockDefinition<ParallelInscriberBlock> inscriber8() {
        return Objects.requireNonNull(inscriber8);
    }

    public static BlockDefinition<ParallelInscriberBlock> inscriber64() {
        return Objects.requireNonNull(inscriber64);
    }

    public static DeferredBlockEntityType<InscriberBlockEntity> inscriberEntity() {
        return Objects.requireNonNull(inscriberEntity);
    }
}
