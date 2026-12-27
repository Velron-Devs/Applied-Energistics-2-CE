package appeng.server.services;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;

public class ChunkLoadingService {
    public static ChunkLoadingService getInstance() {
        throw new AssertionError();
    }

    public boolean forceChunk(ServerLevel level, BlockPos owner, ChunkPos position) {
        throw new AssertionError();
    }

    public boolean releaseChunk(ServerLevel level, BlockPos owner, ChunkPos position) {
        throw new AssertionError();
    }

    public boolean isChunkForced(ServerLevel level, int chunkX, int chunkZ) {
        throw new AssertionError();
    }
}
