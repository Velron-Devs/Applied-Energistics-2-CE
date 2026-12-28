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
 * The seed only has to be present, it is never consumed.
 *
 * @param energy          FE per tick and lane
 * @param crystalsPerLane seeds that make one parallel lane
 */
public record MultiplicationRecipe(Ingredient seed, ItemStack result, int energy, int ticks,
        int crystalsPerLane) implements Recipe<SingleRecipeInput> {

    public static final int DEFAULT_CRYSTALS_PER_LANE = 16;

    public static final MapCodec<MultiplicationRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Ingredient.CODEC_NONEMPTY.fieldOf("seed").forGetter(MultiplicationRecipe::seed),
            ItemStack.CODEC.fieldOf("result").forGetter(MultiplicationRecipe::result),
            Codec.intRange(1, 1_000_000).optionalFieldOf("energy_per_tick", 320)
                    .forGetter(MultiplicationRecipe::energy),
            Codec.intRange(1, 1_000_000).optionalFieldOf("ticks", 280).forGetter(MultiplicationRecipe::ticks),
            Codec.intRange(1, 512).optionalFieldOf("crystals_per_parallel", DEFAULT_CRYSTALS_PER_LANE)
                    .forGetter(MultiplicationRecipe::crystalsPerLane))
            .apply(instance, MultiplicationRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, MultiplicationRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, MultiplicationRecipe::seed,
            ItemStack.STREAM_CODEC, MultiplicationRecipe::result,
            ByteBufCodecs.VAR_INT, MultiplicationRecipe::energy,
            ByteBufCodecs.VAR_INT, MultiplicationRecipe::ticks,
            ByteBufCodecs.VAR_INT, MultiplicationRecipe::crystalsPerLane,
            MultiplicationRecipe::new);

    @Override
    public boolean matches(SingleRecipeInput input, Level level) {
        return seed.test(input.item());
    }

    @Override
    public ItemStack assemble(SingleRecipeInput input, HolderLookup.Provider registries) {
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
        return MultiplierModule.multiplicationSerializer();
    }

    @Override
    public RecipeType<?> getType() {
        return MultiplierModule.multiplicationType();
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}
