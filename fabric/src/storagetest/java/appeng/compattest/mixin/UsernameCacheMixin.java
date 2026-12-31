package appeng.compattest.mixin;

import java.util.UUID;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import mekanism.neoshim.neoforge.common.UsernameCache;

/**
 * Mekanism looks up the name of an owner, and the test server has no cache of player names.
 */
@Mixin(value = UsernameCache.class, remap = false)
public abstract class UsernameCacheMixin {
    @Inject(method = "getLastKnownUsername", at = @At("HEAD"), cancellable = true)
    private static void ae2$testName(UUID id, CallbackInfoReturnable<String> cir) {
        cir.setReturnValue("ae2");
    }
}
