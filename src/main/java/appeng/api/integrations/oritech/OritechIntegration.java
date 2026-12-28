/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.api.integrations.oritech;

import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import rearth.oritech.api.energy.EnergyApi;
import rearth.oritech.api.fluid.FluidApi;
import rearth.oritech.api.item.ItemApi;
import rearth.oritech.block.blocks.addons.MachineAddonBlock;
import rearth.oritech.block.entity.MachineCoreEntity;
import rearth.oritech.block.entity.addons.AddonBlockEntity;
import rearth.oritech.util.MachineAddonController;

import appeng.api.AECapabilities;
import appeng.api.storage.MEStorage;
import appeng.api.upgrades.Upgrades;
import appeng.blockentity.oritech.OritechAddonBlockEntity;
import appeng.blockentity.oritech.MEPatternProviderAddonBlockEntity;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEOritechBlocks;
import appeng.core.definitions.OritechBlockType;

/**
 * Registers the ME blocks for Oritech machines. Only load this class while Oritech is installed.
 */
public final class OritechIntegration {
    private OritechIntegration() {
    }

    public static void init(IEventBus modEventBus, ModContainer container) {
        AEOritechBlocks.register(modEventBus);
        container.registerConfig(ModConfig.Type.COMMON, OritechConfig.SPEC, "ae2-oritech-common.toml");

        // Oritech registers the capabilities of its machine cores itself, it only has to know about ours
        Supplier<BlockEntityType<?>> patternCore = () -> AEOritechBlocks.ME_PATTERN_CORE_ENTITY.get();
        Supplier<BlockEntityType<?>> interfaceCore = () -> AEOritechBlocks.ME_INTERFACE_CORE_ENTITY.get();
        for (var type : java.util.List.of(patternCore, interfaceCore)) {
            ItemApi.BLOCK.registerBlockEntity(type);
            FluidApi.BLOCK.registerBlockEntity(type);
            EnergyApi.BLOCK.registerBlockEntity(type);
        }

        modEventBus.addListener(OritechIntegration::registerCapabilities);
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> {
            for (var block : java.util.List.of(AEOritechBlocks.ME_INTERFACE_ADDON,
                    AEOritechBlocks.ME_INTERFACE_CORE)) {
                Upgrades.add(AEItems.CRAFTING_CARD, block, 1);
                Upgrades.add(AEItems.FUZZY_CARD, block, 1);
            }
        }));
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST, AEOritechBlocks.ME_DOCK_ENTITY.get(),
                (be, context) -> be);
        event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST,
                AEOritechBlocks.ME_PATTERN_CORE_ENTITY.get(), (be, context) -> be);
        event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST,
                AEOritechBlocks.ME_INTERFACE_CORE_ENTITY.get(), (be, context) -> be);

        for (var entry : BuiltInRegistries.BLOCK_ENTITY_TYPE.entrySet()) {
            if (entry.getKey().location().getNamespace().equals(OritechBlockType.MOD_ID)) {
                registerMachineInput(event, entry.getValue());
            }
        }
        // A provider can also push through the dock or a core of the machine
        registerMachineInput(event, AEOritechBlocks.ME_DOCK_ENTITY.get());
        registerMachineInput(event, AEOritechBlocks.ME_PATTERN_CORE_ENTITY.get());
        registerMachineInput(event, AEOritechBlocks.ME_INTERFACE_CORE_ENTITY.get());
    }

    /**
     * Redirects the pushes of an adjacent pattern provider addon to the input slots of the machine. Other devices keep
     * seeing the machine as before.
     */
    private static <T extends BlockEntity> void registerMachineInput(RegisterCapabilitiesEvent event,
            BlockEntityType<T> type) {
        event.registerBlockEntity(AECapabilities.ME_STORAGE, type, (be, side) -> machineInput(be, side));
    }

    @Nullable
    private static MEStorage machineInput(BlockEntity blockEntity, @Nullable Direction side) {
        var level = blockEntity.getLevel();
        if (side == null || level == null) {
            return null;
        }
        var providerPos = blockEntity.getBlockPos().relative(side);
        if (!level.hasChunkAt(providerPos)
                || !(level.getBlockEntity(providerPos) instanceof MEPatternProviderAddonBlockEntity)) {
            return null;
        }
        return new OritechPatternInputStorage(() -> {
            if (blockEntity.isRemoved() || !level.hasChunkAt(providerPos)
                    || !(level.getBlockEntity(providerPos) instanceof MEPatternProviderAddonBlockEntity provider)) {
                return null;
            }
            var controllerPos = controllerOf(blockEntity);
            var machine = provider.getMachine();
            return controllerPos != null && machine != null && controllerPos.equals(machine.getPosForAddon())
                    ? provider
                    : null;
        }, blockEntity.getBlockState().getBlock().getName());
    }

    /** The controller of the machine the given part belongs to. */
    @Nullable
    private static BlockPos controllerOf(BlockEntity blockEntity) {
        if (blockEntity instanceof OritechAddonBlockEntity addon) {
            var machine = addon.getMachine();
            return machine == null ? null : machine.getPosForAddon();
        }
        if (blockEntity instanceof MachineAddonController) {
            return blockEntity.getBlockPos();
        }
        if (blockEntity instanceof MachineCoreEntity core) {
            return core.getCachedController() instanceof BlockEntity controller ? controller.getBlockPos() : null;
        }
        if (blockEntity instanceof AddonBlockEntity addon) {
            return addon.getBlockState().getValue(MachineAddonBlock.ADDON_USED) ? addon.getControllerPos() : null;
        }
        return null;
    }
}
