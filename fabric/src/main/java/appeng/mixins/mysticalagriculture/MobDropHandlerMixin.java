package appeng.mixins.mysticalagriculture;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

import appeng.integration.modules.occultism.SoulMobs;

/**
 * FABRIC: Mystical Agriculture drops essence next to the loot of a mob, so what keeps mobs made from a soul from having
 * loot does not stop it. On NeoForge it is one of the drops in LivingDropsEvent.
 */
@Mixin(targets = "com.blakebr0.mysticalagriculture.handler.MobDropHandler", remap = false)
public class MobDropHandlerMixin {
    // The IDE looks for it in the version for NeoForge, which has another method
    @SuppressWarnings({ "MixinAnnotationTarget", "UnresolvedMixinReference" })
    @Inject(method = "onLivingDeath", at = @At("HEAD"), cancellable = true, require = 0)
    private static void ae2$noEssenceFromSouls(LivingEntity mob, DamageSource source, CallbackInfo ci) {
        if (SoulMobs.isFromSoul(mob)) {
            ci.cancel();
        }
    }
}
