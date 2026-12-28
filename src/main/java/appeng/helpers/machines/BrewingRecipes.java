package appeng.helpers.machines;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;

/** Uses the same world-owned brewing service as the vanilla brewing stand. */
public final class BrewingRecipes {
    public record Entry(ItemStack input, ItemStack ingredient, ItemStack output, boolean free, double energy) {
    }

    public static boolean bottle(ItemStack stack) {
        return !stack.isEmpty() && (stack.getItem() instanceof PotionItem || stack.is(Items.GLASS_BOTTLE));
    }

    public static boolean accepts(PotionBrewing brewing, int slot, ItemStack stack) {
        if (slot >= 0 && slot < 3) {
            return bottle(stack);
        }
        return slot == 3 && !stack.isEmpty() && !bottle(stack) && brewing.isIngredient(stack);
    }

    public static boolean accepts(Level level, int slot, ItemStack stack) {
        return accepts(level.potionBrewing(), slot, stack);
    }

    public static ItemStack water() {
        return PotionContents.createItemStack(Items.POTION, Potions.WATER);
    }

    public static ItemStack result(PotionBrewing brewing, ItemStack input, ItemStack ingredient) {
        if (!bottle(input) || input.getCount() != 1) {
            return ItemStack.EMPTY;
        }
        if (input.is(Items.GLASS_BOTTLE)) {
            return ingredient.isEmpty() ? water() : ItemStack.EMPTY;
        }
        if (!accepts(brewing, 3, ingredient) || ingredient.getCount() != 1 || !brewing.hasMix(input, ingredient)) {
            return ItemStack.EMPTY;
        }
        ItemStack result = brewing.mix(ingredient.copy(), input.copy());
        // The machine's bottle outputs never silently discard an oversized or custom recipe result.
        return !result.isEmpty() && result.getCount() == 1 && result.has(DataComponents.POTION_CONTENTS)
                ? result.copy()
                : ItemStack.EMPTY;
    }

    public static Entry find(Level level, ItemStack input, ItemStack ingredient) {
        if (!bottle(input) || input.getCount() != 1 || ingredient.getCount() > 1) {
            return null;
        }
        var output = result(level.potionBrewing(), input, ingredient);
        if (output.isEmpty()) {
            return null;
        }
        boolean filling = input.is(Items.GLASS_BOTTLE);
        return new Entry(input, ingredient, output, filling, filling ? 0 : BrewingProcessor.COST);
    }

    private BrewingRecipes() {
    }
}
