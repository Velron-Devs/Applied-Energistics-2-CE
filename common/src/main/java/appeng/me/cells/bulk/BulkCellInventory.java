package appeng.me.cells.bulk;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.Actionable;
import appeng.api.crafting.IPatternDetails;
import appeng.api.ids.AEComponents;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.cells.CellState;
import appeng.api.storage.cells.ISaveProvider;
import appeng.api.storage.cells.StorageCell;
import appeng.core.definitions.AEItems;
import appeng.items.storage.BulkCellItem;

/**
 * Holds any amount of the one item it is partitioned for. With a compression card, that is any form of the item: the
 * content is counted in units of the smallest one. Based on MEGA Cells (LGPL-3.0).
 */
public class BulkCellInventory implements StorageCell {
    private final ItemStack stack;
    @Nullable
    private final ISaveProvider container;

    @Nullable
    private final AEItemKey filterItem;
    private final boolean compressionEnabled;
    @Nullable
    private AEItemKey storedItem;
    private CompressionChain chain;
    /**
     * The content, counted in the smallest item of the chain.
     */
    private BigInteger unitCount;
    /**
     * How many units the stored item is worth.
     */
    private BigInteger unitFactor;
    /**
     * The variant in the chain that the content is shown as.
     */
    private final int cutoff;

    @Nullable
    private List<IPatternDetails> patterns;
    private boolean isPersisted = true;

    public BulkCellInventory(ItemStack stack, @Nullable ISaveProvider container) {
        this.stack = stack;
        this.container = container;

        var cell = (BulkCellItem) stack.getItem();
        filterItem = cell.getConfigInventory(stack).getKey(0) instanceof AEItemKey item ? item : null;
        compressionEnabled = cell.getUpgrades(stack).isInstalled(AEItems.COMPRESSION_CARD);
        storedItem = stack.get(AEComponents.BULK_CELL_ITEM) instanceof AEItemKey item ? item : null;
        unitCount = stack.getOrDefault(AEComponents.BULK_CELL_UNIT_COUNT, BigInteger.ZERO);

        chain = CompressionChains.get(getMainItem());
        unitFactor = chain.getUnitFactor(getMainItem());

        // The recipes may have changed since the content was saved
        var savedFactor = stack.getOrDefault(AEComponents.BULK_CELL_UNIT_FACTOR, unitFactor);
        if (!savedFactor.equals(unitFactor) && savedFactor.signum() > 0) {
            unitCount = unitCount.multiply(unitFactor).divide(savedFactor);
        }

        var highest = Math.max(0, chain.size() - 1);
        var savedCutoff = stack.getOrDefault(AEComponents.BULK_CELL_CUTOFF, highest);
        cutoff = savedCutoff < 0 ? highest : Math.min(savedCutoff, highest);
    }

    @Nullable
    private AEItemKey getMainItem() {
        return storedItem != null ? storedItem : filterItem;
    }

    @Override
    public CellState getStatus() {
        if (isEmpty()) {
            return CellState.EMPTY;
        }
        return isFilterMismatched() ? CellState.FULL : CellState.NOT_EMPTY;
    }

    private boolean isEmpty() {
        return storedItem == null || unitCount.signum() < 1;
    }

    @Nullable
    public AEItemKey getStoredItem() {
        return storedItem;
    }

    public long getStoredAmount() {
        return CompressionChain.clamp(unitCount.divide(unitFactor), Long.MAX_VALUE);
    }

    /**
     * @return What is left over, in the smallest item, if the content is counted in the stored one.
     */
    public long getRemainingUnits() {
        return CompressionChain.clamp(unitCount.remainder(unitFactor), Long.MAX_VALUE);
    }

    @Nullable
    public AEItemKey getFilterItem() {
        return filterItem;
    }

    /**
     * Content that does not fit the partition can only be taken out. Another form of the same item does fit, and
     * becomes the stored one.
     */
    public boolean isFilterMismatched() {
        if (storedItem == null || storedItem.equals(filterItem)) {
            return false;
        }
        if (filterItem == null || !chain.contains(filterItem)) {
            return true;
        }
        storedItem = filterItem;
        unitFactor = chain.getUnitFactor(storedItem);
        return false;
    }

    public boolean isCompressionEnabled() {
        return compressionEnabled;
    }

    public CompressionChain getChain() {
        return chain;
    }

    /**
     * @return Null if the item cannot be compressed.
     */
    @Nullable
    public AEItemKey getCutoffItem() {
        return chain.isEmpty() ? null : chain.getItem(cutoff);
    }

    public boolean isCutoffLowered() {
        return !chain.isEmpty() && cutoff < chain.size() - 1;
    }

