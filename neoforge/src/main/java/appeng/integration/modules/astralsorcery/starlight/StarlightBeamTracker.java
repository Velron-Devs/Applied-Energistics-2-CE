package appeng.integration.modules.astralsorcery.starlight;

import java.util.HashSet;
import java.util.Set;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import com.mojang.datafixers.util.Pair;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

import hellfirepvp.astralsorcery.common.data.sync.SyncDataManager;
import hellfirepvp.astralsorcery.common.lib.types.SyncDataTypesAS;
import hellfirepvp.astralsorcery.common.starlight.transmission.StarlightTransmissionChain;
import hellfirepvp.astralsorcery.common.starlight.transmission.StarlightTransmissionLevelHelper;

/** Tracks the owners of each visible AS beam in one dimension. */
public final class StarlightBeamTracker {
    public interface Provider {
        StarlightBeamTracker appliedas$getBeamTracker();
    }

    private final Multiset<Pair<BlockPos, BlockPos>> owners = HashMultiset.create();
    private final Set<Pair<BlockPos, BlockPos>> added = new HashSet<>();
    private final Set<Pair<BlockPos, BlockPos>> removed = new HashSet<>();
    private Set<StarlightTransmissionChain> previousOutputs = new HashSet<>();
    private Set<StarlightTransmissionChain> currentOutputs = new HashSet<>();

    public static void recordOutput(ServerLevel level, StarlightTransmissionChain chain) {
        StarlightTransmissionLevelHelper.getInstance().getHandler(level)
                .ifPresent(handler -> ((Provider) handler).appliedas$getBeamTracker().currentOutputs.add(chain));
    }

    public void retain(Set<Pair<BlockPos, BlockPos>> connections) {
        for (var edge : connections) {
            if (owners.add(edge, 1) == 0 && !removed.remove(edge))
                added.add(edge);
        }
    }

    public void release(Set<Pair<BlockPos, BlockPos>> connections) {
        for (var edge : connections) {
            if (owners.remove(edge, 1) == 1 && !added.remove(edge))
                removed.add(edge);
        }
    }

    public void finishTick(ServerLevel level) {
        for (var chain : previousOutputs) {
            if (!currentOutputs.contains(chain))
                release(chain.getLightConnections());
        }
        for (var chain : currentOutputs) {
            if (!previousOutputs.contains(chain))
                retain(chain.getLightConnections());
        }
        var reusable = previousOutputs;
        previousOutputs = currentOutputs;
        currentOutputs = reusable;
        currentOutputs.clear();

        if (added.isEmpty() && removed.isEmpty())
            return;
        var sync = SyncDataManager.getInstance().getData(SyncDataTypesAS.LIGHT_CONNECTION);
        if (!removed.isEmpty())
            sync.removeConnections(level.dimension(), removed);
        if (!added.isEmpty())
            sync.addConnections(level.dimension(), added);
        removed.clear();
        added.clear();
    }
}
