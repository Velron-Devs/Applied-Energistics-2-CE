package appeng.resourcecells.compat;

import com.google.common.primitives.Ints;

import appeng.api.config.Actionable;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.storage.StorageHelper;

/**
 * Lets a block act as if all of a resource in its network was inside of it.
 */
record NetworkResource(IManagedGridNode node, AEKey key, IActionSource source) {
    NetworkResource(IManagedGridNode node, AEKey key) {
        this(node, key, IActionSource.ofMachine(node::getNode));
    }

    int insert(int amount, boolean simulate) {
        var grid = node.getGrid();
        if (amount <= 0 || grid == null || !node.isActive()) {
            return 0;
        }
        return (int) StorageHelper.poweredInsert(grid.getEnergyService(), grid.getStorageService().getInventory(), key,
                amount, source, Actionable.ofSimulate(simulate));
    }

    int extract(int amount, boolean simulate) {
        var grid = node.getGrid();
        if (amount <= 0 || grid == null || !node.isActive()) {
            return 0;
        }
        return (int) StorageHelper.poweredExtraction(grid.getEnergyService(), grid.getStorageService().getInventory(),
                key, amount, source, Actionable.ofSimulate(simulate));
    }

    int stored() {
        return extract(Integer.MAX_VALUE, true);
    }

    int capacity() {
        return Ints.saturatedCast((long) stored() + insert(Integer.MAX_VALUE, true));
    }
}
