/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.recipes.multiplier;

import appeng.core.definitions.multiplier.MultiplierModule;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

/**
 * One input item becomes the result. Data packs can add their own.
 *
 * @param energy FE per tick
 */
public record ProcessingRecipe(Ingredient input, ItemStack result, int energy,
        int ticks) implements Recipe<SingleRecipeInput> {

    public static final MapCodec<ProcessingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Ingredient.CODEC_NONEMPTY.fieldOf("input").forGetter(ProcessingRecipe::input),
            ItemStack.CODEC.fieldOf("result").forGetter(ProcessingRecipe::result),
            Codec.intRange(1, 1_000_000).optionalFieldOf("energy_per_tick", 40).forGetter(ProcessingRecipe::energy),
            Codec.intRange(1, 1_000_000).optionalFieldOf("ticks", 100).forGetter(ProcessingRecipe::ticks))
            .apply(instance, ProcessingRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, ProcessingRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, ProcessingRecipe::input,
            ItemStack.STREAM_CODEC, ProcessingRecipe::result,
            ByteBufCodecs.VAR_INT, ProcessingRecipe::energy,
            ByteBufCodecs.VAR_INT, ProcessingRecipe::ticks,
            ProcessingRecipe::new);

    @Override
    public boolean matches(SingleRecipeInput in, Level level) {
        return input.test(in.item());
    }

    @Override
    public ItemStack assemble(SingleRecipeInput in, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return result;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MultiplierModule.processingSerializer();
    }

    @Override
    public RecipeType<?> getType() {
        return MultiplierModule.processingType();
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}
