package appeng.resourcecells.compat;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;

import appeng.api.config.Actionable;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.StorageHelper;
import appeng.helpers.InterfaceLogic;

/**
 * The items of a network, as they were when this was created: one slot for each kind and an empty one that takes
 * everything. Only meant to be used right away, not to be kept.
 */
class NetworkItemHandler implements IItemHandler {
    private final InterfaceLogic logic;
    private final List<Slot> slots = new ArrayList<>();

    NetworkItemHandler(InterfaceLogic logic) {
        this.logic = logic;
        var grid = getGrid();
        if (grid != null) {
            for (var entry : grid.getStorageService().getCachedInventory()) {
                if (entry.getKey() instanceof AEItemKey item && entry.getLongValue() > 0) {
                    slots.add(new Slot(item, entry.getLongValue()));
                }
            }
        }
    }

    static long extract(InterfaceLogic logic, IGrid grid, AEItemKey item, long amount) {
        return StorageHelper.poweredExtraction(grid.getEnergyService(), grid.getStorageService().getInventory(), item,
                amount, IActionSource.ofMachine(logic), Actionable.MODULATE);
    }

    private IGrid getGrid() {
        var node = logic.getActionableNode();
        return node != null && node.isActive() ? node.getGrid() : null;
    }

    @Override
    public int getSlots() {
        return slots.size() + 1;
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return extractItem(slot, Integer.MAX_VALUE, true);
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        var grid = getGrid();
        var item = AEItemKey.of(stack);
        // Trying each slot would ask the whole network again every time
        if (slot != slots.size() || grid == null || item == null) {
            return stack;
        }
        var inserted = (int) StorageHelper.poweredInsert(grid.getEnergyService(),
                grid.getStorageService().getInventory(), item, stack.getCount(), IActionSource.ofMachine(logic),
                Actionable.ofSimulate(simulate));
        return inserted > 0 ? stack.copyWithCount(stack.getCount() - inserted) : stack;
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (slot < 0 || slot >= slots.size() || amount <= 0) {
            return ItemStack.EMPTY;
        }
        var content = slots.get(slot);
        var extracted = Math.min(Math.min(amount, content.item.getMaxStackSize()), content.amount);
        if (!simulate) {
            var grid = getGrid();
            extracted = grid != null ? extract(logic, grid, content.item, extracted) : 0;
            content.amount -= extracted;
        }
        return extracted > 0 ? content.item.toStack((int) extracted) : ItemStack.EMPTY;
    }

    @Override
    public int getSlotLimit(int slot) {
        return Integer.MAX_VALUE;
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return slot == slots.size();
    }

    private static final class Slot {
        private final AEItemKey item;
        private long amount;

        private Slot(AEItemKey item, long amount) {
            this.item = item;
            this.amount = amount;
        }
    }
}
