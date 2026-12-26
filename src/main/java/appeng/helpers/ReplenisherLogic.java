package appeng.helpers;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import appeng.api.ids.AEComponents;
import appeng.api.networking.IManagedGridNode;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;

/**
 * Logic of the ME replenisher: an interface with more slots that is able to stock arbitrarily large amounts.
 */
public class ReplenisherLogic extends InterfaceLogic {

    public static final int SLOTS = 18;
    private static final int UPGRADE_SLOTS = 2;
    /**
     * Huge stock amounts are crafted in several jobs of at most this many units.
     */
    private static final long CRAFTING_BATCH_UNITS = 4096;
    private static final String TAG_KEEP_EXCESS = "keepExcess";

    private boolean keepExcess;

    public ReplenisherLogic(IManagedGridNode gridNode, InterfaceLogicHost host, Item is) {
        super(gridNode, host, is, SLOTS, UPGRADE_SLOTS, true);
    }

    /**
     * @return The stored stacks, to be preserved in the item form of the replenisher when it is removed.
     */
    public List<GenericStack> getStoredContents() {
        var contents = new ArrayList<GenericStack>();
        var storage = getStorage();
        for (int i = 0; i < storage.size(); i++) {
            var stack = storage.getStack(i);
            if (stack != null) {
                contents.add(stack);
            }
        }
        return contents;
    }

    public void restoreContents(List<GenericStack> contents) {
        var storage = getStorage();
        storage.beginBatch();
        try {
            for (int i = 0; i < Math.min(storage.size(), contents.size()); i++) {
                storage.setStack(i, contents.get(i));
            }
        } finally {
            storage.endBatch();
        }
    }

    /**
     * Only upgrades are dropped. The stored stacks can be far too large to be dropped on the ground (and fluids can't
     * be dropped at all), so they are kept in the dropped block item instead.
     */
    @Override
    public void addDrops(List<ItemStack> drops) {
        for (var is : getUpgrades()) {
            if (!is.isEmpty()) {
                drops.add(is);
            }
        }
    }

    @Override
    protected boolean isAllowedInStorageSlot(int slot, AEKey what) {
        // Nesting filled replenishers would allow the item data to grow without bounds
        if (what instanceof AEItemKey itemKey && itemKey.toStack().has(AEComponents.REPLENISHER_CONTENTS)) {
            return false;
        }
        return super.isAllowedInStorageSlot(slot, what);
    }

    public boolean isKeepExcess() {
        return keepExcess;
    }

    public void setKeepExcess(boolean keepExcess) {
        if (this.keepExcess != keepExcess) {
            this.keepExcess = keepExcess;
            host.saveChanges();
            replan();
        }
    }

    @Override
    protected boolean keepsExcess() {
        return keepExcess;
    }

    @Override
    protected long getMaxCraftingRequest(AEKey what) {
        return CRAFTING_BATCH_UNITS * what.getAmountPerUnit();
    }

    @Override
    public void writeToNBT(CompoundTag tag, HolderLookup.Provider registries) {
        super.writeToNBT(tag, registries);
        tag.putBoolean(TAG_KEEP_EXCESS, keepExcess);
    }

    @Override
    public void readFromNBT(CompoundTag tag, HolderLookup.Provider registries) {
        // Has to be known before the plan is computed by the base class
        this.keepExcess = tag.getBoolean(TAG_KEEP_EXCESS);
        super.readFromNBT(tag, registries);
    }
}
