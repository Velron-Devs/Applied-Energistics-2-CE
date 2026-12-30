package appeng.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

import appeng.integration.modules.occultism.infusion.RitualInfusions;

/**
 * For the Ethereal Boots and the Soul Aegis.
 */
@Mixin(LivingEntity.class)
public class InfusedArmorMixin {
    @ModifyReturnValue(method = "calculateFallDamage", at = @At("RETURN"))
    private int ae2$ignoreFall(int damage) {
        return damage > 0 && RitualInfusions.ignoresFalls((LivingEntity) (Object) this) ? 0 : damage;
    }

    // After the totem in the hand, if there is one
    @ModifyReturnValue(method = "checkTotemDeathProtection", at = @At("RETURN"))
    private boolean ae2$saveFromDeath(boolean saved, DamageSource source) {
        return saved || RitualInfusions.saveFromDeath((LivingEntity) (Object) this, source);
    }
}
