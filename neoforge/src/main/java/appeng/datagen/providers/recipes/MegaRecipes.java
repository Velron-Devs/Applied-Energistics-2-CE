package appeng.datagen.providers.recipes;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.BlockDefinition;
import appeng.datagen.providers.tags.ConventionTags;
import appeng.recipes.handlers.CrystalGrowthRecipe;
import appeng.recipes.handlers.InscriberProcessType;
import appeng.recipes.handlers.InscriberRecipeBuilder;

/**
 * Recipes of the machines and materials that come from MEGA Cells and AE2 Things.
 */
public class MegaRecipes extends AE2RecipeProvider {
    public MegaRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public String getName() {
        return "Applied Energistics 2 MEGA Recipes";
    }

    @Override
    protected void buildRecipes(RecipeOutput consumer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.MEGA_ENERGY_CELL)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .define('a', ConventionTags.DENSE_ENERGY_CELL)
                .define('b', AEItems.MILLION_PROCESSOR)
                .unlockedBy("has_million_processor", has(AEItems.MILLION_PROCESSOR))
                .save(consumer, AppEng.makeId("network/blocks/energy_mega_energy_cell"));

        combine(consumer, "network/crafting/cpu_mega_crafting_accelerator", AEBlocks.MEGA_CRAFTING_ACCELERATOR,
                AEBlocks.CRAFTING_UNIT, AEItems.MILLION_PROCESSOR);
        combine(consumer, "materials/greater_energy_card", AEItems.GREATER_ENERGY_CARD,
                AEItems.ADVANCED_CARD, AEBlocks.MEGA_ENERGY_CELL);
        combine(consumer, "materials/greater_energy_card_upgrade", AEItems.GREATER_ENERGY_CARD,
                AEItems.ENERGY_CARD, AEBlocks.MEGA_ENERGY_CELL);

