/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.me.cells;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongMaps;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;

import appeng.api.config.Actionable;
import appeng.api.config.FuzzyMode;
import appeng.api.config.IncludeExclude;
import appeng.api.ids.AEComponents;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.CellContentSummary;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.StorageCells;
import appeng.api.storage.cells.CellState;
import appeng.api.storage.cells.IBasicCellItem;
import appeng.api.storage.cells.ISaveProvider;
import appeng.api.storage.cells.StorageCell;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.core.AEConfig;
import appeng.core.definitions.AEItems;
import appeng.items.storage.BasicStorageCell;
import appeng.resourcecells.SimpleKeyType;
import appeng.util.ConfigInventory;
import appeng.util.SaturatingMath;
import appeng.util.prioritylist.FuzzyPriorityList;
import appeng.util.prioritylist.IPartitionList;

public class BasicCellInventory implements StorageCell {
    private static final int MAX_ITEM_TYPES = 63;

    @Nullable
    private final ISaveProvider container;
    private final AEKeyType keyType;
    private final IPartitionList partitionList;
    private final IncludeExclude partitionListMode;
    private final boolean typeless;
    private int maxItemTypes;
    private int storedItems;
    private long storedItemCount;
    private Object2LongMap<AEKey> storedAmounts;
    private final ItemStack i;
    private final IBasicCellItem cellType;
    private final long maxItemsPerType; // max items per type, basically infinite unless there is a distribution card.
    private final boolean hasVoidUpgrade;
    private boolean isPersisted = true;
    /**
     * Set if the content is kept in the world save, which is not accessible here (client side). The inventory then only
     * knows a summary of the content and must not be changed.
     */
    private final boolean readOnly;
    private static final int SUMMARY_STACKS = 10;

    private BasicCellInventory(IBasicCellItem cellType, ItemStack o, @Nullable ISaveProvider container) {
        this.i = o;
        this.keyType = cellType.getKeyType();
        this.cellType = cellType;
        this.maxItemTypes = this.cellType.getTotalTypes(this.i);

        this.typeless = this.maxItemTypes == BasicStorageCell.UNLIMITED_TYPES;
        if (this.typeless) {
            int limit = AEConfig.instance().getTypelessCellTypeLimit();
            if (limit > 0) {
                this.maxItemTypes = limit;
            }
        } else if (this.maxItemTypes > MAX_ITEM_TYPES) {
            this.maxItemTypes = MAX_ITEM_TYPES;
        }
        if (this.maxItemTypes < 1) {
            this.maxItemTypes = 1;
        }

        this.container = container;
        this.readOnly = this.typeless && o.has(AEComponents.STORAGE_CELL_UUID) && TypelessCellStorage.get() == null;
        var summary = this.readOnly ? o.get(AEComponents.STORAGE_CELL_SUMMARY) : null;
        if (summary != null) {
            this.storedItems = summary.types();
            this.storedItemCount = summary.count();
        } else {
            var storedStacks = getStoredStacks();
            this.storedItems = storedStacks.size();
            this.storedItemCount = storedStacks.stream().mapToLong(GenericStack::amount)
                    .reduce(0, SaturatingMath::add);
        }
        this.storedAmounts = null;

        // Updates the partition list and mode based on installed upgrades and the configured filter.
        var builder = IPartitionList.builder();

        var upgrades = getUpgradesInventory();
        var config = getConfigInventory();

        boolean hasInverter = upgrades.isInstalled(AEItems.INVERTER_CARD);
        boolean isFuzzy = upgrades.isInstalled(AEItems.FUZZY_CARD);
        if (isFuzzy) {
            builder.fuzzyMode(getFuzzyMode());
        }

        builder.addAll(config.keySet());

        partitionListMode = (hasInverter ? IncludeExclude.BLACKLIST : IncludeExclude.WHITELIST);
        partitionList = builder.build();

        // Check for equal distribution card.
        if (upgrades.isInstalled(AEItems.EQUAL_DISTRIBUTION_CARD)
                && (!this.typeless
                        || !isFuzzy && partitionListMode == IncludeExclude.WHITELIST && !config.keySet().isEmpty())) {
            // Compute max possible amount of types based on whitelist size, and bound by type limit.
            long maxTypes = Integer.MAX_VALUE;
            if (!isFuzzy && partitionListMode == IncludeExclude.WHITELIST && !config.keySet().isEmpty()) {
                maxTypes = config.keySet().size();
            }
            maxTypes = Math.min(maxTypes, this.maxItemTypes);

            long totalStorage = SaturatingMath.multiply(
                    Math.max(0, getTotalBytes() - SaturatingMath.multiply(getBytesPerType(), maxTypes)),
                    getAmountPerByte());
            // Technically not exactly evenly distributed, but close enough!
            this.maxItemsPerType = totalStorage / maxTypes + (totalStorage % maxTypes > 0 ? 1 : 0);
        } else {
            this.maxItemsPerType = Long.MAX_VALUE;
        }

        this.hasVoidUpgrade = upgrades.isInstalled(AEItems.VOID_CARD);
    }

