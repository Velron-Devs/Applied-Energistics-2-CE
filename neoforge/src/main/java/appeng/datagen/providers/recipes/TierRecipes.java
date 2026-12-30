package appeng.datagen.providers.recipes;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.level.ItemLike;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.tiers.CondenserTier;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.core.definitions.tiers.ExtraTiers;

/**
 * Each tier is upgraded from the previous one, using the high tier processors.
 */
public class TierRecipes extends AE2RecipeProvider {
    public TierRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void buildRecipes(RecipeOutput output) {
        ItemLike assembler = AEBlocks.MOLECULAR_ASSEMBLER;
        ItemLike provider = AEBlocks.PATTERN_PROVIDER;
        ItemLike meInterface = AEBlocks.INTERFACE;
        ItemLike accelerator = AEBlocks.CRAFTING_ACCELERATOR;
        ItemLike chamber = AEBlocks.CRYSTAL_GROWTH_CHAMBER;
        for (var tier : CraftingTier.values()) {
            var nextAssembler = ExtraTiers.ASSEMBLERS.get(tier);
            next(output, tier, assembler, nextAssembler);
            assembler = nextAssembler;

            var nextProvider = ExtraTiers.PROVIDERS.get(tier);
            var part = ExtraTiers.PROVIDER_PARTS.get(tier);
            var path = "tiers/" + nextProvider.id().getPath();
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, nextProvider)
                    .requires(provider)
                    .requires(AEBlocks.INTERFACE)
                    .requires(AEItems.FORMATION_CORE)
                    .requires(AEItems.ANNIHILATION_CORE)
                    .requires(tier.processor())
                    .unlockedBy("has_previous", has(provider))
                    .save(output, AppEng.makeId(path));
            convert(output, nextProvider, part);
            provider = nextProvider;

            var nextInterface = ExtraTiers.INTERFACES.get(tier);
            next(output, tier, meInterface, nextInterface);
            convert(output, nextInterface, ExtraTiers.INTERFACE_PARTS.get(tier));
            meInterface = nextInterface;

            var nextAccelerator = AEBlocks.TIERED_CRAFTING_ACCELERATORS.get(tier);
            next(output, tier, accelerator, nextAccelerator);
            accelerator = nextAccelerator;

            var nextChamber = ExtraTiers.GROWTH_CHAMBERS.get(tier);
            next(output, tier, chamber, nextChamber);
            chamber = nextChamber;
        }

        // Two condenser tiers per processor: the first takes two of them, the second one and both cores
        ItemLike condenser = AEBlocks.CONDENSER;
        for (var tier : CondenserTier.values()) {
            var processor = CraftingTier.values()[tier.ordinal() / 2].processor();
            var next = ExtraTiers.CONDENSERS.get(tier);
            var recipe = ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, next)
                    .requires(condenser)
                    .requires(AEItems.MATTER_BALL);
            if (tier.ordinal() % 2 == 0) {
                recipe.requires(processor, 2);
            } else {
                recipe.requires(processor).requires(AEItems.FORMATION_CORE).requires(AEItems.ANNIHILATION_CORE);
            }
            recipe.unlockedBy("has_previous", has(condenser))
                    .save(output, AppEng.makeId("tiers/" + next.id().getPath()));
            condenser = next;
        }
    }

    /**
     * The block of the tier before, both cores and the processor of the tier.
     */
    private static void next(RecipeOutput output, CraftingTier tier, ItemLike previous, BlockDefinition<?> result) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, result)
                .requires(previous)
                .requires(AEItems.FORMATION_CORE)
                .requires(AEItems.ANNIHILATION_CORE)
                .requires(tier.processor())
                .unlockedBy("has_previous", has(previous))
                .save(output, AppEng.makeId("tiers/" + result.id().getPath()));
    }

    /**
     * Turns a block into its cable part and back.
     */
    private static void convert(RecipeOutput output, BlockDefinition<?> block, ItemLike part) {
        var path = "tiers/" + block.id().getPath();
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, part)
                .requires(block)
                .unlockedBy("has_block", has(block))
                .save(output, AppEng.makeId(path + "_to_part"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, block)
                .requires(part)
                .unlockedBy("has_part", has(part))
                .save(output, AppEng.makeId(path + "_from_part"));
    }

    @Override
    public String getName() {
        return "AE2 Tier Recipes";
    }
}
