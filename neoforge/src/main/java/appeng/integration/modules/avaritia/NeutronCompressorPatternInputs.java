package appeng.integration.modules.avaritia;

import java.util.ArrayList;
import java.util.List;

import committee.nova.mods.avaritia.api.common.crafting.ICompressorRecipe;

import net.minecraft.world.item.crafting.Recipe;

import appeng.api.stacks.GenericStack;

/**
 * What a processing pattern of a neutron compressor recipe takes: the whole amount of material. Recipe viewers can show
 * a single item and leave the amount to a tooltip. Only loaded when Re:Avaritia is installed.
 */
public final class NeutronCompressorPatternInputs {
    private NeutronCompressorPatternInputs() {
    }

    public static void replace(Recipe<?> recipe, List<List<GenericStack>> inputs) {
        if (!(recipe instanceof ICompressorRecipe compressor)) {
            return;
        }
        var material = new ArrayList<GenericStack>();
        for (var stack : compressor.getInput().getItems()) {
            var generic = GenericStack.fromItemStack(stack);
            if (generic != null) {
                material.add(new GenericStack(generic.what(), compressor.getInputCount()));
            }
        }
        if (!material.isEmpty()) {
            inputs.clear();
            inputs.add(material);
        }
    }
}
