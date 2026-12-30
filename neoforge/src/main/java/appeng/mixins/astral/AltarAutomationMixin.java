package appeng.mixins.astral;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.HolderLookup;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

import hellfirepvp.astralsorcery.common.recipe.altar.ActiveAltarRecipe;
import hellfirepvp.astralsorcery.common.recipe.altar.AltarCraftingInput;
import hellfirepvp.astralsorcery.common.recipe.altar.AltarRecipe;
import hellfirepvp.astralsorcery.common.tile.TileAltar;

import appeng.blockentity.astral.AltarAutomationBlockEntity;

@Mixin(value = TileAltar.class, remap = false)
public abstract class AltarAutomationMixin {
    @Inject(method = "doCraftingCycle", at = @At("HEAD"), cancellable = true)
    private void appliedas$pauseAutomationJob(ServerLevel level, CallbackInfo ci) {
        if (AltarAutomationBlockEntity.shouldPause((TileAltar) (Object) this))
            ci.cancel();
    }

    @WrapOperation(method = "lambda$doCraftingCycle$1", at = @At(value = "INVOKE", target = "Lhellfirepvp/astralsorcery/common/recipe/altar/AltarRecipe;createOutput(Lhellfirepvp/astralsorcery/common/recipe/altar/AltarCraftingInput;Lnet/minecraft/core/HolderLookup$Provider;)V"))
    private void appliedas$returnOutputs(AltarRecipe recipe, AltarCraftingInput input,
            HolderLookup.Provider registries, Operation<Void> original) {
        if (!AltarAutomationBlockEntity.collectCraftedOutput(recipe, input, registries)) {
            original.call(recipe, input, registries);
        }
    }

    // Advance the recipe clock only. AS still validates inputs and commits the result once.
    @WrapOperation(method = "lambda$doCraftingCycle$1", at = @At(value = "INVOKE", target = "Lhellfirepvp/astralsorcery/common/recipe/altar/ActiveAltarRecipe;tick(Lnet/minecraft/world/level/Level;)V"))
    private void appliedas$advanceRecipe(ActiveAltarRecipe active, Level level, Operation<Void> original) {
        var source = AltarAutomationBlockEntity.getResourceSource((TileAltar) (Object) this, active.getPlayerUUID());
        int speed = source == null ? 1 : source.upgrades().speed();
        for (int i = 0; i < speed; i++)
            original.call(active, level);
    }
}
