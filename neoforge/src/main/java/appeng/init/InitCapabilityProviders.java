package appeng.init;

import java.util.function.Function;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.ModLoader;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import appeng.api.AECapabilities;
import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.implementations.items.IAEItemPowerStorage;
import appeng.api.networking.IInWorldGridNodeHost;
import appeng.api.parts.RegisterPartCapabilitiesEvent;
import appeng.api.parts.RegisterPartCapabilitiesEventInternal;
import appeng.blockentity.AEBaseInvBlockEntity;
import appeng.blockentity.misc.ChargerBlockEntity;
import appeng.blockentity.misc.GrowthAcceleratorBlockEntity;
import appeng.blockentity.misc.InscriberBlockEntity;
import appeng.blockentity.powersink.AEBasePoweredBlockEntity;
import appeng.blockentity.storage.MEChestBlockEntity;
import appeng.blockentity.tiers.TieredProviderBlockEntity;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.CraftingAssemblers;
import appeng.core.definitions.ItemDefinition;
import appeng.core.definitions.ResourceCells;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.core.definitions.tiers.ExtraTiers;
import appeng.helpers.externalstorage.GenericStackFluidStorage;
import appeng.helpers.externalstorage.GenericStackItemStorage;
import appeng.integration.modules.mekanism.ChemicalCells;
import appeng.items.tools.powered.powersink.PoweredItemCapabilities;
import appeng.parts.crafting.PatternProviderPart;
import appeng.parts.encoding.PatternEncodingTerminalPart;
import appeng.parts.misc.InterfacePart;
import appeng.parts.networking.EnergyAcceptorPart;
import appeng.parts.p2p.FEP2PTunnelPart;
import appeng.parts.p2p.FluidP2PTunnelPart;
import appeng.parts.p2p.ItemP2PTunnelPart;
import appeng.parts.tiers.TieredInterfacePart;
import appeng.parts.tiers.TieredProviderPart;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.compat.ArsNouveauCompat;
import appeng.resourcecells.compat.BotaniaCompat;
import appeng.resourcecells.compat.soul.SoulCompat;

public final class InitCapabilityProviders {

    private InitCapabilityProviders() {
    }

    /**
     * Called with high priority to mark which capabilities are proxyable.
     */
    public static void markProxyableCapabilities(RegisterCapabilitiesEvent event) {
        // Definitely proxyable - this is a storage capability.
        event.setProxyable(AECapabilities.ME_STORAGE);
        // Why not - in principle a crafting machine could be behind a tunnel.
        event.setProxyable(AECapabilities.CRAFTING_MACHINE);
        // Why not - this is a storage capability, albeit in principle not exposed directly.
        event.setProxyable(AECapabilities.GENERIC_INTERNAL_INV);
        // Definitely not proxyable, we don't want to connect nodes through a capability tunnel.
        event.setNonProxyable(AECapabilities.IN_WORLD_GRID_NODE_HOST);
        // It would be weird to crank through a tunnel, and we might miss neighbor updates from the crankable.
        event.setNonProxyable(AECapabilities.CRANKABLE);
    }

