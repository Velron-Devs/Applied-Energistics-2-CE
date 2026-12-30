/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.integration.modules.oritech;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import rearth.oritech.api.fluid.FluidApi;
import rearth.oritech.api.item.ItemApi;
import rearth.oritech.block.blocks.addons.MachineAddonBlock;
import rearth.oritech.block.entity.MachineCoreEntity;
import rearth.oritech.block.entity.addons.AddonBlockEntity;
import rearth.oritech.block.entity.processing.RefineryBlockEntity;
import rearth.oritech.util.MachineAddonController;
import rearth.oritech.util.ScreenProvider;

/**
 * The inventory of an Oritech machine, split into input and result slots. Oritech only tells them apart in the slot
 * list of the machine screen.
 */
public record OritechMachineLink(
        MachineAddonController machine,
        ItemApi.InventoryStorage inventory,
        @Nullable FluidApi.FluidStorage fluidStorage,
        int[] inputSlots,
        int[] outputSlots) {

    @Nullable
    public static OritechMachineLink resolve(@Nullable Level level, @Nullable BlockPos controllerPos) {
        if (level == null || controllerPos == null || !level.hasChunkAt(controllerPos)
                || !(level.getBlockEntity(controllerPos) instanceof MachineAddonController machine)) {
            return null;
        }

        var inventory = inventoryOf(machine);
        var slots = slotsOf(machine);
        if (inventory == null || slots == null) {
            return null;
        }

        var inputs = new ArrayList<Integer>();
        var outputs = new ArrayList<Integer>();
        for (var slot : slots) {
            if (slot.index() >= 0 && slot.index() < inventory.getSlotCount()) {
                (slot.output() ? outputs : inputs).add(slot.index());
            }
        }

        var fluids = machine instanceof FluidApi.BlockProvider provider ? provider.getFluidStorage(null) : null;
        return new OritechMachineLink(machine, inventory, fluids,
                inputs.stream().mapToInt(Integer::intValue).toArray(),
                outputs.stream().mapToInt(Integer::intValue).toArray());
    }

    @Nullable
    private static ItemApi.InventoryStorage inventoryOf(MachineAddonController machine) {
        if (machine instanceof ItemApi.BlockProvider provider) {
            var storage = provider.getInventoryStorage(null);
            if (storage != null) {
                return storage;
            }
        }
        return machine.getInventoryForAddon();
    }

    @Nullable
    private static List<ScreenProvider.GuiSlot> slotsOf(MachineAddonController machine) {
        var screen = machine.getScreenProvider();
        if (screen == null) {
            return null;
        }
        try {
            return screen.getGuiSlots();
        } catch (RuntimeException e) {
            // Some machines can only build this list once their multiblock is assembled
            return null;
        }
    }

    public boolean hasInputs() {
        return inputSlots.length > 0;
    }

    public boolean hasFluids() {
        return fluidStorage != null;
    }

    /** The refinery keeps the results of its modules in tanks which are not part of its own fluid storage. */
    public List<FluidApi.FluidStorage> fluidOutputs() {
        var result = new ArrayList<FluidApi.FluidStorage>();
        if (fluidStorage != null) {
            result.add(fluidStorage);
        }
        if (machine instanceof RefineryBlockEntity refinery) {
            for (int i = 1; i <= refinery.getModuleCount(); i++) {
                var tank = refinery.getOutputStorage(i);
                if (tank != null && tank != fluidStorage) {
                    result.add(tank);
                }
            }
        }
        return result;
    }

    /** The sides of the given position which touch the machine, its cores or its addons. */
    public static EnumSet<Direction> sidesFacingMachine(@Nullable Level level, BlockPos self,
            @Nullable BlockPos controllerPos) {
        var sides = EnumSet.noneOf(Direction.class);
        if (level == null || controllerPos == null) {
            return sides;
        }
        var controller = level.getBlockEntity(controllerPos);
        if (controller == null) {
            return sides;
        }
        for (var direction : Direction.values()) {
            var pos = self.relative(direction);
            if (!level.hasChunkAt(pos)) {
                continue;
            }
            BlockEntity neighbor = level.getBlockEntity(pos);
            if (pos.equals(controllerPos)
                    || neighbor instanceof MachineCoreEntity core && core.getCachedController() == controller
                    || neighbor instanceof AddonBlockEntity addon
                            && addon.getBlockState().getValue(MachineAddonBlock.ADDON_USED)
                            && addon.getControllerPos().equals(controllerPos)) {
                sides.add(direction);
            }
        }
        return sides;
    }
}
