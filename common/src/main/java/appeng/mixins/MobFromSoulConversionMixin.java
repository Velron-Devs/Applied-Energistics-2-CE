package appeng.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.entity.Mob;

import appeng.integration.modules.occultism.SoulMobs;

/**
 * A mob made from a soul is still one after it becomes another, such as a zombie that drowns.
 */
@Mixin(Mob.class)
public class MobFromSoulConversionMixin {
    @Inject(method = "convertTo", at = @At("RETURN"))
    private void ae2$keepSoul(CallbackInfoReturnable<Mob> cir) {
        SoulMobs.copyTo((Mob) (Object) this, cir.getReturnValue());
    }
}
