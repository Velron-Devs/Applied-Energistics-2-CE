/*
 * Adapted from Wireless Terminal Color! by Fooba (LGPL-3.0-only).
 */
package appeng.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.ArmorDyeRecipe;
import net.minecraft.world.item.crafting.CraftingInput;

import appeng.wireless.TerminalColor;

/**
 * Remembers which dyes went into a wireless terminal.
 */
@Mixin(ArmorDyeRecipe.class)
public class ArmorDyeRecipeMixin {
    @Inject(method = "assemble(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/core/HolderLookup$Provider;)Lnet/minecraft/world/item/ItemStack;", at = @At("RETURN"))
    private void ae2$rememberTerminalDyes(CraftingInput input, HolderLookup.Provider registries,
            CallbackInfoReturnable<ItemStack> cir) {
        TerminalColor.rememberDyes(cir.getReturnValue(), input);
    }
}
