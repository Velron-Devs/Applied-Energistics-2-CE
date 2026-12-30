package appeng.mixins.occultism;

import com.klikli_dev.occultism.client.render.ThirdEyeEffectRenderer;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.Minecraft;

import appeng.integration.modules.occultism.infusion.RitualInfusions;

/**
 * The Third Eye Helm shows the Otherworld without the purple filter.
 */
@Mixin(value = ThirdEyeEffectRenderer.class, remap = false)
public class ThirdEyeFilterMixin {
    @Shadow
    public boolean thirdEyeActiveLastTick;
    @Shadow
    public boolean gogglesActiveLastTick;

    @Unique
    private boolean ae2$throughHelm;

    @Inject(method = "onThirdEyeTick", at = @At("HEAD"))
    private void ae2$checkHelm(CallbackInfo ci) {
        var player = Minecraft.getInstance().player;
        var throughHelm = player != null && RitualInfusions.seesThroughHelm(player);
        if (ae2$throughHelm && !throughHelm && player != null && !player.getActiveEffects().isEmpty()) {
            // Now it may be the one of datura, which starts with its filter
            thirdEyeActiveLastTick = false;
        }
        ae2$throughHelm = throughHelm;
    }

    // The first is the one that turns the filter on
    @WrapWithCondition(method = "onThirdEyeTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;tell(Ljava/lang/Runnable;)V", ordinal = 0, remap = true))
    private boolean ae2$showFilter(Minecraft minecraft, Runnable filter) {
        return !ae2$throughHelm;
    }

    @Inject(method = "renderOverlay", at = @At("HEAD"), cancellable = true)
    private void ae2$hideOverlay(CallbackInfo ci) {
        if (ae2$throughHelm && !gogglesActiveLastTick) {
            ci.cancel();
        }
    }
}
