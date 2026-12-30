package appeng.mixins.astral;

import java.util.Set;

import com.mojang.datafixers.util.Pair;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

import hellfirepvp.astralsorcery.common.data.sync.server.LightConnectionSyncData;
import hellfirepvp.astralsorcery.common.starlight.transmission.StarlightTransmissionLevelHandler;

import appeng.integration.modules.astralsorcery.starlight.StarlightBeamTracker;

@Mixin(value = StarlightTransmissionLevelHandler.class, remap = false)
public abstract class StarlightBeamSyncMixin implements StarlightBeamTracker.Provider {
    @Unique
    private final StarlightBeamTracker appliedas$beams = new StarlightBeamTracker();

    @Override
    public StarlightBeamTracker appliedas$getBeamTracker() {
        return appliedas$beams;
    }

    // A native crystal and a P2P output can feed the same lens. AS's client stores each edge once.
    @Redirect(method = "createTransmissionChain", at = @At(value = "INVOKE", target = "Lhellfirepvp/astralsorcery/common/data/sync/server/LightConnectionSyncData;addConnections(Lnet/minecraft/resources/ResourceKey;Ljava/util/Set;)V"))
    private void appliedas$retainNativeBeams(LightConnectionSyncData sync, ResourceKey<Level> dimension,
            Set<Pair<BlockPos, BlockPos>> connections) {
        appliedas$beams.retain(connections);
    }

    @Redirect(method = "breakSourceChain", at = @At(value = "INVOKE", target = "Lhellfirepvp/astralsorcery/common/data/sync/server/LightConnectionSyncData;removeConnections(Lnet/minecraft/resources/ResourceKey;Ljava/util/Set;)V"))
    private void appliedas$releaseNativeBeams(LightConnectionSyncData sync, ResourceKey<Level> dimension,
            Set<Pair<BlockPos, BlockPos>> connections) {
        appliedas$beams.release(connections);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void appliedas$syncBeams(ServerLevel level, CallbackInfo ci) {
        appliedas$beams.finishTick(level);
    }
}
