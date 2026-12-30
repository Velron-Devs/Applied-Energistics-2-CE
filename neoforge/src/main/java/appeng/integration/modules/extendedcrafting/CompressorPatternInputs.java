package appeng.integration.modules.extendedcrafting;

import java.util.ArrayList;
import java.util.List;

import com.blakebr0.extendedcrafting.api.crafting.ICompressorRecipe;

import net.minecraft.world.item.crafting.Recipe;

import appeng.api.stacks.GenericStack;

/**
 * What a processing pattern of a compressor recipe takes: the whole amount of material and not the catalyst, which
 * stays in the machine. Recipe viewers show one item of material and the catalyst as a second input. Only loaded when
 * Extended Crafting is installed.
 */
public final class CompressorPatternInputs {
    private CompressorPatternInputs() {
    }

    public static void replace(Recipe<?> recipe, List<List<GenericStack>> inputs) {
        if (!(recipe instanceof ICompressorRecipe compressor) || compressor.getIngredients().isEmpty()) {
            return;
        }
        var material = new ArrayList<GenericStack>();
        for (var stack : compressor.getIngredients().get(0).getItems()) {
            var generic = GenericStack.fromItemStack(stack);
            if (generic != null) {
                material.add(new GenericStack(generic.what(), compressor.getCount(0)));
            }
        }
        if (!material.isEmpty()) {
            inputs.clear();
            inputs.add(material);
        }
    }
}
