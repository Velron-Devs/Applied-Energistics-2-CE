package appeng.mixins.machines;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

import appeng.helpers.machines.ContainerProtection;

/**
 * Lets the AE Container Protection send the contents and drops of a container into the network.
 */
@Mixin(ServerLevel.class)
public class CaptureDropsMixin {
    @Inject(method = "addFreshEntity", at = @At("HEAD"), cancellable = true)
    private void ae2$captureDrops(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (ContainerProtection.capture((ServerLevel) (Object) this, entity)) {
            cir.setReturnValue(true);
        }
    }
}