    /**
     * Changes the form that the content is shown as in the network.
     */
    public static void cycleCutoff(ItemStack stack, boolean backwards) {
        if (!(stack.getItem() instanceof BulkCellItem)) {
            return;
        }
        var cell = new BulkCellInventory(stack, null);
        if (!cell.chain.isEmpty()) {
            stack.set(AEComponents.BULK_CELL_CUTOFF,
                    Math.floorMod(cell.cutoff + (backwards ? 1 : -1), cell.chain.size()));
        }
    }

    List<IPatternDetails> getPatterns() {
        if (filterItem == null || !compressionEnabled || chain.isEmpty() || isFilterMismatched()) {
            return List.of();
        }
        if (patterns == null) {
            patterns = chain.getPatterns(cutoff);
        }
        return patterns;
    }

    @Override
    public double getIdleDrain() {
        return 5.0;
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (amount <= 0 || !(what instanceof AEItemKey item) || filterItem == null || isFilterMismatched()) {
            return 0;
        }
        if (!item.equals(filterItem) && (!compressionEnabled || !chain.contains(item))) {
            return 0;
        }

        if (mode == Actionable.MODULATE) {
            if (storedItem == null) {
                storedItem = filterItem;
            }
            unitCount = unitCount.add(BigInteger.valueOf(amount).multiply(chain.getUnitFactor(item)));
            saveChanges();
        }
        return amount;
    }

    @Override
    public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (amount <= 0 || isEmpty() || !(what instanceof AEItemKey item)) {
            return 0;
        }

        if (isFilterMismatched()) {
            // Without the partition, the leftovers have to come out in their own form
            amount = Math.min(amount, getAvailableStacks().get(item));
        } else if (!item.equals(storedItem) && (!compressionEnabled || !chain.contains(item))) {
            return 0;
        }

        var factor = chain.getUnitFactor(item);
        var extracted = CompressionChain.clamp(unitCount.divide(factor), amount);
        if (extracted > 0 && mode == Actionable.MODULATE) {
            unitCount = unitCount.subtract(BigInteger.valueOf(extracted).multiply(factor));
            if (unitCount.signum() < 1) {
                storedItem = null;
                chain = CompressionChains.get(filterItem);
                unitFactor = chain.getUnitFactor(filterItem);
                patterns = null;
            }
            saveChanges();
        }
        return extracted;
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        if (isEmpty()) {
            return;
        }

        var mismatched = isFilterMismatched();
        if (chain.isEmpty()) {
            out.add(storedItem, CompressionChain.clamp(unitCount, CompressionChain.STACK_LIMIT));
        } else if (compressionEnabled) {
            addStacks(chain.split(unitCount, cutoff), out);
        } else if (mismatched) {
            int stored = 0;
            while (!chain.getItem(stored).equals(storedItem)) {
                stored++;
            }
            addStacks(chain.split(unitCount, stored), out);
        } else {
            addStack(storedItem, CompressionChain.clamp(unitCount.divide(unitFactor), CompressionChain.STACK_LIMIT),
                    out);
        }
    }

    private static void addStacks(Map<AEItemKey, Long> stacks, KeyCounter out) {
        stacks.forEach((item, amount) -> addStack(item, amount, out));
    }

    private static void addStack(AEItemKey item, long amount, KeyCounter out) {
        if (amount > 0) {
            out.add(item, amount);
        }
    }

    @Override
    public boolean isPreferredStorageFor(AEKey what, IActionSource source) {
        return what instanceof AEItemKey item && (item.equals(storedItem) || item.equals(filterItem)
                || compressionEnabled && chain.contains(item));
    }

    @Override
    public boolean canFitInsideCell() {
        return filterItem == null && isEmpty();
    }

    @Override
    public Component getDescription() {
        return stack.getHoverName();
    }

    private void saveChanges() {
        isPersisted = false;
        if (container != null) {
            container.saveChanges();
        } else {
            persist();
        }
    }

    @Override
    public void persist() {
        if (isPersisted) {
            return;
        }
        if (isEmpty()) {
            stack.remove(AEComponents.BULK_CELL_ITEM);
            stack.remove(AEComponents.BULK_CELL_UNIT_COUNT);
            stack.remove(AEComponents.BULK_CELL_UNIT_FACTOR);
        } else {
            stack.set(AEComponents.BULK_CELL_ITEM, storedItem);
            stack.set(AEComponents.BULK_CELL_UNIT_COUNT, unitCount);
            stack.set(AEComponents.BULK_CELL_UNIT_FACTOR, unitFactor);
        }
        isPersisted = true;
    }
}
