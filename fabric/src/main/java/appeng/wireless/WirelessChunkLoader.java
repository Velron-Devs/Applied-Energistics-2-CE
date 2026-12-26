package appeng.wireless;

import java.util.HashSet;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;

import appeng.blockentity.networking.WirelessAccessPointBlockEntity;
import appeng.core.AEConfig;
import appeng.me.InWorldGridNode;
import appeng.server.services.ChunkLoadingService;

/**
 * Keeps the network of a wireless access point with an infinite range or dimensional card loaded.
 * <p>
 * The tickets are saved with the world, so the access point is loaded again after a restart. Every update adds the
 * chunks of all nodes that are part of the grid by then, and the neighbors of nodes at a chunk border, until the whole
 * connected network is loaded or the configured limit is reached.
 */
public final class WirelessChunkLoader {
    public static final int INTERVAL = 20;
    // Updates after loading during which no chunk is released, since the network is still being put together
    private static final int GRACE_UPDATES = 10;

    private record Chunk(ResourceKey<Level> dimension, int x, int z) {
    }

    private final WirelessAccessPointBlockEntity accessPoint;
    private Set<Chunk> loaded = new HashSet<>();
    private int updates;

    public WirelessChunkLoader(WirelessAccessPointBlockEntity accessPoint) {
        this.accessPoint = accessPoint;
    }

    /**
     * FABRIC: Called by {@link ChunkLoadingService} for the chunks that were saved with the world.
     */
    public static boolean restore(ServerLevel level, WirelessAccessPointBlockEntity accessPoint,
            Iterable<Long> chunks) {
        if (!AEConfig.instance().isWirelessChunkLoading() || !accessPoint.hasRangeCard()) {
            return false;
        }
        for (long chunk : chunks) {
            accessPoint.getChunkLoader().loaded.add(
                    new Chunk(level.dimension(), ChunkPos.getX(chunk), ChunkPos.getZ(chunk)));
        }
        return true;
    }

    public void update() {
        if (!(accessPoint.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (!accessPoint.hasRangeCard() || !AEConfig.instance().isWirelessChunkLoading()) {
            release();
            return;
        }

        int limit = AEConfig.instance().getWirelessChunkLoadingLimit();
        var wanted = new HashSet<Chunk>();
        var own = new ChunkPos(accessPoint.getBlockPos());
        wanted.add(new Chunk(level.dimension(), own.x, own.z));

        var grid = accessPoint.getGrid();
        if (grid != null) {
            for (var node : grid.getNodes()) {
                if (wanted.size() >= limit) {
                    break;
                }
                if (node instanceof InWorldGridNode inWorld) {
                    var pos = inWorld.getLocation();
                    var dimension = inWorld.getLevel().dimension();
                    int x = pos.getX() >> 4;
                    int z = pos.getZ() >> 4;
                    addLimited(wanted, new Chunk(dimension, x, z), limit);
                    // The network may continue in the next chunk, which isn't part of the grid until it is loaded
                    int localX = pos.getX() & 15;
                    int localZ = pos.getZ() & 15;
                    if (localX == 0 || localX == 15) {
                        addLimited(wanted, new Chunk(dimension, x + (localX == 0 ? -1 : 1), z), limit);
                    }
                    if (localZ == 0 || localZ == 15) {
                        addLimited(wanted, new Chunk(dimension, x, z + (localZ == 0 ? -1 : 1)), limit);
                    }
                }
            }
        }

        boolean keep = updates++ < GRACE_UPDATES || grid == null || grid.getPathingService().isNetworkBooting();
        for (var chunk : loaded) {
            if (!wanted.contains(chunk)) {
                if (keep) {
                    wanted.add(chunk);
                } else {
                    force(level, chunk, false);
                }
            }
        }
        for (var chunk : wanted) {
            // Forcing an already forced chunk does nothing
            force(level, chunk, true);
        }
        loaded = wanted;
    }

    public void release() {
        if (accessPoint.getLevel() instanceof ServerLevel level) {
            for (var chunk : loaded) {
                force(level, chunk, false);
            }
            loaded.clear();
        }
    }

    private static void addLimited(Set<Chunk> chunks, Chunk chunk, int limit) {
        if (chunks.size() < limit) {
            chunks.add(chunk);
        }
    }

    private void force(ServerLevel level, Chunk chunk, boolean add) {
        var target = level.getServer().getLevel(chunk.dimension());
        if (target != null) {
            BlockPos owner = accessPoint.getBlockPos();
            var position = new ChunkPos(chunk.x(), chunk.z());
            // Neither does anything while the server stops, so the saved chunks are kept
            if (add) {
                ChunkLoadingService.getInstance().forceChunk(target, owner, position);
            } else {
                ChunkLoadingService.getInstance().releaseChunk(target, owner, position);
            }
        }
    }
}
