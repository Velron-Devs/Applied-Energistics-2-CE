/*
 * Ported from Schematicannon Processing Pattern (https://github.com/Myitian/SchematicannonProcessingPattern)
 * by Myitian. Licensed under the MIT License, see META-INF/licenses/SchematicannonProcessingPattern.txt.
 */

package appeng.mixins.schematicannon;

import com.simibubi.create.content.schematics.cannon.MaterialChecklist;
import com.simibubi.create.content.schematics.cannon.SchematicannonBlockEntity;
import com.simibubi.create.content.schematics.cannon.SchematicannonInventory;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.integration.modules.create.SchematicannonPatterns;

/**
 * Makes the paper printer of the schematicannon write processing patterns when fed with patterns.
 */
@Mixin(value = SchematicannonBlockEntity.class, remap = false)
public abstract class SchematicannonBlockEntityMixin {
    @Shadow
    public SchematicannonInventory inventory;
    @Shadow
    public MaterialChecklist checklist;
    @Shadow
    public boolean sendUpdate;

    @ModifyVariable(method = "tickPaperPrinter", at = @At(value = "STORE", ordinal = 0), name = "outputFull")
    private boolean ae2$checkPatternOutput(boolean outputFull) {
        return SchematicannonPatterns.isOutputBlocked(inventory.getStackInSlot(2), inventory.getStackInSlot(3),
                outputFull);
    }

    // The second extractItem call consumes the paper, after the checklist has been updated
    @Inject(method = "tickPaperPrinter", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/schematics/cannon/SchematicannonInventory;extractItem(IIZ)Lnet/minecraft/world/item/ItemStack;", ordinal = 1), cancellable = true)
    private void ae2$printPattern(CallbackInfo ci) {
        if (!SchematicannonPatterns.isPatternInput(inventory.getStackInSlot(2))) {
            return;
        }
        ci.cancel();

        var level = ((BlockEntity) (Object) this).getLevel();
        var pattern = SchematicannonPatterns.createPattern(checklist, inventory.getStackInSlot(0),
                level.registryAccess());
        ItemStack output = inventory.getStackInSlot(3);
        // Wait for the output to be emptied instead of overwriting a different pattern
        if (!output.isEmpty() && !ItemStack.isSameItemSameComponents(output, pattern)) {
            return;
        }

        inventory.extractItem(2, 1, false);
        pattern.setCount(output.getCount() + 1);
        inventory.setStackInSlot(3, pattern);
        sendUpdate = true;
    }
}
