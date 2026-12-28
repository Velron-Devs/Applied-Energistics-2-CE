/*
 * Ported from AE2 Matter Condenser Recipe, Copyright (c) 2026 FalAut.
 * MIT License, see META-INF/licenses/AE2MatterCondenserRecipe.txt
 */

package appeng.recipes.condenser;

import java.util.List;
import java.util.Optional;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import appeng.api.config.CondenserOutput;
import appeng.core.definitions.AEItems;
import appeng.recipes.AERecipeTypes;

/**
 * An output the matter condenser can be set to.
 *
 * @param result        What is produced, including its count.
 * @param powerOverride Matter needed for one result. Only matter balls and singularities may leave it out, in which case
 *                      the value from the AE2 config is used.
 * @param catalysts     What has to be in the component slot. If empty, any storage component big enough to hold the
 *                      required matter works.
 */
public record CondenserRecipe(ItemStack result, Optional<Integer> powerOverride,
        List<Ingredient> catalysts) implements Recipe<RecipeInput> {

    public static final MapCodec<CondenserRecipe> CODEC = RecordCodecBuilder
            .<CondenserRecipe>mapCodec(builder -> builder.group(
                    ItemStack.STRICT_CODEC.fieldOf("result").forGetter(CondenserRecipe::result),
                    ExtraCodecs.POSITIVE_INT.optionalFieldOf("required_power")
                            .forGetter(CondenserRecipe::powerOverride),
                    Ingredient.CODEC_NONEMPTY.listOf().optionalFieldOf("catalyst", List.of())
                            .forGetter(CondenserRecipe::catalysts))
                    .apply(builder, CondenserRecipe::new))
            .validate(recipe -> recipe.powerOverride.isPresent() || recipe.isMatterBall() || recipe.isSingularity()
                    ? DataResult.success(recipe)
                    : DataResult.error(() -> "required_power is missing"));

    public static final StreamCodec<RegistryFriendlyByteBuf, CondenserRecipe> STREAM_CODEC = StreamCodec.composite(
            ItemStack.STREAM_CODEC,
            CondenserRecipe::result,
            ByteBufCodecs.optional(ByteBufCodecs.VAR_INT),
            CondenserRecipe::powerOverride,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
            CondenserRecipe::catalysts,
            CondenserRecipe::new);

    private boolean isMatterBall() {
        return AEItems.MATTER_BALL.is(result);
    }

    private boolean isSingularity() {
        return AEItems.SINGULARITY.is(result);
    }

    public int requiredPower() {
        return powerOverride.orElseGet(() -> isSingularity() ? CondenserOutput.SINGULARITY.requiredPower
                : CondenserOutput.MATTER_BALLS.requiredPower);
    }

    /**
     * @return True if the recipe names catalysts and the given stack is one of them.
     */
    public boolean isCatalyst(ItemStack stack) {
        return !stack.isEmpty() && catalysts.stream().anyMatch(catalyst -> catalyst.test(stack));
    }

    @Override
    public boolean matches(RecipeInput input, Level level) {
        return false;
    }

    @Override
    public ItemStack assemble(RecipeInput input, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return false;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return result;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return CondenserRecipeSerializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return AERecipeTypes.CONDENSER;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}
