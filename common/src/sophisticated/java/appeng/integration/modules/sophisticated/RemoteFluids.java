package appeng.integration.modules.sophisticated;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.BucketPickup;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEFluidKey;

/**
 * Pumping of source blocks between the world and the network. Ranges match the pump upgrade of Sophisticated.
 */
final class RemoteFluids {
    private static final int RANGE = 4;

    private RemoteFluids() {
    }

    /**
     * @param toWorld Whether fluid is placed from the network instead of being picked up into it.
     * @param listed  The fluids of the filter. Placing needs at least one.
     */
    static void interact(RemoteNetwork network, ServerLevel level, BlockPos center, @Nullable ServerPlayer player,
            List<AEFluidKey> listed, boolean toWorld) {
        // Placed storages act as a fake player, so that protection mods can still deny them
        Player actor = player != null ? player : SophisticatedPlatform.fakePlayer(level);
        if (toWorld) {
            place(network, level, center, actor, listed);
        } else {
            pickUp(network, level, center, actor, listed);
        }
    }

    private static boolean mayInteract(ServerLevel level, Player actor, BlockPos pos) {
        return level.isLoaded(pos) && level.mayInteract(actor, pos) && actor.mayBuild();
    }

    private static void place(RemoteNetwork network, ServerLevel level, BlockPos center, Player actor,
            List<AEFluidKey> listed) {
        for (var side : Direction.values()) {
            var pos = center.relative(side);
            if (side == Direction.UP || !mayInteract(level, actor, pos)) {
                continue;
            }
            var state = level.getBlockState(pos);
            if (!state.isAir() && (state.getFluidState().isEmpty() || state.getFluidState().isSource())) {
                continue;
            }
            for (var key : listed) {
                if (network.extract(key, AEFluidKey.AMOUNT_BUCKET, Actionable.SIMULATE) < AEFluidKey.AMOUNT_BUCKET) {
                    continue;
                }
                if (SophisticatedPlatform.placeBucket(level, actor, pos, key)) {
                    network.extract(key, AEFluidKey.AMOUNT_BUCKET, Actionable.MODULATE);
                    return;
                }
            }
        }
    }

    /** Picks up the closest source block that the network has room for. */
    private static void pickUp(RemoteNetwork network, ServerLevel level, BlockPos center, Player actor,
            List<AEFluidKey> listed) {
        var queue = new ArrayDeque<BlockPos>();
        var visited = new HashSet<BlockPos>();
        queue.add(center);
        visited.add(center);
        while (!queue.isEmpty()) {
            var pos = queue.poll();
            var fluidState = level.getFluidState(pos);
            if (fluidState.isSource() && level.getBlockState(pos).getBlock() instanceof BucketPickup pickup
                    && mayInteract(level, actor, pos)) {
                var key = AEFluidKey.of(fluidState.getType());
                if ((listed.isEmpty() || listed.contains(key))
                        && network.insert(key, AEFluidKey.AMOUNT_BUCKET,
                                Actionable.SIMULATE) >= AEFluidKey.AMOUNT_BUCKET) {
                    if (SophisticatedPlatform.pickUpBucket(level, actor, pos, pickup)) {
                        network.insert(key, AEFluidKey.AMOUNT_BUCKET, Actionable.MODULATE);
                        return;
                    }
                }
            }
            for (var side : Direction.values()) {
                var next = pos.relative(side);
                if (next.distSqr(center) < RANGE * RANGE && level.isLoaded(next) && visited.add(next)) {
                    queue.add(next);
                }
            }
        }
    }
}
