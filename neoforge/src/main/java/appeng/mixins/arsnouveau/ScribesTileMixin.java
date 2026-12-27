package appeng.mixins.arsnouveau;

import com.hollingsworth.arsnouveau.common.block.tile.ScribesTile;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import appeng.resourcecells.compat.ArsNouveauNetworkAccess;

/**
 * Lets a scribe's table take items from a network. The end is only reached if no other inventory had one.
 */
@Pseudo
@Mixin(value = ScribesTile.class, remap = false)
public abstract class ScribesTileMixin {
    @Inject(method = "takeNearby", at = @At("TAIL"))
    private void takeFromNetwork(CallbackInfo ci) {
        ArsNouveauNetworkAccess.supplyScribesTable((ScribesTile) (Object) this);
    }
}
