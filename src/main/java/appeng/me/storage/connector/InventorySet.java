package appeng.me.storage.connector;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;

import appeng.api.AECapabilities;
import appeng.api.stacks.KeyCounter;
import appeng.core.AppEng;
import appeng.blockentity.connector.ConnectorBlockEntity;
import appeng.core.ConnectorConfig;
import appeng.core.definitions.connector.ConnectorTags;
import appeng.block.connector.ConnectorType;
import appeng.me.storage.connector.ConnectorIndex.Kind;
import appeng.me.storage.connector.ConnectorIndex.Watch;

/**
 * Everything a connector knows about the inventories around it: which ones are connected (topology) and what they
 * hold (contents). Both are only recomputed after an event said they might have changed.
 */
public final class InventorySet {
    private record Candidate(BlockPos pos, Direction side, BlockState state, StorageIdentity identity,
            Object handler) {
    }

    private final ConnectorBlockEntity owner;
    private final KeyCounter totals = new KeyCounter();
    private Map<BlockPos, ConnectedInventory> byPos = new LinkedHashMap<>();
    private List<ConnectedInventory> list = List.of();
    private boolean topologyDirty = true;
    private boolean contentDirty;
    private boolean disposed;
    private int duplicates;

    public InventorySet(ConnectorBlockEntity owner) {
        this.owner = owner;
    }

    List<ConnectedInventory> list() {
        return list;
    }

    KeyCounter totals() {
        return totals;
    }

    /** Brings topology and contents up to date. Cheap when nothing changed. */
    public void flush() {
        if (topologyDirty) {
            rescan();
        }
        if (!contentDirty) {
            return;
        }
        // A storage may have been linked to or unlinked from a controller
        if (owner.getLevel() instanceof ServerLevel level) {
            for (var inv : list) {
                if (inv.dirty && level.isLoaded(inv.pos) && !inv.identity.equals(
                        StorageIdentity.resolve(level, inv.pos, level.getBlockState(inv.pos)))) {
                    topologyDirty = true;
                    rescan();
                    break;
                }
            }
        }
        contentDirty = false;
        boolean removed = false;
        for (var inv : list) {
            if (inv.dirty) {
                removed |= inv.refresh(totals);
            }
        }
        if (removed) {
            totals.removeZeros();
        }
    }

    public void markTopologyDirty() {
        if (disposed) {
            return;
        }
        topologyDirty = true;
        ConnectorIndex.queueRescan(this);
    }

    /** Called after our own insert/extract, which flag the touched inventories themselves. */
    void markContentChecked() {
        contentDirty = true;
    }

    void markContentDirty(@Nullable ConnectedInventory inv) {
        if (inv != null) {
            inv.dirty = true;
            contentDirty = true;
        }
    }

    void markAllContentDirty() {
        for (var inv : list) {
            inv.dirty = true;
        }
        contentDirty = !list.isEmpty();
    }

    void rescanIfDirty() {
        if (topologyDirty) {
            rescan();
        }
    }

    /** A watched block was updated (placed, broken, changed state). Decide what has to be redone. */
    void onWatchedBlockChanged(Watch w, ServerLevel level, BlockPos pos, BlockState state) {
        if (topologyDirty || disposed) {
            return;
        }
        boolean replaced = state.getBlock() != w.state().getBlock() || chestTypeChanged(w.state(), state);
        switch (w.kind()) {
            case INVENTORY, MEMBER -> {
                if (replaced) {
                    markTopologyDirty();
                } else {
                    markContentDirty(w.inv());
                }
            }
            case PASS, DUPLICATE -> {
                if (replaced) {
                    markTopologyDirty();
                }
            }
            case NONE -> {
                if (isPassThrough(state) || owner.connectorType().passesThrough(state)
                        || candidate(level, pos, state, w.side()) != null) {
                    markTopologyDirty();
                }
            }
        }
    }

    private boolean isPassThrough(BlockState state) {
        return state.is(ConnectorTags.TRIMS);
    }

    @Nullable
    private Candidate candidate(ServerLevel level, BlockPos pos, BlockState state, Direction side) {
        if (state.isAir() || !owner.connectorType().accepts(state) || state.is(ConnectorTags.SKIP)
                || ConnectorConfig.blacklist().contains(state)) {
            return null;
        }
        // Never read a part of an ME network, that would loop back into it
        if (BuiltInRegistries.BLOCK.getKey(state.getBlock()).getNamespace().equals(AppEng.MOD_ID)
                || level.getCapability(AECapabilities.IN_WORLD_GRID_NODE_HOST, pos, null) != null) {
            return null;
        }
        var handler = level.getCapability(Capabilities.ItemHandler.BLOCK, pos, side);
        if (handler == null) {
            return null;
        }
        var identity = StorageIdentity.resolve(level, pos, state);
        return identity == null ? null : new Candidate(pos, side, state, identity, handler);
    }

