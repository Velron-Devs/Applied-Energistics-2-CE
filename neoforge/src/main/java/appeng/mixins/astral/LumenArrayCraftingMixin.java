package appeng.mixins.astral;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.server.level.ServerLevel;

import hellfirepvp.astralsorcery.common.lumen.ILumenHandler;
import hellfirepvp.astralsorcery.common.lumen.LumenStack;
import hellfirepvp.astralsorcery.common.lumen.capability.LumenHandlerView;
import hellfirepvp.astralsorcery.common.tile.TileLumenArray;

import appeng.blockentity.astral.MELumenAlchemyArrayBlockEntity;
import appeng.blockentity.astral.MELumenArrayBlockEntity;

@Mixin(value = TileLumenArray.class, remap = false)
public abstract class LumenArrayCraftingMixin {
    @Shadow
    private int getLumenGenerationAttempts(float multiplier) {
        throw new AssertionError();
    }

    // Only change the production interval. Keep network maintenance and recipe discovery on world time.
    @ModifyConstant(method = "doCraftingCycle", constant = @Constant(longValue = 20L))
    private long appliedas$productionInterval(long interval) {
        return (Object) this instanceof MELumenArrayBlockEntity array ? interval / array.upgrades().speed() : interval;
    }

    @Redirect(method = "doCraftingCycle", at = @At(value = "INVOKE", target = "Lhellfirepvp/astralsorcery/common/lumen/capability/LumenHandlerView;fill(Lhellfirepvp/astralsorcery/common/lumen/LumenStack;Lhellfirepvp/astralsorcery/common/lumen/ILumenHandler$Action;)I"))
    private int appliedas$exportGeneratedOverflow(LumenHandlerView handler, LumenStack stack,
            ILumenHandler.Action action) {
        return (Object) this instanceof MELumenArrayBlockEntity array
                ? array.fillGeneratedLumen(stack, action)
                : handler.fill(stack, action);
    }

    @Inject(method = "doCraftingCycle", at = @At("HEAD"), cancellable = true)
    private void appliedas$meCraftingControl(ServerLevel level, CallbackInfo ci) {
        // Mixin merges this method into TileLumenArray; inspect the target's actual runtime type.
        var tile = (TileLumenArray) (Object) this;
        if (tile instanceof MELumenArrayBlockEntity array && !array.isWorkAllowed()) {
            ci.cancel();
            return;
        }
        if (tile instanceof MELumenAlchemyArrayBlockEntity array) {
            array.craftFromNetwork(level,
                    recipe -> getLumenGenerationAttempts(recipe.getProductionAttemptMultiplier()));
            ci.cancel();
        }
    }
}
