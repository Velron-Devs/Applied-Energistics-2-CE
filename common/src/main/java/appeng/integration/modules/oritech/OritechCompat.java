/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.integration.modules.oritech;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import rearth.oritech.api.energy.EnergyApi;
import rearth.oritech.api.fluid.FluidApi;
import rearth.oritech.api.item.ItemApi;
import rearth.oritech.block.blocks.addons.MachineAddonBlock;
import rearth.oritech.block.entity.MachineCoreEntity;
import rearth.oritech.block.entity.addons.AddonBlockEntity;
import rearth.oritech.util.MachineAddonController;

import appeng.api.storage.MEStorage;
import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.OritechBlockType;
import appeng.platform.LoaderInfo;

/**
 * The ME blocks for the machines of Oritech. What needs the API of a loader is in its OritechLookups. Only call this if
 * {@link #isActive()}, as the other classes here need Oritech.
 */
public final class OritechCompat {
    private OritechCompat() {
    }

    public static boolean isActive() {
        return LoaderInfo.isModLoaded(OritechBlockType.MOD_ID);
    }

    /** Creates the blocks, before the registries take them. */
    public static void init() {
        OritechContent.init();
    }

    /** Runs once all registries are filled. */
    public static void setup() {
        for (var block : List.of(OritechContent.ME_INTERFACE_ADDON, OritechContent.ME_INTERFACE_CORE)) {
            Upgrades.add(AEItems.CRAFTING_CARD, block, 1);
            Upgrades.add(AEItems.FUZZY_CARD, block, 1);
        }
    }

    /** Oritech registers the storages of its machine cores itself, it only has to know about ours. */
    public static void registerCoreStorages() {
        ItemApi.BLOCK.registerBlockEntity(OritechContent.ME_PATTERN_CORE_ENTITY::get);
        ItemApi.BLOCK.registerBlockEntity(OritechContent.ME_INTERFACE_CORE_ENTITY::get);
        FluidApi.BLOCK.registerBlockEntity(OritechContent.ME_PATTERN_CORE_ENTITY::get);
        FluidApi.BLOCK.registerBlockEntity(OritechContent.ME_INTERFACE_CORE_ENTITY::get);
        EnergyApi.BLOCK.registerBlockEntity(OritechContent.ME_PATTERN_CORE_ENTITY::get);
        EnergyApi.BLOCK.registerBlockEntity(OritechContent.ME_INTERFACE_CORE_ENTITY::get);
    }

    /** The blocks that cables connect to. */
    public static List<BlockEntityType<?>> gridNodeHosts() {
        return List.of(OritechContent.ME_DOCK_ENTITY.get(), OritechContent.ME_PATTERN_CORE_ENTITY.get(),
                OritechContent.ME_INTERFACE_CORE_ENTITY.get());
    }

    /**
     * Redirects the pushes of an adjacent pattern provider addon to the input slots of the machine. Other devices keep
     * seeing the machine as before.
     */
    @Nullable
    public static MEStorage machineInput(BlockEntity blockEntity, @Nullable Direction side) {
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

    /** The controller of the machine that this block is a part of. */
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