    private List<GenericStack> getStoredStacks() {
        var id = this.typeless ? i.get(AEComponents.STORAGE_CELL_UUID) : null;
        if (id != null) {
            var storage = TypelessCellStorage.get();
            if (storage != null) {
                return storage.getContent(id);
            }
            var summary = i.get(AEComponents.STORAGE_CELL_SUMMARY);
            return summary != null ? summary.top() : List.of();
        }
        return i.getOrDefault(AEComponents.STORAGE_CELL_INV, List.of());
    }

    /**
     * Stores the content of a typeless cell in the world save, leaving only a reference and a summary on the item.
     */
    private void persistExternally(TypelessCellStorage storage, List<GenericStack> stacks, long itemCount) {
        var id = i.get(AEComponents.STORAGE_CELL_UUID);
        i.remove(AEComponents.STORAGE_CELL_INV);
        if (stacks.isEmpty()) {
            if (id != null) {
                storage.setContent(id, stacks);
            }
            i.remove(AEComponents.STORAGE_CELL_UUID);
            i.remove(AEComponents.STORAGE_CELL_SUMMARY);
            return;
        }
        if (id == null) {
            id = UUID.randomUUID();
            i.set(AEComponents.STORAGE_CELL_UUID, id);
        }
        storage.setContent(id, stacks);
        i.set(AEComponents.STORAGE_CELL_SUMMARY, summarize(stacks, itemCount));
    }

    /**
     * What the item of a typeless cell shows about its content on the client.
     */
    public static CellContentSummary summarize(List<GenericStack> stacks, long itemCount) {
        var top = stacks.stream()
                .sorted(Comparator.comparingLong(GenericStack::amount).reversed())
                .limit(SUMMARY_STACKS)
                .toList();
        return new CellContentSummary(itemCount, stacks.size(), top);
    }

    public IncludeExclude getPartitionListMode() {
        return partitionListMode;
    }

    public boolean isPreformatted() {
        return !partitionList.isEmpty();
    }

    public boolean isFuzzy() {
        return partitionList instanceof FuzzyPriorityList;
    }

    public static BasicCellInventory createInventory(ItemStack o, @Nullable ISaveProvider container) {
        Objects.requireNonNull(o, "Cannot create cell inventory for null itemstack");

        if (!(o.getItem() instanceof IBasicCellItem cellType)) {
            return null;
        }

        if (!cellType.isStorageCell(o)) {
            // This is not an error. Items may decide to not be a storage cell temporarily.
            return null;
        }

        // The cell type's channel matches, so this cast is safe
        return new BasicCellInventory(cellType, o, container);
    }

    public static boolean isCell(ItemStack input) {
        return getStorageCell(input) != null;
    }

    private static IBasicCellItem getStorageCell(ItemStack input) {
        if (input != null && input.getItem() instanceof IBasicCellItem basicCellItem) {
            return basicCellItem;
        }

        return null;
    }

    @Override
    public boolean canFitInsideCell() {
        return cellType.storableInStorageCell() || getAvailableStacks().isEmpty();
    }

    protected Object2LongMap<AEKey> getCellItems() {
        if (this.storedAmounts == null) {
            this.storedAmounts = new Object2LongOpenHashMap<>();
            this.loadCellItems();
        }

        return this.storedAmounts;
    }

    @Override
    public void persist() {
        if (this.isPersisted || this.readOnly) {
            return;
        }

        // add new pretty stuff...
        var itemCount = 0L;
        var stacks = new ArrayList<GenericStack>(storedAmounts.size());

        for (var entry : this.storedAmounts.object2LongEntrySet()) {
            long amount = entry.getLongValue();
            itemCount = SaturatingMath.add(itemCount, amount);

            if (amount > 0) {
                stacks.add(new GenericStack(entry.getKey(), amount));
            }
        }

        var storage = this.typeless ? TypelessCellStorage.get() : null;
        if (storage != null) {
            persistExternally(storage, stacks, itemCount);
        } else if (stacks.isEmpty()) {
            i.remove(AEComponents.STORAGE_CELL_INV);
        } else {
            i.set(AEComponents.STORAGE_CELL_INV, stacks);
        }

        this.storedItems = this.storedAmounts.size();

        this.storedItemCount = itemCount;
        this.isPersisted = true;
    }