        combine(consumer, "network/blocks/mega_interface", AEBlocks.MEGA_INTERFACE,
                AEBlocks.INTERFACE, AEItems.MILLION_PROCESSOR);
        convert(consumer, "network/blocks/mega_interface", AEBlocks.MEGA_INTERFACE, AEParts.MEGA_INTERFACE);
        combine(consumer, "network/blocks/mega_pattern_provider", AEBlocks.MEGA_PATTERN_PROVIDER,
                AEBlocks.PATTERN_PROVIDER, AEItems.MILLION_PROCESSOR);
        convert(consumer, "network/blocks/mega_pattern_provider", AEBlocks.MEGA_PATTERN_PROVIDER,
                AEParts.MEGA_PATTERN_PROVIDER);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.ADVANCED_INSCRIBER)
                .pattern("aha")
                .pattern("eie")
                .pattern("aha")
                .define('a', ConventionTags.IRON_INGOT)
                .define('e', AEItems.ENGINEERING_PROCESSOR)
                .define('h', Items.HOPPER)
                .define('i', AEBlocks.INSCRIBER)
                .unlockedBy("has_inscriber", has(AEBlocks.INSCRIBER))
                .save(consumer, AppEng.makeId("network/blocks/advanced_inscriber"));
        parallelInscriber(consumer, AEBlocks.INSCRIBER, AEBlocks.INSCRIBER_X8, AEBlocks.INSCRIBER_X16);
        parallelInscriber(consumer, AEBlocks.ADVANCED_INSCRIBER, AEBlocks.ADVANCED_INSCRIBER_X8,
                AEBlocks.ADVANCED_INSCRIBER_X16);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.CRYSTAL_GROWTH_CHAMBER)
                .pattern("aha")
                .pattern("aca")
                .pattern("aga")
                .define('a', AEBlocks.GROWTH_ACCELERATOR)
                .define('c', ConventionTags.CHEST)
                .define('g', ConventionTags.GLASS_CABLE)
                .define('h', Items.HOPPER)
                .unlockedBy("has_growth_accelerator", has(AEBlocks.GROWTH_ACCELERATOR))
                .save(consumer, AppEng.makeId("network/blocks/crystal_growth_chamber"));
        combine(consumer, "network/blocks/mega_crystal_growth_chamber", AEBlocks.MEGA_CRYSTAL_GROWTH_CHAMBER,
                AEBlocks.CRYSTAL_GROWTH_CHAMBER, AEItems.MILLION_PROCESSOR);
        consumer.accept(AppEng.makeId("crystal_growth/certus_quartz_crystal"), new CrystalGrowthRecipe(
                Optional.of(AEBlocks.FLAWLESS_BUDDING_QUARTZ.asItem()),
                Optional.of(AEBlocks.FLAWED_BUDDING_QUARTZ.asItem()),
                Optional.of(AEBlocks.CHIPPED_BUDDING_QUARTZ.asItem()),
                Optional.of(AEBlocks.DAMAGED_BUDDING_QUARTZ.asItem()),
                Optional.of(AEBlocks.QUARTZ_BLOCK.asItem()),
                Optional.of(AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED.asItem()),
                AEItems.CERTUS_QUARTZ_CRYSTAL.stack()), null);

        combine(consumer, "network/crafting/mega_molecular_assembler", AEBlocks.MEGA_MOLECULAR_ASSEMBLER,
                AEBlocks.MOLECULAR_ASSEMBLER, AEItems.MILLION_PROCESSOR);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.BULK_CELL_COMPONENT)
                .pattern("aba")
                .pattern("cdc")
                .pattern("aea")
                .define('a', AEItems.SKY_DUST)
                .define('b', AEItems.SPATIAL_2_CELL_COMPONENT)
                .define('c', AEItems.MILLION_PROCESSOR)
                .define('d', AEBlocks.QUARTZ_VIBRANT_GLASS)
                .define('e', AEItems.HIGH_TIERS.getFirst().component())
                .unlockedBy("has_million_processor", has(AEItems.MILLION_PROCESSOR))
                .save(consumer, AppEng.makeId("materials/bulk_cell_component"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.BULK_ITEM_CELL)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_VIBRANT_GLASS)
                .define('b', AEItems.SKY_DUST)
                .define('c', AEItems.BULK_CELL_COMPONENT)
                .define('d', Tags.Items.INGOTS_NETHERITE)
                .unlockedBy("has_bulk_cell_component", has(AEItems.BULK_CELL_COMPONENT))
                .save(consumer, AppEng.makeId("network/cells/bulk_item_cell"));
        combine(consumer, "materials/compression_card", AEItems.COMPRESSION_CARD,
                AEItems.ADVANCED_CARD, AEItems.MATTER_BALL);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.DECOMPRESSION_MODULE)
                .pattern("iai")
                .pattern("cme")
                .pattern("ili")
                .define('i', ConventionTags.IRON_INGOT)
                .define('a', AEItems.MILLION_PROCESSOR)
                .define('c', AEItems.CALCULATION_PROCESSOR)
                .define('e', AEItems.ENGINEERING_PROCESSOR)
                .define('l', AEItems.LOGIC_PROCESSOR)
                .define('m', AEItems.COMPRESSION_CARD)
                .unlockedBy("has_compression_card", has(AEItems.COMPRESSION_CARD))
                .save(consumer, AppEng.makeId("network/parts/decompression_module"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.CELL_DOCK)
                .pattern("ici")
                .pattern(" g ")
                .define('i', ConventionTags.IRON_INGOT)
                .define('c', ConventionTags.COPPER_INGOT)
                .define('g', ConventionTags.GLASS_CABLE)
                .unlockedBy("has_glass_cable", has(ConventionTags.GLASS_CABLE))
                .save(consumer, AppEng.makeId("network/parts/cell_dock"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.PORTABLE_CELL_WORKBENCH)
                .pattern("w")
                .pattern("s")
                .pattern("h")
                .define('w', AEBlocks.CELL_WORKBENCH)
                .define('s', AEItems.SINGULARITY)
                .define('h', AEItems.ITEM_CELL_HOUSING)
                .unlockedBy("has_cell_workbench", has(AEBlocks.CELL_WORKBENCH))
                .save(consumer, AppEng.makeId("tools/portable_cell_workbench"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.MEGA_UPGRADE)
                .requires(AEItems.MILLION_PROCESSOR)
                .requires(Tags.Items.INGOTS)
                .unlockedBy("has_million_processor", has(AEItems.MILLION_PROCESSOR))
                .save(consumer, AppEng.makeId("materials/mega_upgrade"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.UNIVERSAL_PRESS)
                .pattern("fcf")
                .pattern("ebl")
                .pattern("fsf")
                .define('f', AEItems.FLUIX_CRYSTAL)
                .define('b', Tags.Items.SLIME_BALLS)
                .define('c', AEItems.CALCULATION_PROCESSOR_PRESS)
                .define('e', AEItems.ENGINEERING_PROCESSOR_PRESS)
                .define('l', AEItems.LOGIC_PROCESSOR_PRESS)
                .define('s', AEItems.SILICON_PRESS)
                .unlockedBy("has_silicon_press", has(AEItems.SILICON_PRESS))
                .save(consumer, AppEng.makeId("materials/universal_press"));
        InscriberRecipeBuilder.inscribe(Blocks.IRON_BLOCK, AEItems.UNIVERSAL_PRESS, 1)
                .setTop(Ingredient.of(AEItems.UNIVERSAL_PRESS))
                .setMode(InscriberProcessType.INSCRIBE)
                .save(consumer, AppEng.makeId("inscriber/universal_press"));
    }

    private static void combine(RecipeOutput consumer, String id, ItemLike result, ItemLike base, ItemLike addition) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, result)
                .requires(base)
                .requires(addition)
                .unlockedBy("has_addition", has(addition))
                .save(consumer, AppEng.makeId(id));
    }

    private static void parallelInscriber(RecipeOutput consumer, BlockDefinition<?> base, BlockDefinition<?> x8,
            BlockDefinition<?> x16) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, x8)
                .pattern("iii")
                .pattern("ici")
                .pattern("iii")
                .define('i', base)
                .define('c', AEItems.CERTUS_QUARTZ_CRYSTAL)
                .unlockedBy("has_inscriber", has(base))
                .save(consumer, AppEng.makeId("network/blocks/" + x8.id().getPath()));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, x16)
                .requires(x8, 2)
                .requires(AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED)
                .unlockedBy("has_inscriber", has(x8))
                .save(consumer, AppEng.makeId("network/blocks/" + x16.id().getPath()));
    }

    /**
     * Turns a block into its cable part and back.
     */
    private static void convert(RecipeOutput consumer, String id, ItemLike block, ItemLike part) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, block)
                .requires(part)
                .unlockedBy("has_part", has(part))
                .save(consumer, AppEng.makeId(id + "_alt"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, part)
                .requires(block)
                .unlockedBy("has_block", has(block))
                .save(consumer, AppEng.makeId(id + "_part"));
    }
}