    public static void register(RegisterCapabilitiesEvent event) {

        var partEvent = new RegisterPartCapabilitiesEvent();
        partEvent.addHostType(AEBlockEntities.CABLE_BUS.get());
        registerPartCapabilities(partEvent);
        ModLoader.postEvent(partEvent);
        RegisterPartCapabilitiesEventInternal.register(partEvent, event);

        initInterface(event);
        initReplenisher(event);
        initSpawner(event);
        if (!CraftingAssemblers.blocks().isEmpty()) {
            initCraftingAssemblers(event);
        }
        if (AgricultureModule.isActive()) {
            initAgriculture(event);
        }
        initPatternProvider(event);
        initCondenser(event);
        initMEChest(event);
        initMisc(event);
        initTiers(event);
        initPoweredItem(event);
        initCrankable(event);

        for (var type : AEBlockEntities.getSubclassesOf(AEBaseInvBlockEntity.class)) {
            event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, type,
                    AEBaseInvBlockEntity::getExposedItemHandler);
        }
        for (var type : AEBlockEntities.getSubclassesOf(AEBasePoweredBlockEntity.class)) {
            event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, type,
                    AEBasePoweredBlockEntity::getEnergyStorage);
        }
        for (var type : AEBlockEntities.getImplementorsOf(IInWorldGridNodeHost.class)) {
            event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST, type,
                    (object, context) -> (IInWorldGridNodeHost) object);
        }
    }

    /**
     * This registration is called with the lowest possible priority to register adapters.
     */
    public static void registerGenericAdapters(RegisterCapabilitiesEvent event) {

        for (var block : BuiltInRegistries.BLOCK) {
            if (event.isBlockRegistered(AECapabilities.GENERIC_INTERNAL_INV, block)) {
                registerGenericInvAdapter(event, block, Capabilities.ItemHandler.BLOCK, GenericStackItemStorage::new);
                registerGenericInvAdapter(event, block, Capabilities.FluidHandler.BLOCK, GenericStackFluidStorage::new);
                if (ResourceType.SOURCE.isModLoaded()) {
                    ArsNouveauCompat.registerGenericInvAdapter(event, block);
                }
                if (ResourceType.MANA.isModLoaded()) {
                    BotaniaCompat.registerGenericInvAdapter(event, block);
                }
                if (ResourceType.SOUL.isModLoaded()) {
                    SoulCompat.registerGenericInvAdapter(event, block);
                }
            }
        }

    }

    private static <T> void registerGenericInvAdapter(RegisterCapabilitiesEvent event,
            Block block,
            BlockCapability<T, Direction> capability,
            Function<GenericInternalInventory, T> adapter) {
        event.registerBlock(
                capability,
                (level, pos, state, blockEntity, context) -> {
                    var genericInv = level.getCapability(AECapabilities.GENERIC_INTERNAL_INV, pos, state,
                            blockEntity, context);
                    if (genericInv != null) {
                        return adapter.apply(genericInv);
                    }
                    return null;
                },
                block);
    }

    private static void initInterface(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                AECapabilities.GENERIC_INTERNAL_INV,
                AEBlockEntities.INTERFACE.get(),
                (be, context) -> be.getInterfaceLogic().getStorage());

        event.registerBlockEntity(
                AECapabilities.ME_STORAGE,
                AEBlockEntities.INTERFACE.get(),
                (blockEntity, context) -> {
                    return blockEntity.getInterfaceLogic().getInventory();
                });

        event.registerBlockEntity(
                AECapabilities.GENERIC_INTERNAL_INV,
                ExtraTiers.INTERFACE_ENTITY.get(),
                (be, context) -> be.getInterfaceLogic().getStorage());

        event.registerBlockEntity(
                AECapabilities.ME_STORAGE,
                ExtraTiers.INTERFACE_ENTITY.get(),
                (blockEntity, context) -> {
                    return blockEntity.getInterfaceLogic().getInventory();
                });
    }

    private static void initSpawner(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(AECapabilities.GENERIC_INTERNAL_INV, SpawnerModule.EXPERIENCE_LIQUEFIER_ENTITY.get(),
                (be, context) -> be.getStorage());
    }

    private static void initCraftingAssemblers(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(AECapabilities.CRAFTING_MACHINE, CraftingAssemblers.blockEntity().get(),
                (be, context) -> be);
    }

    private static void initAgriculture(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(AECapabilities.GENERIC_INTERNAL_INV, AgricultureModule.cropChamberEntity().get(),
                (be, context) -> be.waterTank());
    }

    private static void initReplenisher(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                AECapabilities.GENERIC_INTERNAL_INV,
                AEBlockEntities.REPLENISHER.get(),
                (be, context) -> be.getInterfaceLogic().getStorage());

        event.registerBlockEntity(
                AECapabilities.ME_STORAGE,
                AEBlockEntities.REPLENISHER.get(),
                (blockEntity, context) -> blockEntity.getInterfaceLogic().getInventory());
    }

    private static void initPatternProvider(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                AECapabilities.GENERIC_INTERNAL_INV,
                AEBlockEntities.PATTERN_PROVIDER.get(),
                (blockEntity, context) -> blockEntity.getLogic().getReturnInv());
    }

    private static void initCondenser(RegisterCapabilitiesEvent event) {
        // Condenser will always return its external inventory, even when context is null
        // (unlike the base class it derives from)
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, AEBlockEntities.CONDENSER.get(),
                (blockEntity, context) -> {
                    return blockEntity.getExternalInv().toItemHandler();
                });
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, AEBlockEntities.CONDENSER.get(),
                ((blockEntity, context) -> {
                    return blockEntity.getFluidHandler();
                }));
        event.registerBlockEntity(AECapabilities.ME_STORAGE, AEBlockEntities.CONDENSER.get(),
                (blockEntity, context) -> {
                    return blockEntity.getMEStorage();
                });
    }

    private static void initMEChest(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, AEBlockEntities.ME_CHEST.get(),
                MEChestBlockEntity::getFluidHandler);
        event.registerBlockEntity(AECapabilities.ME_STORAGE, AEBlockEntities.ME_CHEST.get(),
                MEChestBlockEntity::getMEStorage);
    }

    private static void initTiers(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(AECapabilities.CRAFTING_MACHINE, ExtraTiers.ASSEMBLER_ENTITY.get(),
                (be, context) -> be);

        // These are a pattern provider and an interface at once
        event.registerBlockEntity(AECapabilities.GENERIC_INTERNAL_INV, ExtraTiers.PROVIDER_ENTITY.get(),
                (be, context) -> ((TieredProviderBlockEntity) be).genericInventory());
        event.registerBlockEntity(AECapabilities.ME_STORAGE, ExtraTiers.PROVIDER_ENTITY.get(),
                (be, context) -> ((TieredProviderBlockEntity) be).getInterfaceLogic().getInventory());

        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ExtraTiers.CONDENSER_ENTITY.get(),
                (be, context) -> be.getExternalInv().toItemHandler());
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, ExtraTiers.CONDENSER_ENTITY.get(),
                (be, context) -> be.getFluidHandler());
        event.registerBlockEntity(AECapabilities.ME_STORAGE, ExtraTiers.CONDENSER_ENTITY.get(),
                (be, context) -> be.getMEStorage());
    }

    private static void initMisc(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                AECapabilities.CRAFTING_MACHINE,
                AEBlockEntities.MOLECULAR_ASSEMBLER.get(),
                (object, context) -> object);
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                AEBlockEntities.DEBUG_ITEM_GEN.get(),
                (object, context) -> object.getItemHandler());
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                AEBlockEntities.DEBUG_ENERGY_GEN.get(),
                (object, context) -> object);
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                AEBlockEntities.SKY_STONE_TANK.get(),
                (object, context) -> object.getFluidHandler());
    }

    private static void initPoweredItem(RegisterCapabilitiesEvent event) {
        registerPowerStorageItem(event, AEItems.ENTROPY_MANIPULATOR);
        registerPowerStorageItem(event, AEItems.CHARGED_STAFF);
        registerPowerStorageItem(event, AEItems.COLOR_APPLICATOR);
        registerPowerStorageItem(event, AEItems.PORTABLE_ITEM_CELL1K);
        registerPowerStorageItem(event, AEItems.PORTABLE_ITEM_CELL4K);
        registerPowerStorageItem(event, AEItems.PORTABLE_ITEM_CELL16K);
        registerPowerStorageItem(event, AEItems.PORTABLE_ITEM_CELL64K);
        registerPowerStorageItem(event, AEItems.PORTABLE_ITEM_CELL256K);
        registerPowerStorageItem(event, AEItems.PORTABLE_FLUID_CELL1K);
        registerPowerStorageItem(event, AEItems.PORTABLE_FLUID_CELL4K);
        registerPowerStorageItem(event, AEItems.PORTABLE_FLUID_CELL16K);
        registerPowerStorageItem(event, AEItems.PORTABLE_FLUID_CELL64K);
        registerPowerStorageItem(event, AEItems.PORTABLE_FLUID_CELL256K);
        for (var tier : AEItems.HIGH_TIERS) {
            registerPowerStorageItem(event, tier.portableItemCell());
            registerPowerStorageItem(event, tier.portableFluidCell());
        }
        for (var portable : ResourceCells.PORTABLES) {
            registerPowerStorageItem(event, portable.cell());
        }
        for (var cell : ChemicalCells.cells()) {
            registerPowerStorageItem(event, cell.portableCell());
        }
        if (ResourceType.MANA.isModLoaded()) {
            BotaniaCompat.registerCapabilities(event);
        }
        if (ResourceType.SOURCE.isModLoaded()) {
            ArsNouveauCompat.registerCapabilities(event);
        }
        registerPowerStorageItem(event, AEItems.MATTER_CANNON);
        registerPowerStorageItem(event, AEItems.WIRELESS_TERMINAL);
        registerPowerStorageItem(event, AEItems.WIRELESS_CRAFTING_TERMINAL);
        registerPowerStorageItem(event, AEItems.WIRELESS_PATTERN_ENCODING_TERMINAL);
        registerPowerStorageItem(event, AEItems.WIRELESS_PATTERN_ACCESS_TERMINAL);
        registerPowerStorageItem(event, AEItems.WIRELESS_FILTER_TERMINAL);
        registerPowerStorageItem(event, AEItems.WIRELESS_DRIVE_TERMINAL);
        registerPowerStorageItem(event, AEItems.WIRELESS_UNIVERSAL_TERMINAL);
    }

    private static <T extends Item & IAEItemPowerStorage> void registerPowerStorageItem(RegisterCapabilitiesEvent event,
            ItemDefinition<T> definition) {
        IAEItemPowerStorage powerStorage = definition.get();

        event.registerItem(
                Capabilities.EnergyStorage.ITEM,
                (object, context) -> new PoweredItemCapabilities(object, powerStorage),
                definition);
    }

    private static void initCrankable(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(AECapabilities.CRANKABLE, AEBlockEntities.CHARGER.get(),
                ChargerBlockEntity::getCrankable);
        event.registerBlockEntity(AECapabilities.CRANKABLE, AEBlockEntities.INSCRIBER.get(),
                InscriberBlockEntity::getCrankable);
        event.registerBlockEntity(AECapabilities.CRANKABLE, AEBlockEntities.ADVANCED_INSCRIBER.get(),
                (be, side) -> be.getCrankable());
        event.registerBlockEntity(AECapabilities.CRANKABLE, AEBlockEntities.CRYSTAL_GROWTH_CHAMBER.get(),
                (be, side) -> be.getCrankable());
        event.registerBlockEntity(AECapabilities.CRANKABLE, ExtraTiers.GROWTH_CHAMBER_ENTITY.get(),
                (be, side) -> be.getCrankable());
        event.registerBlockEntity(AECapabilities.CRANKABLE, AEBlockEntities.GROWTH_ACCELERATOR.get(),
                GrowthAcceleratorBlockEntity::getCrankable);
    }

    private static void registerPartCapabilities(RegisterPartCapabilitiesEvent event) {
        event.register(Capabilities.ItemHandler.BLOCK,
                (part, direction) -> part.getLogic().getBlankPatternInv().toItemHandler(),
                PatternEncodingTerminalPart.class);
        event.register(AECapabilities.GENERIC_INTERNAL_INV, (part, context) -> part.getLogic().getReturnInv(),
                PatternProviderPart.class);
        event.register(AECapabilities.GENERIC_INTERNAL_INV,
                (part, context) -> part.getInterfaceLogic().getStorage(),
                InterfacePart.class);
        event.register(AECapabilities.ME_STORAGE,
                (part, context) -> part.getInterfaceLogic().getInventory(), InterfacePart.class);
        event.register(AECapabilities.GENERIC_INTERNAL_INV,
                (part, context) -> part.getInterfaceLogic().getStorage(),
                TieredInterfacePart.class);
        event.register(AECapabilities.ME_STORAGE,
                (part, context) -> part.getInterfaceLogic().getInventory(), TieredInterfacePart.class);
        event.register(AECapabilities.GENERIC_INTERNAL_INV, (part, context) -> part.genericInventory(),
                TieredProviderPart.class);
        event.register(AECapabilities.ME_STORAGE,
                (part, context) -> part.getInterfaceLogic().getInventory(), TieredProviderPart.class);

        event.register(Capabilities.ItemHandler.BLOCK, (part, context) -> part.getExposedApi(),
                ItemP2PTunnelPart.class);
        event.register(Capabilities.EnergyStorage.BLOCK, (part, context) -> part.getExposedApi(),
                FEP2PTunnelPart.class);
        event.register(Capabilities.FluidHandler.BLOCK, (part, context) -> part.getExposedApi(),
                FluidP2PTunnelPart.class);

        event.register(Capabilities.EnergyStorage.BLOCK, (part, context) -> part.getEnergyStorage(),
                EnergyAcceptorPart.class);

        if (ResourceType.SOURCE.isModLoaded()) {
            ArsNouveauCompat.registerPartCapabilities(event);
        }
        if (ResourceType.MANA.isModLoaded()) {
            BotaniaCompat.registerPartCapabilities(event);
        }
    }

}
