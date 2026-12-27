package appeng.recipes.quartzcutting;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class QuartzCuttingRecipe implements CraftingRecipe {

    public static MapCodec<QuartzCuttingRecipe> CODEC;
    public static StreamCodec<RegistryFriendlyByteBuf, QuartzCuttingRecipe> STREAM_CODEC;

    public QuartzCuttingRecipe(ItemStack result, NonNullList<Ingredient> ingredients) {
    }

    public RecipeSerializer<?> getSerializer() {
        throw new AssertionError();
    }

    public CraftingBookCategory category() {
        throw new AssertionError();
    }

    public ItemStack getResultItem(HolderLookup.Provider registries) {
        throw new AssertionError();
    }

    public boolean matches(CraftingInput input, Level level) {
        throw new AssertionError();
    }

    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        throw new AssertionError();
    }

    public boolean canCraftInDimensions(int width, int height) {
        throw new AssertionError();
    }

}
