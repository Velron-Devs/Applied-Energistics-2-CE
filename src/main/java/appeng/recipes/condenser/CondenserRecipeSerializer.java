package appeng.recipes.condenser;

import com.mojang.serialization.MapCodec;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class CondenserRecipeSerializer implements RecipeSerializer<CondenserRecipe> {
    public static final CondenserRecipeSerializer INSTANCE = new CondenserRecipeSerializer();

    private CondenserRecipeSerializer() {
    }

    @Override
    public MapCodec<CondenserRecipe> codec() {
        return CondenserRecipe.CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, CondenserRecipe> streamCodec() {
        return CondenserRecipe.STREAM_CODEC;
    }
}
