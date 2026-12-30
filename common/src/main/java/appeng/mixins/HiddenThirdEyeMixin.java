package appeng.mixins;

import java.util.Collection;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.world.effect.MobEffectInstance;

import appeng.integration.modules.occultism.infusion.RitualInfusions;

/**
 * Does not list the effect of the Third Eye Helm in the inventory.
 */
@Mixin(EffectRenderingInventoryScreen.class)
public class HiddenThirdEyeMixin {
    @ModifyExpressionValue(method = "renderEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getActiveEffects()Ljava/util/Collection;"))
    private Collection<MobEffectInstance> ae2$hideThirdEye(Collection<MobEffectInstance> effects) {
        return effects.stream().anyMatch(RitualInfusions::isFromHelm)
                ? effects.stream().filter(effect -> !RitualInfusions.isFromHelm(effect)).toList()
                : effects;
    }
}
