package appeng.recipes.game;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraft.world.level.Level;

import appeng.core.definitions.SkyStoneVariants;

/**
 * Converts a block or part item to its sky stone variant using sky stone dust, or back using certus quartz dust. The
 * data of the item (i.e. stored energy) is kept.
 */
public final class SkyStoneConversionRecipe extends CustomRecipe {
    public static final RecipeSerializer<SkyStoneConversionRecipe> SERIALIZER = new SimpleCraftingRecipeSerializer<>(
            SkyStoneConversionRecipe::new);

    private static final TagKey<Item> SKY_STONE_DUST = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("c", "dusts/sky_stone"));
    private static final TagKey<Item> CERTUS_QUARTZ_DUST = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("c", "dusts/certus_quartz"));

    public SkyStoneConversionRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return !getOutput(input).isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        return getOutput(input);
    }

    private static ItemStack getOutput(CraftingInput input) {
        if (input.ingredientCount() != 2) {
            return ItemStack.EMPTY;
        }

        var first = ItemStack.EMPTY;
        var second = ItemStack.EMPTY;
        for (var i = 0; i < input.size(); i++) {
            var stack = input.getItem(i);
            if (!stack.isEmpty()) {
                if (first.isEmpty()) {
                    first = stack;
                } else {
                    second = stack;
                }
            }
        }

        var result = convert(first, second);
        return result.isEmpty() ? convert(second, first) : result;
    }

    private static ItemStack convert(ItemStack stack, ItemStack dust) {
        Item target = null;
        if (dust.is(SKY_STONE_DUST)) {
            target = SkyStoneVariants.getSkyStoneVariant(stack.getItem());
        } else if (dust.is(CERTUS_QUARTZ_DUST)) {
            target = SkyStoneVariants.getBaseVariant(stack.getItem());
        }
        if (target == null) {
            return ItemStack.EMPTY;
        }
        return new ItemStack(target.builtInRegistryHolder(), 1, stack.getComponentsPatch());
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<SkyStoneConversionRecipe> getSerializer() {
        return SERIALIZER;
    }
}
