package appeng.me.storage.connector;

import java.util.function.BooleanSupplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.KeyCounter;

public final class ConnectedInventory {
    final BlockPos pos;
    final Direction side;
    final BlockState state;
    StorageIdentity identity;
    boolean dirty;

    ConnectedInventory(ServerLevel level, BlockPos pos, Direction side, BlockState state, StorageIdentity identity,
            BooleanSupplier ownerValid, Runnable onInvalidate) {
        throw new AssertionError();
    }

    @Nullable
    static Object find(ServerLevel level, BlockPos pos, Direction side) {
        throw new AssertionError();
    }

    @Nullable
    Object handler() {
        throw new AssertionError();
    }

    boolean refresh(KeyCounter totals) {
        throw new AssertionError();
    }

    void detach(KeyCounter totals) {
        throw new AssertionError();
    }

    long insert(AEItemKey what, long amount, boolean simulate, boolean intoEmpty) {
        throw new AssertionError();
    }

    long extract(AEItemKey what, long amount, boolean simulate) {
        throw new AssertionError();
    }

    int slotCount() {
        throw new AssertionError();
    }

    int usedSlots() {
        throw new AssertionError();
    }
}
