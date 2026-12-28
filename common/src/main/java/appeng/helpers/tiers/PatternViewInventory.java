package appeng.helpers.tiers;

import net.minecraft.world.item.ItemStack;

import appeng.api.inventories.BaseInternalInventory;
import appeng.api.inventories.InternalInventory;

public final class PatternViewInventory extends BaseInternalInventory {
    private final InternalInventory backing;
    private final int[] map;
    private final boolean direct;

    public PatternViewInventory(InternalInventory backing, int[] map, boolean direct) {
        this.backing = backing;
        this.map = map;
        this.direct = direct;
    }

    private int index(int slot) {
        return direct ? map[slot] : slot;
    }

    @Override
    public int size() {
        return map.length;
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return map[slot] < 0 ? ItemStack.EMPTY : backing.getStackInSlot(index(slot));
    }

    @Override
    public void setItemDirect(int slot, ItemStack stack) {
        if (!direct || map[slot] >= 0) {
            backing.setItemDirect(index(slot), stack);
        }
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return map[slot] >= 0;
    }
}
