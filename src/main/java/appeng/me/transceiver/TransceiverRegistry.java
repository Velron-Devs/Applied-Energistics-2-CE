package appeng.me.transceiver;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;

import appeng.blockentity.networking.WirelessTransceiverBlockEntity;

/**
 * Server-side index of the loaded wireless transceivers, grouped by owner. Only used on the server thread.
 */
public final class TransceiverRegistry {

    private static final Map<UUID, Set<WirelessTransceiverBlockEntity>> BY_OWNER = new HashMap<>();

    static {
        NeoForge.EVENT_BUS.addListener((ServerStoppedEvent event) -> BY_OWNER.clear());
        NeoForge.EVENT_BUS.addListener((LevelEvent.Unload event) -> {
            if (!event.getLevel().isClientSide()) {
                for (var owned : new ArrayList<>(BY_OWNER.values())) {
                    for (var transceiver : new ArrayList<>(owned)) {
                        if (transceiver.getLevel() == event.getLevel()) {
                            transceiver.shutdownLinks();
                        }
                    }
                }
            }
        });
    }

    private TransceiverRegistry() {
    }

    public static void add(WirelessTransceiverBlockEntity transceiver) {
        var owner = transceiver.getOwner();
        if (owner != null) {
            BY_OWNER.computeIfAbsent(owner, $ -> new LinkedHashSet<>()).add(transceiver);
        }
    }

    public static void remove(WirelessTransceiverBlockEntity transceiver) {
        var owner = transceiver.getOwner();
        if (owner == null) {
            return;
        }
        var owned = BY_OWNER.get(owner);
        if (owned != null) {
            owned.remove(transceiver);
            if (owned.isEmpty()) {
                BY_OWNER.remove(owner);
            }
        }
    }

    /**
     * @return The sender in use for a frequency. If there are several, the one loaded first wins.
     */
    @Nullable
    public static WirelessTransceiverBlockEntity findSender(@Nullable UUID owner, String frequency) {
        if (owner == null || frequency.isEmpty()) {
            return null;
        }
        for (var transceiver : BY_OWNER.getOrDefault(owner, Set.of())) {
            if (transceiver.isSender() && frequency.equals(transceiver.getFrequency()) && !transceiver.isRemoved()) {
                return transceiver;
            }
        }
        return null;
    }

    public static List<WirelessTransceiverBlockEntity> getReceivers(@Nullable UUID owner, String frequency) {
        var result = new ArrayList<WirelessTransceiverBlockEntity>();
        for (var transceiver : BY_OWNER.getOrDefault(owner, Set.of())) {
            if (!transceiver.isSender() && Objects.equals(frequency, transceiver.getFrequency())) {
                result.add(transceiver);
            }
        }
        return result;
    }
}
