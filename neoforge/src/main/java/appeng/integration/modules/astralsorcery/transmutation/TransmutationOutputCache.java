package appeng.integration.modules.astralsorcery.transmutation;

import java.util.Arrays;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

import hellfirepvp.astralsorcery.common.recipe.focal.drop.FocalCombineRecipe;

import appeng.blockentity.astral.StarlightTransmutationBlockEntity;

/** Reuses both successful and blocked plans while every output slot is unchanged. */
public final class TransmutationOutputCache {
    private FocalCombineRecipe recipe;
    private final ItemStack[] snapshot = new ItemStack[StarlightTransmutationBlockEntity.OUTPUT_SLOTS];
    private ItemStack[] output;

    public TransmutationOutputCache() {
        Arrays.fill(snapshot, ItemStack.EMPTY);
    }

    public void invalidate() {
        recipe = null;
    }

    public ItemStack[] plan(FocalCombineRecipe selected, ItemStackHandler inventory) {
        boolean changed = recipe != selected;
        for (int slot = 0; !changed && slot < snapshot.length; slot++) {
            changed = !ItemStack.matches(snapshot[slot],
                    inventory.getStackInSlot(StarlightTransmutationBlockEntity.INPUT_SLOTS + slot));
        }
        if (changed) {
            recipe = selected;
            output = TransmutationPlan.output(selected.getOutputs(), inventory);
            for (int slot = 0; slot < snapshot.length; slot++) {
                snapshot[slot] = inventory.getStackInSlot(StarlightTransmutationBlockEntity.INPUT_SLOTS + slot).copy();
            }
        }
        return output;
    }
}
