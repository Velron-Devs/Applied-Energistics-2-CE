/*
 * Based on Applied More Machines (https://github.com/XinXi1337/Applied_More_Machines) by XinXi.
 * MIT License, see META-INF/licenses/AppliedMoreMachines.txt.
 */
package appeng.blockentity.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.helpers.machines.ContainerProtection;

/**
 * Keeps its owner from breaking full containers, or moves what is in them into the network.
 *
 * @see ContainerProtection
 */
public class ContainerProtectionBlockEntity extends MachineBlockEntity {
    public static final double ENERGY_PER_TICK = 3.2;
    public static final long DEFAULT_THRESHOLD = 1024;

    @Nullable
    private UUID owner;
    private long threshold = DEFAULT_THRESHOLD;
    private boolean protecting = true;
    private boolean collecting;
    /** Drops that did not fit into the network after all. */
    private final List<ItemStack> pending = new ArrayList<>();

    private boolean powered;
    private long lastPaid = -1;

    public ContainerProtectionBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, 4_000);
    }

    @Override
    public void setOwner(Player player) {
        super.setOwner(player);
        owner = player.getUUID();
        saveChanges();
    }

    public boolean isOwner(Player player) {
        return player.getUUID().equals(owner);
    }

    public long getThreshold() {
        return threshold;
    }

    public void setThreshold(long threshold) {
        this.threshold = Math.max(0, threshold);
        saveChanges();
    }

    public boolean isProtecting() {
        return protecting;
    }

    public void setProtecting(boolean protecting) {
        this.protecting = protecting;
        saveChanges();
    }

    public boolean isCollecting() {
        return collecting;
    }

    public void setCollecting(boolean collecting) {
        this.collecting = collecting;
        saveChanges();
    }

    public boolean isPowered() {
        return powered && isOnline();
    }

    public boolean hasPending() {
        return !pending.isEmpty();
    }

    @Override
    protected boolean serverTick(ServerLevel level) {
        // The time that a chunk was not loaded is not paid for
        var now = level.getGameTime();
        var ticks = lastPaid < 0 ? 1 : Math.clamp(now - lastPaid, 1, 20);
        lastPaid = now;
        var cost = ENERGY_PER_TICK * ticks;
        powered = isOnline()
                && extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.ONE) >= cost - 0.01;
        ContainerProtection.setActive(this, powered);

        if (powered && hasPending()) {
            var stored = new ArrayList<>(pending);
            pending.clear();
            stored.forEach(this::store);
        }
        return false;
    }

    /** Whether the network has room for each of these. */
    public boolean hasRoomFor(KeyCounter contents) {
        var storage = getStorage();
        if (storage == null) {
            return false;
        }
        for (var entry : contents) {
            if (storage.insert(entry.getKey(), entry.getLongValue(), Actionable.SIMULATE, source) < entry
                    .getLongValue()) {
                return false;
            }
        }
        return true;
    }

    /** Puts a stack into the network, and keeps what does not fit until it does. */
    public void store(ItemStack stack) {
        var storage = getStorage();
        var key = AEItemKey.of(stack);
        if (key == null) {
            return;
        }
        var stored = storage == null ? 0 : storage.insert(key, stack.getCount(), Actionable.MODULATE, source);
        if (stored < stack.getCount()) {
            pending.add(stack.copyWithCount(stack.getCount() - (int) stored));
        }
        saveChanges();
    }

    @Nullable
    private MEStorage getStorage() {
        var grid = getMainNode().getGrid();
        return grid == null ? null : grid.getStorageService().getInventory();
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        if (level != null && !level.isClientSide()) {
            ContainerProtection.setActive(this, false);
        }
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        if (level != null && !level.isClientSide()) {
            ContainerProtection.setActive(this, false);
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        if (owner != null) {
            data.putUUID("owner", owner);
        }
        data.putLong("threshold", threshold);
        data.putBoolean("protect", protecting);
        data.putBoolean("collect", collecting);
        var list = new ListTag();
        for (var stack : pending) {
            // Counts over 99 are not possible, these come from item entities
            list.add(stack.save(registries));
        }
        data.put("pending", list);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        owner = data.hasUUID("owner") ? data.getUUID("owner") : null;
        if (data.contains("threshold")) {
            threshold = data.getLong("threshold");
            protecting = data.getBoolean("protect");
        }
        collecting = data.getBoolean("collect");
        pending.clear();
        for (var tag : data.getList("pending", Tag.TAG_COMPOUND)) {
            ItemStack.parse(registries, tag).ifPresent(pending::add);
        }
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        drops.addAll(pending);
    }

    @Override
    public void clearContent() {
        super.clearContent();
        pending.clear();
    }
}