    private void rescan() {
        topologyDirty = false;
        if (disposed || !(owner.getLevel() instanceof ServerLevel level) || !owner.isOnline()) {
            return;
        }
        var index = ConnectorIndex.get(level);
        index.unwatchAll(this);
        var released = InventoryClaims.release(this);

        BlockPos origin = owner.getBlockPos();
        ConnectorType type = owner.connectorType();
        int range = ConnectorConfig.SCAN_RANGE.getAsInt();
        long maxDistSqr = (long) range * range;
        int budget = ConnectorConfig.MAX_SCANNED_BLOCKS.getAsInt();
        boolean onlyTrims = ConnectorConfig.ONLY_TRIMS_CONNECT.getAsBoolean();

        var candidates = new ArrayList<Candidate>();
        var visited = new LongOpenHashSet();
        visited.add(origin.asLong());
        var queue = new ArrayDeque<BlockPos>();
        queue.add(origin);

        while (!queue.isEmpty() && budget > 0) {
            var cur = queue.poll();
            for (var d : Direction.values()) {
                var p = cur.relative(d);
                if (!visited.add(p.asLong()) || p.distSqr(origin) > maxDistSqr) {
                    continue;
                }
                budget--;
                if (!level.isLoaded(p)) {
                    // Rescan when it loads; never load chunks ourselves.
                    index.watchChunk(this, p);
                    continue;
                }

                var side = d.getOpposite();
                var state = level.getBlockState(p);
                if (isPassThrough(state)) {
                    queue.add(p);
                    index.watch(this, p, new Watch(this, Kind.PASS, side, state, null));
                    continue;
                }
                var candidate = candidate(level, p, state, side);
                if (candidate != null) {
                    candidates.add(candidate);
                    if (!onlyTrims) {
                        queue.add(p);
                    }
                } else if (!type.passesThrough(state) || state.is(ConnectorTags.SKIP)
                        || ConnectorConfig.blacklist().contains(state)) {
                    index.watch(this, p, new Watch(this, Kind.NONE, side, state, null));
                } else {
                    // Parts of the storage mod without an inventory of their own
                    queue.add(p);
                    index.watch(this, p, new Watch(this, Kind.PASS, side, state, null));
                }
            }
        }

        // Controllers first, so the storages behind them are not mounted a second time
        candidates.sort(Comparator.comparing(c -> !c.identity().aggregate()));

        var old = byPos;
        var next = new LinkedHashMap<BlockPos, ConnectedInventory>();
        Set<Object> handlers = new HashSet<>();
        boolean removed = false;
        duplicates = 0;
        for (var c : candidates) {
            // Several blocks of one multiblock may hand out the very same handler
            if (!handlers.add(c.handler())
                    || !InventoryClaims.claim(this, c.identity().keys(), c.identity().aggregate())) {
                // The other half of a double chest is not worth reporting
                if (!c.state().hasProperty(ChestBlock.TYPE)) {
                    duplicates++;
                }
                index.watch(this, c.pos(), new Watch(this, Kind.DUPLICATE, c.side(), c.state(), null));
                continue;
            }
            var inv = old.remove(c.pos());
            if (inv != null && (inv.side != c.side() || inv.state != c.state())) {
                inv.detach(totals);
                removed = true;
                inv = null;
            }
            if (inv == null) {
                inv = new ConnectedInventory(level, c.pos(), c.side(), c.state(), c.identity(),
                        () -> !owner.isRemoved(), this::markTopologyDirty);
            } else {
                inv.identity = c.identity();
                inv.dirty = true;
            }
            next.put(c.pos(), inv);
            index.watch(this, c.pos(), new Watch(this, Kind.INVENTORY, c.side(), c.state(), inv));
            for (var member : c.identity().members()) {
                if (level.isLoaded(member)) {
                    index.watch(this, member,
                            new Watch(this, Kind.MEMBER, c.side(), level.getBlockState(member), inv));
                } else {
                    index.watchChunk(this, member);
                }
            }
        }
        InventoryClaims.wake(released);

        for (var gone : old.values()) {
            gone.detach(totals);
            removed = true;
        }
        if (removed) {
            totals.removeZeros();
        }
        byPos = next;
        list = List.copyOf(next.values());
        contentDirty = list.stream().anyMatch(inv -> inv.dirty);
    }

    private static boolean chestTypeChanged(BlockState before, BlockState after) {
        return before.hasProperty(ChestBlock.TYPE) && after.hasProperty(ChestBlock.TYPE)
                && before.getValue(ChestBlock.TYPE) != after.getValue(ChestBlock.TYPE);
    }

    /** Stop reading anything and free the storages for other connectors. */
    public void release() {
        if (owner.getLevel() instanceof ServerLevel level) {
            ConnectorIndex.remove(level, this);
        }
        var released = InventoryClaims.release(this);
        for (var inv : list) {
            inv.detach(totals);
        }
        byPos = new LinkedHashMap<>();
        list = List.of();
        totals.clear();
        contentDirty = false;
        duplicates = 0;
        topologyDirty = true;
        InventoryClaims.wake(released);
    }

    /** The owner is gone or unloaded. */
    public void dispose() {
        disposed = true;
        release();
    }

    public void revive() {
        disposed = false;
        topologyDirty = true;
    }

    public Usage usage() {
        flush();
        int slots = 0;
        int used = 0;
        for (var inv : list) {
            slots += inv.slotCount();
            used += inv.usedSlots();
        }
        return new Usage(list.size(), slots, used, totals.size(), duplicates);
    }

    public record Usage(int inventories, int slots, int usedSlots, int itemTypes, int duplicates) {
    }
}
