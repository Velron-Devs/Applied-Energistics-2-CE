package appeng.wireless;

import java.util.HashSet;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.world.chunk.RegisterTicketControllersEvent;
import net.neoforged.neoforge.common.world.chunk.TicketController;
import net.neoforged.neoforge.common.world.chunk.TicketHelper;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

import appeng.blockentity.networking.WirelessAccessPointBlockEntity;
import appeng.core.AEConfig;
import appeng.core.AppEng;
import appeng.me.InWorldGridNode;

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

    private static final TicketController CONTROLLER = new TicketController(AppEng.makeId("wireless_access_point"),
            WirelessChunkLoader::validateTickets);

    // Removing block entities while the server stops must not release the saved tickets
    private static boolean running = true;

    private record Chunk(ResourceKey<Level> dimension, int x, int z) {
    }

    private final WirelessAccessPointBlockEntity accessPoint;
    private Set<Chunk> loaded = new HashSet<>();
    private int updates;

    public WirelessChunkLoader(WirelessAccessPointBlockEntity accessPoint) {
        this.accessPoint = accessPoint;
    }

    public static void register(RegisterTicketControllersEvent event) {
        event.register(CONTROLLER);
    }

    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        running = true;
    }

    public static void onServerStopping(ServerStoppingEvent event) {
        running = false;
    }

    private static void validateTickets(ServerLevel level, TicketHelper tickets) {
        tickets.getBlockTickets().forEach((pos, chunks) -> {
            if (AEConfig.instance().isWirelessChunkLoading()
                    && level.getBlockEntity(pos) instanceof WirelessAccessPointBlockEntity accessPoint
                    && accessPoint.hasRangeCard()) {
                for (long chunk : chunks.ticking()) {
                    accessPoint.getChunkLoader().loaded.add(
                            new Chunk(level.dimension(), ChunkPos.getX(chunk), ChunkPos.getZ(chunk)));
                }
            } else {
                tickets.removeAllTickets(pos);
            }
        });
    }

    public void update() {
        if (!running || !(accessPoint.getLevel() instanceof ServerLevel level)) {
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
        if (running && accessPoint.getLevel() instanceof ServerLevel level) {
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
            CONTROLLER.forceChunk(target, owner, chunk.x(), chunk.z(), add, true);
        }
    }
}
