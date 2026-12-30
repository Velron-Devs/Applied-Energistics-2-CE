/*
 * Ported from Schematicannon Processing Pattern (https://github.com/Myitian/SchematicannonProcessingPattern)
 * by Myitian. Licensed under the MIT License, see META-INF/licenses/SchematicannonProcessingPattern.txt.
 */

package appeng.mixins.schematicannon;

import com.simibubi.create.content.schematics.cannon.SchematicannonInventory;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.item.ItemStack;

import appeng.integration.modules.create.SchematicannonPatterns;

/**
 * Lets AE2 patterns into the paper slot of the schematicannon.
 */
@Mixin(value = SchematicannonInventory.class, remap = false)
public abstract class SchematicannonInventoryMixin {
    @Inject(method = "isItemValid", at = @At("HEAD"), cancellable = true)
    private void ae2$allowPatterns(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (slot == 2 && SchematicannonPatterns.isPatternInput(stack)) {
            cir.setReturnValue(true);
        }
    }
}
