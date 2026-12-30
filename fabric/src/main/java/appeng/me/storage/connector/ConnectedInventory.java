package appeng.me.storage.connector;

import java.util.function.BooleanSupplier;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.lookup.v1.block.BlockApiCache;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.KeyCounter;
import appeng.util.Platform;

/**
 * One inventory found by a connector, plus a snapshot of what it held the last time it was read.
 * <p>
 * The snapshot is only re-read when the inventory is marked {@link #dirty} (by a setChanged() of its block entity, a
 * block update, or our own insert/extract), so an idle chest costs nothing.
 */
public final class ConnectedInventory {
    /** The same limit as for storage buses: some storages claim to hold more than can be added up. */
    private static final long MAX_REPORTED_AMOUNT = 1L << 42;

    final BlockPos pos;
    final Direction side;
    final BlockState state;
    StorageIdentity identity;
    private final BlockApiCache<Storage<ItemVariant>, @Nullable Direction> cache;
    private KeyCounter contents = new KeyCounter();
    private int slots;
    private int usedSlots;
    private boolean alive = true;
    boolean dirty = true;

    /**
     * @param onInvalidate not needed here: the cache looks for the storage each time, and changed blocks are noticed by
     *                     {@link ConnectorIndex}
     */
    ConnectedInventory(ServerLevel level, BlockPos pos, Direction side, BlockState state, StorageIdentity identity,
            BooleanSupplier ownerValid, Runnable onInvalidate) {
        this.pos = pos;
        this.side = side;
        this.state = state;
        this.identity = identity;
        this.cache = BlockApiCache.create(ItemStorage.SIDED, level, pos);
    }

    /** The inventory of a block, as {@link #handler} gives it. */
    @Nullable
    static Object find(ServerLevel level, BlockPos pos, Direction side) {
        return ItemStorage.SIDED.find(level, pos, side);
    }

    @Nullable
    Storage<ItemVariant> handler() {
        return alive ? cache.find(side) : null;
    }

    /**
     * Re-reads the inventory and applies the difference to {@code totals}.
     *
     * @return true if some key may now have a zero amount in {@code totals}
     */
    boolean refresh(KeyCounter totals) {
        dirty = false;
        var now = new KeyCounter();
        slots = 0;
        usedSlots = 0;
        var storage = handler();
        if (storage != null) {
            for (var view : storage) {
                slots++;
                if (!view.isResourceBlank() && view.getAmount() > 0) {
                    usedSlots++;
                    now.add(AEItemKey.of(view.getResource()), Math.min(view.getAmount(), MAX_REPORTED_AMOUNT));
                }
            }
        }
        totals.removeAll(contents);
        totals.addAll(now);
        contents = now;
        return true;
    }

    /** Removes this inventory's contribution from {@code totals} and stops using it. */
    void detach(KeyCounter totals) {
        totals.removeAll(contents);
        contents = new KeyCounter();
        slots = 0;
        usedSlots = 0;
        alive = false;
    }

    /**
     * A storage chooses its slots itself, so this is for whole inventories.
     *
     * @param intoEmpty false: only if it already holds {@code what}; true: only if it does not
     */
    long insert(AEItemKey what, long amount, boolean simulate, boolean intoEmpty) {
        if (intoEmpty == contents.get(what) > 0) {
            return 0;
        }
        var storage = handler();
        if (storage == null) {
            return 0;
        }
        try (var tx = Platform.openOrJoinTx()) {
            long inserted = storage.insert(what.toVariant(), amount, tx);
            if (inserted > 0 && !simulate) {
                tx.commit();
                dirty = true;
            }
            return inserted;
        }
    }

    long extract(AEItemKey what, long amount, boolean simulate) {
        if (contents.get(what) <= 0) {
            return 0;
        }
        var storage = handler();
        if (storage == null) {
            return 0;
        }
        try (var tx = Platform.openOrJoinTx()) {
            long extracted = storage.extract(what.toVariant(), amount, tx);
            if (extracted > 0 && !simulate) {
                tx.commit();
                dirty = true;
            }
            return extracted;
        }
    }

    int slotCount() {
        return slots;
    }

    int usedSlots() {
        return usedSlots;
    }
}
