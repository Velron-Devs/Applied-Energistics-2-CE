/*
 * Based on Applied More Machines (https://github.com/XinXi1337/Applied_More_Machines) by XinXi.
 * MIT License, see META-INF/licenses/AppliedMoreMachines.txt.
 */
package appeng.helpers.machines;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.ChestBlock;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.KeyCounter;
import appeng.blockentity.machines.ContainerProtectionBlockEntity;
import appeng.core.localization.MachinesText;
import appeng.parts.automation.StackWorldBehaviors;

/**
 * Decides what happens when a player breaks a container and has a powered AE Container Protection somewhere. All of it
 * is on the server thread.
 */
public final class ContainerProtection {
    private static final Set<ContainerProtectionBlockEntity> ACTIVE = Collections
            .newSetFromMap(new WeakHashMap<>());

    /** While a block is being broken, takes the items that it drops. */
    @Nullable
    private static Capture capture;

    private record Capture(ServerLevel level, ContainerProtectionBlockEntity machine) {
    }

    private ContainerProtection() {
    }

    public static void setActive(ContainerProtectionBlockEntity machine, boolean active) {
        if (active) {
            ACTIVE.add(machine);
        } else {
            ACTIVE.remove(machine);
        }
    }

    private static List<ContainerProtectionBlockEntity> getMachines(ServerPlayer player) {
        if (ACTIVE.isEmpty()) {
            return List.of();
        }
        var machines = new ArrayList<ContainerProtectionBlockEntity>();
        for (var machine : ACTIVE) {
            if (!machine.isRemoved() && machine.isOwner(player) && machine.isPowered()
                    && machine.getLevel().getServer() == player.getServer()) {
                machines.add(machine);
            }
        }
        return machines;
    }

    /**
     * Refuses to break a protected container, and tells the player why.
     *
     * @return true if it may not be broken.
     */
    public static boolean refuse(ServerPlayer player, BlockPos pos) {
        var machines = getMachines(player);
        var reason = machines.isEmpty() ? null : getRefusal(machines, player.serverLevel(), pos);
        if (reason == null) {
            return false;
        }
        player.displayClientMessage(reason, true);
        // The client may have removed the block already
        player.connection.send(new ClientboundBlockUpdatePacket(player.level(), pos));
        var blockEntity = player.level().getBlockEntity(pos);
        var data = blockEntity == null ? null : blockEntity.getUpdatePacket();
        if (data != null) {
            player.connection.send(data);
        }
        return true;
    }

    @Nullable
    private static Component getRefusal(List<ContainerProtectionBlockEntity> machines, ServerLevel level,
            BlockPos pos) {
        var contents = count(level, pos, true);
        if (contents == null) {
            return null;
        }
        long total = 0;
        for (var entry : contents) {
            total = saturatedAdd(total, entry.getLongValue());
        }
        for (var machine : machines) {
            if (machine.isProtecting() && total > machine.getThreshold()) {
                return MachinesText.ProtectionRefused.text(total, machine.getThreshold());
            }
        }
        var collector = getCollector(machines);
        if (collector != null) {
            if (collector.hasPending()) {
                return MachinesText.ProtectionPending.text();
            }
            // The other half of a double chest stays
            if (!collector.hasRoomFor(count(level, pos, false))) {
                return MachinesText.ProtectionNoRoom.text();
            }
        }
        return null;
    }

    @Nullable
    private static ContainerProtectionBlockEntity getCollector(List<ContainerProtectionBlockEntity> machines) {
        for (var machine : machines) {
            if (machine.isCollecting() && !machine.isProtecting()) {
                return machine;
            }
        }
        return null;
    }

    /**
     * Breaks a block for a player, unless it is protected. If its contents are collected, what drops meanwhile goes
     * into the network.
     */
    public static boolean destroyBlock(ServerPlayer player, BlockPos pos, BooleanSupplier destroy) {
        var machines = getMachines(player);
        if (machines.isEmpty() || capture != null) {
            return destroy.getAsBoolean();
        }
        if (refuse(player, pos)) {
            return false;
        }
        var level = player.serverLevel();
        var collector = getCollector(machines);
        if (collector == null || count(level, pos, false) == null) {
            return destroy.getAsBoolean();
        }
        capture = new Capture(level, collector);
        try {
            return destroy.getAsBoolean();
        } finally {
            capture = null;
        }
    }

    /**
     * @return true if the entity is an item that went into the network instead of the world.
     */
    public static boolean capture(ServerLevel level, Entity entity) {
        if (capture == null || capture.level != level || entity.getClass() != ItemEntity.class) {
            return false;
        }
        capture.machine.store(((ItemEntity) entity).getItem());
        return true;
    }

    /**
     * @return The items in a container, or null if there is none.
     */
    @Nullable
    private static KeyCounter count(ServerLevel level, BlockPos pos, boolean wholeChest) {
        var blockEntity = level.getBlockEntity(pos);
        if (blockEntity == null) {
            return null;
        }
        var result = new KeyCounter();
        var state = blockEntity.getBlockState();
        var container = blockEntity instanceof Container c ? c : null;
        if (wholeChest && state.getBlock() instanceof ChestBlock chest) {
            container = ChestBlock.getContainer(chest, state, level, pos, true);
        }
        if (container != null) {
            for (var slot = 0; slot < container.getContainerSize(); slot++) {
                var stack = container.getItem(slot);
                if (!stack.isEmpty()) {
                    result.add(AEItemKey.of(stack), stack.getCount());
                }
            }
            return result;
        }

        // Storage of other mods, which may hold more than fits into stacks. Its sides may show different parts of it
        var found = false;
        for (var side : Direction.values()) {
            var strategy = StackWorldBehaviors.createExternalStorageStrategies(level, pos, side)
                    .get(AEKeyType.items());
            var storage = strategy == null ? null : strategy.createWrapper(false, () -> {
            });
            if (storage != null) {
                found = true;
                for (var entry : storage.getAvailableStacks()) {
                    result.set(entry.getKey(), Math.max(result.get(entry.getKey()), entry.getLongValue()));
                }
            }
        }
        return found ? result : null;
    }

    private static long saturatedAdd(long a, long b) {
        return a > Long.MAX_VALUE - b ? Long.MAX_VALUE : a + b;
    }

    /**
     * Reads a number with one of the suffixes k, m, g, t, p and e.
     *
     * @return -1 if it is not one.
     */
    public static long parse(String text) {
        text = text.strip().toLowerCase(Locale.ROOT);
        var factor = BigDecimal.ONE;
        if (!text.isEmpty()) {
            var suffix = "kmgtpe".indexOf(text.charAt(text.length() - 1));
            if (suffix >= 0) {
                factor = BigDecimal.TEN.pow(3 * (suffix + 1));
                text = text.substring(0, text.length() - 1).strip();
            }
        }
        if (!text.matches("\\d{1,19}([.,]\\d{1,18})?")) {
            return -1;
        }
        var value = new BigDecimal(text.replace(',', '.')).multiply(factor);
        return value.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) >= 0 ? Long.MAX_VALUE
                : value.longValue();
    }
}