    protected void saveChanges() {
        // recalculate values
        this.storedItems = this.storedAmounts.size();
        this.storedItemCount = 0;
        for (var storedAmount : this.storedAmounts.values()) {
            this.storedItemCount = SaturatingMath.add(this.storedItemCount, storedAmount);
        }

        this.isPersisted = false;
        if (this.container != null) {
            this.container.saveChanges();
        } else {
            // if there is no ISaveProvider, store to NBT immediately
            this.persist();
        }
    }

    private void loadCellItems() {
        var stacks = getStoredStacks();
        for (var stack : stacks) {
            storedAmounts.put(stack.what(), stack.amount());
        }
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        for (var entry : Object2LongMaps.fastIterable(this.getCellItems())) {
            out.add(entry.getKey(), entry.getLongValue());
        }
    }

    @Override
    public int getEstimatedStackCount() {
        return this.getCellItems().size();
    }

    @Override
    public double getIdleDrain() {
        return this.cellType.getIdleDrain();
    }

    public FuzzyMode getFuzzyMode() {
        return this.cellType.getFuzzyMode(this.i);
    }

    public ConfigInventory getConfigInventory() {
        return this.cellType.getConfigInventory(this.i);
    }

    public IUpgradeInventory getUpgradesInventory() {
        return this.cellType.getUpgrades(this.i);
    }

    /**
     * How much of the stored resource fits into one byte. Typeless cells count like the DISKs of AE2 Things, one byte
     * per item (or bucket of fluid), instead of eight.
     */
    public int getAmountPerByte() {
        return typeless ? Math.max(1, keyType.getAmountPerByte() / 8) : keyType.getAmountPerByte();
    }

    /**
     * @return The id under which the content of a typeless cell is stored in the world, null if it has none yet.
     */
    @Nullable
    public UUID getDiskUUID() {
        return this.typeless ? i.get(AEComponents.STORAGE_CELL_UUID) : null;
    }

    public long getBytesPerType() {
        return this.cellType.getBytesPerTypeLong(this.i);
    }

    public boolean canHoldNewItem() {
        final long bytesFree = this.getFreeBytes();
        return (bytesFree > this.getBytesPerType()
                || bytesFree == this.getBytesPerType() && this.getUnusedItemCount() > 0)
                && this.getRemainingItemTypes() > 0
                && this.storedItemCount < Long.MAX_VALUE;
    }

    public long getTotalBytes() {
        return this.cellType.getBytesLong(this.i);
    }

    public long getFreeBytes() {
        return this.getTotalBytes() - this.getUsedBytes();
    }

    public AEKeyType getKeyType() {
        return keyType;
    }

    public boolean isTypeless() {
        return typeless;
    }

    /**
     * False if counting types means nothing: typeless cells take any number of them, and resources such as energy or
     * mana are a single one.
     */
    public boolean hasTypeLimit() {
        return !typeless && !(keyType instanceof SimpleKeyType);
    }

    /**
     * Like {@link #hasTypeLimit()}, but also true for typeless cells for which the config sets a limit.
     */
    public boolean canRunOutOfTypes() {
        return hasTypeLimit()
                || typeless && !(keyType instanceof SimpleKeyType)
                        && AEConfig.instance().getTypelessCellTypeLimit() > 0;
    }

    public long getTotalItemTypes() {
        return this.maxItemTypes;
    }

    public long getStoredItemCount() {
        return this.storedItemCount;
    }

    public long getStoredItemTypes() {
        return this.storedItems;
    }

    public long getRemainingItemTypes() {
        var bytesPerType = this.getBytesPerType();
        var basedOnStorage = bytesPerType > 0 ? this.getFreeBytes() / bytesPerType : Long.MAX_VALUE;
        var baseOnTotal = this.getTotalItemTypes() - this.getStoredItemTypes();
        return Math.min(basedOnStorage, baseOnTotal);
    }

