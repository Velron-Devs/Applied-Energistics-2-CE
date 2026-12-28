/*
 * Based on AE2 Storage Warnings by Unfamily (MIT License).
 */

package appeng.helpers;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;

import appeng.api.implementations.blockentities.IChestOrDrive;
import appeng.api.networking.IGrid;
import appeng.api.stacks.AEKeyType;
import appeng.api.storage.StorageCells;
import appeng.api.storage.cells.CellState;
import appeng.api.storage.cells.StorageCell;
import appeng.core.definitions.AEItems;
import appeng.me.cells.BasicCellInventory;

/**
 * Finds the resource types for which the storage cells of a network are running out of space. The alert for a single
 * cell becoming full is {@link CellFullNotifier}.
 */
public final class StorageCapacityScanner {

    /**
     * @param types            True if the types are running out, otherwise the bytes are.
     * @param remainingPercent How much of the types or bytes is still free.
     */
    public record Warning(AEKeyType keyType, boolean types, int remainingPercent) {
    }

    private StorageCapacityScanner() {
    }

    /**
     * @param grid     The network whose drives and ME chests are checked, if any.
     * @param hostItem The item hosting the terminal, checked too if it is a storage cell itself (portable cells).
     * @param percent  Warn if at most this percentage is free.
     */
    public static List<Warning> scan(@Nullable IGrid grid, ItemStack hostItem, int percent) {
        var totals = new LinkedHashMap<AEKeyType, Totals>();

        if (grid != null) {
            for (var machineClass : grid.getMachineClasses()) {
                if (!IChestOrDrive.class.isAssignableFrom(machineClass)) {
                    continue;
                }
                for (var node : grid.getMachineNodes(machineClass)) {
                    var drive = (IChestOrDrive) node.getOwner();
                    for (int slot = 0; slot < drive.getCellCount(); slot++) {
                        add(totals, drive.getOriginalCellInventory(slot));
                    }
                }
            }
        }

        if (!hostItem.isEmpty()) {
            add(totals, StorageCells.getCellInventory(hostItem, null));
        }

        var warnings = new ArrayList<Warning>();
        for (var entry : totals.entrySet()) {
            var total = entry.getValue();
            // Running out of types takes priority over running out of bytes
            if (total.types > 0 && percentFree(total.usedTypes, total.types) <= percent) {
                warnings.add(new Warning(entry.getKey(), true, percentFree(total.usedTypes, total.types)));
            } else if (total.bytes > 0 && percentFree(total.usedBytes, total.bytes) <= percent) {
                warnings.add(new Warning(entry.getKey(), false, percentFree(total.usedBytes, total.bytes)));
            }
        }
        return warnings;
    }

    private static int percentFree(double used, double total) {
        return (int) Math.floor(100.0 * Math.max(0, total - used) / total);
    }

    private static void add(Map<AEKeyType, Totals> totals, @Nullable StorageCell cell) {
        if (!(cell instanceof BasicCellInventory basic)) {
            return;
        }
        // These are meant to be full, and destroy what no longer fits
        if (basic.getUpgradesInventory().isInstalled(AEItems.VOID_CARD)) {
            return;
        }

        var total = totals.computeIfAbsent(basic.getKeyType(), ignored -> new Totals());
        var status = basic.getStatus();

        total.bytes += basic.getTotalBytes();
        total.usedBytes += status == CellState.FULL ? basic.getTotalBytes() : basic.getUsedBytes();

        if (basic.canRunOutOfTypes()) {
            total.types += basic.getTotalItemTypes();
            total.usedTypes += status == CellState.TYPES_FULL ? basic.getTotalItemTypes() : basic.getStoredItemTypes();
        }
    }

    /**
     * Uses doubles, since the bytes of a few of the largest cells no longer fit into a long.
     */
    private static final class Totals {
        private double bytes;
        private double usedBytes;
        private double types;
        private double usedTypes;
    }
}
