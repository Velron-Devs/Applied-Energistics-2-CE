/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.me.service.soul;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;

import appeng.core.AEConfig;

/** Ensures a block is only accelerated by one machine at a time. Soul Surges also skip locked blocks. */
public final class SoulAccelerationLocks {
    private record Target(ResourceKey<Level> dimension, BlockPos pos) {
    }

    private static final Map<Target, String> OWNERS = new ConcurrentHashMap<>();

    private SoulAccelerationLocks() {
    }

    public static boolean tryAcquire(Level level, BlockPos pos, String owner) {
        if (!AEConfig.instance().isSoulAccelerationLock()) {
            return true;
        }
        var current = OWNERS.putIfAbsent(new Target(level.dimension(), pos.immutable()), owner);
        return current == null || current.equals(owner);
    }

    public static void release(Level level, BlockPos pos, String owner) {
        OWNERS.remove(new Target(level.dimension(), pos.immutable()), owner);
    }

    public static boolean isLocked(Level level, BlockPos pos) {
        return AEConfig.instance().isSoulAccelerationLock()
                && OWNERS.containsKey(new Target(level.dimension(), pos.immutable()));
    }

    public static void clearChunk(Level level, ChunkPos chunk) {
        OWNERS.keySet().removeIf(
                target -> target.dimension().equals(level.dimension()) && new ChunkPos(target.pos()).equals(chunk));
    }

    public static void clear() {
        OWNERS.clear();
    }
}