    public long getUsedBytes() {
        // Rounded up to full bytes, without adding anything to the count, which may be close to Long.MAX_VALUE
        var bytesForItemCount = this.getStoredItemCount() / getAmountPerByte()
                + (this.getUnusedItemCount() > 0 ? 1 : 0);
        return SaturatingMath.add(
                SaturatingMath.multiply(this.getStoredItemTypes(), this.getBytesPerType()),
                bytesForItemCount);
    }

    public long getRemainingItemCount() {
        return getRemainingItemCount(0);
    }

    /**
     * @param reservedBytes Bytes that are not available for storing items.
     * @return How many more items fit. Limited so that the total item count of a cell always fits into a long.
     */
    private long getRemainingItemCount(long reservedBytes) {
        final long freeBytes = this.getFreeBytes() - reservedBytes;
        if (freeBytes < 0) {
            return 0;
        }
        final long remaining = SaturatingMath.add(
                SaturatingMath.multiply(freeBytes, getAmountPerByte()),
                this.getUnusedItemCount());
        return Math.min(remaining, Long.MAX_VALUE - this.getStoredItemCount());
    }

    public int getUnusedItemCount() {
        final int div = (int) (this.getStoredItemCount() % getAmountPerByte());

        if (div == 0) {
            return 0;
        }

        return getAmountPerByte() - div;
    }

    @Override
    public CellState getStatus() {
        if (this.getStoredItemTypes() == 0) {
            return CellState.EMPTY;
        }
        if (this.canHoldNewItem()) {
            return CellState.NOT_EMPTY;
        }
        if (this.getRemainingItemCount() > 0) {
            return keyType instanceof SimpleKeyType ? CellState.NOT_EMPTY : CellState.TYPES_FULL;
        }
        return CellState.FULL;
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (amount == 0 || this.readOnly || !keyType.contains(what)) {
            return 0;
        }

        if (!this.partitionList.matchesFilter(what, this.partitionListMode)) {
            return 0;
        }

        if (what.isHazardous() || this.cellType.isBlackListed(this.i, what)) {
            return 0;
        }

        // Run regular insert logic and then apply void upgrade to the returned value.
        long inserted = innerInsert(what, amount, mode);

        // In the event that a void card is being used on a (full) unformatted cell, ensure it doesn't void any items
        // that the cell isn't even storing and cannot store to begin with
        if (!isPreformatted() && hasVoidUpgrade && !canHoldNewItem()) {
            return getCellItems().containsKey(what) ? amount : inserted;
        }

        return hasVoidUpgrade ? amount : inserted;
    }

    // Inner insert for items that pass the filter.
    private long innerInsert(AEKey what, long amount, Actionable mode) {
        // Prevent non-empty storage cells from being recursively stored inside this cell
        if (what instanceof AEItemKey itemKey) {
            var stack = itemKey.toStack();

            var cellInv = StorageCells.getCellInventory(stack, null);
            if (cellInv != null && !cellInv.canFitInsideCell()) {
                return 0;
            }
        }

        var currentAmount = this.getCellItems().getLong(what);
        long remainingItemCount = this.getRemainingItemCount();

        // Deduct the required storage for a new type if the type is new
        if (currentAmount <= 0) {
            if (!canHoldNewItem()) {
                // No space for more types
                return 0;
            }

            remainingItemCount = getRemainingItemCount(this.getBytesPerType());
            if (remainingItemCount <= 0) {
                return 0;
            }
        }

        // Apply max items per type
        remainingItemCount = Math.max(0, Math.min(this.maxItemsPerType - currentAmount, remainingItemCount));

        if (amount > remainingItemCount) {
            amount = remainingItemCount;
        }

        if (mode == Actionable.MODULATE) {
            getCellItems().put(what, currentAmount + amount);
            this.saveChanges();
        }

        return amount;
    }

    @Override
    public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
        // Storage preference checks also probe cells from unrelated key spaces.
        // Avoid loading and searching their inventories for keys they cannot contain.
        if (this.readOnly || !keyType.contains(what)) {
            return 0;
        }
        var currentAmount = getCellItems().getLong(what);
        if (currentAmount > 0) {
            if (amount >= currentAmount) {
                if (mode == Actionable.MODULATE) {
                    getCellItems().remove(what, currentAmount);
                    this.saveChanges();
                }

                return currentAmount;
            } else {
                if (mode == Actionable.MODULATE) {
                    getCellItems().put(what, currentAmount - amount);
                    this.saveChanges();
                }

                return amount;
            }
        }

        return 0;
    }

    @Override
    public Component getDescription() {
        return i.getHoverName();
    }
}
