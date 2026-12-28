package appeng.api.integrations.reavaritia;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;

import appeng.api.stacks.GenericStack;
import committee.nova.mods.avaritia.api.common.crafting.ICompressorRecipe;

/**
 * What a processing pattern of a neutron compressor recipe takes: the whole amount of material. Recipe viewers can show
 * a single item and leave the amount to a tooltip. Only loaded when Re:Avaritia is installed.
 */
public final class NeutronCompressorPatternInputs {
    private NeutronCompressorPatternInputs() {
    }

    /** @return the inputs to encode, or null if this is not a neutron compressor recipe */
    @Nullable
    public static List<List<GenericStack>> of(Object recipe) {
        if (!(recipe instanceof ICompressorRecipe compressor)) {
            return null;
        }
        List<GenericStack> material = new ArrayList<>();
        for (ItemStack stack : compressor.getInput().getItems()) {
            GenericStack generic = GenericStack.fromItemStack(stack);
            if (generic != null) {
                material.add(new GenericStack(generic.what(), compressor.getInputCount()));
            }
        }
        return material.isEmpty() ? null : List.of(material);
    }
}
