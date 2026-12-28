package appeng.api.integrations.extendedcrafting;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import com.blakebr0.extendedcrafting.api.crafting.ICompressorRecipe;

import net.minecraft.world.item.ItemStack;

import appeng.api.stacks.GenericStack;

/**
 * What a processing pattern of a compressor recipe takes: the whole amount of material and not the catalyst, which stays
 * in the machine. Recipe viewers show one item of material and the catalyst as a second input. Only loaded when Extended
 * Crafting is installed.
 */
public final class CompressorPatternInputs {
    private CompressorPatternInputs() {
    }

    /** @return the inputs to encode, or null if this is not a compressor recipe */
    @Nullable
    public static List<List<GenericStack>> of(Object recipe) {
        if (!(recipe instanceof ICompressorRecipe compressor) || compressor.getIngredients().isEmpty()) {
            return null;
        }
        int count = compressor.getCount(0);
        List<GenericStack> material = new ArrayList<>();
        for (ItemStack stack : compressor.getIngredients().get(0).getItems()) {
            GenericStack generic = GenericStack.fromItemStack(stack);
            if (generic != null) {
                material.add(new GenericStack(generic.what(), count));
            }
        }
        return List.of(material);
    }
}
