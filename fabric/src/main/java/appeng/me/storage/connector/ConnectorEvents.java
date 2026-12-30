package appeng.me.storage.connector;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;

/**
 * Passes the events of the loader to {@link ConnectorIndex}.
 */
public final class ConnectorEvents {
    private ConnectorEvents() {
    }

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> ConnectorIndex.onServerTickEnd());
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> ConnectorIndex.onServerStopped());
        ServerChunkEvents.CHUNK_LOAD.register((level, chunk) -> ConnectorIndex.onChunkLoad(level, chunk.getPos()));
        ServerWorldEvents.UNLOAD.register((server, level) -> ConnectorIndex.onLevelUnload(level));
    }
}
