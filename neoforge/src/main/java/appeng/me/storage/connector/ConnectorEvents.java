package appeng.me.storage.connector;

import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * Passes the events of the loader to {@link ConnectorIndex}.
 */
public final class ConnectorEvents {
    private ConnectorEvents() {
    }

    public static void init() {
        var bus = NeoForge.EVENT_BUS;
        bus.addListener((ServerTickEvent.Post event) -> ConnectorIndex.onServerTickEnd());
        bus.addListener((ServerStoppedEvent event) -> ConnectorIndex.onServerStopped());
        bus.addListener((ChunkEvent.Load event) -> {
            if (event.getLevel() instanceof ServerLevel level) {
                ConnectorIndex.onChunkLoad(level, event.getChunk().getPos());
            }
        });
        bus.addListener((LevelEvent.Unload event) -> {
            if (event.getLevel() instanceof ServerLevel level) {
                ConnectorIndex.onLevelUnload(level);
            }
        });
    }
}
