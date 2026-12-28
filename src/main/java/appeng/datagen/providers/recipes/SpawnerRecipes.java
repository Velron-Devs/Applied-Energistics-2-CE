package appeng.datagen.providers.recipes;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.recipes.spawner.DiskEggRecipe;

public class SpawnerRecipes extends AE2RecipeProvider {
    public SpawnerRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void buildRecipes(RecipeOutput output) {
        var crystal = SpawnerModule.EXPERIENCE_CRYSTAL;
        var crystalBlock = SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK;

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, SpawnerModule.ME_SPAWNER)
                .pattern("SFS")
                .pattern("CMC")
                .pattern("SFS")
                .define('S', AEBlocks.SMOOTH_SKY_STONE_BLOCK)
                .define('F', AEBlocks.FLUIX_BLOCK)
                .define('C', AEItems.CALCULATION_PROCESSOR)
                .define('M', Items.SPAWNER)
                .unlockedBy("has_spawner", has(Items.SPAWNER))
                .save(output, id("me_spawner"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, SpawnerModule.SPAWNER_CONTROLLER)
                .pattern("CSC")
                .pattern("SMS")
                .pattern("CSC")
                .define('C', AEBlocks.FLUIX_BLOCK)
                .define('S', SpawnerModule.ME_SPAWNER)
                .define('M', AEBlocks.CONTROLLER)
                .unlockedBy("has_spawner", has(SpawnerModule.ME_SPAWNER))
                .save(output, id("spawner_controller"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, SpawnerModule.EXPERIENCE_LIQUEFIER)
                .pattern("PTP")
                .pattern("PBP")
                .pattern("PDP")
                .define('P', AEBlocks.SPATIAL_PYLON)
                .define('T', AEBlocks.SKY_STONE_TANK)
                .define('B', crystalBlock)
                .define('D', AEBlocks.DENSE_ENERGY_CELL)
                .unlockedBy("has_crystal", has(crystal))
                .save(output, id("experience_liquefier"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, crystalBlock)
                .pattern("CCC")
                .pattern("CCC")
                .pattern("CCC")
                .define('C', crystal)
                .unlockedBy("has_crystal", has(crystal))
                .save(output, id("experience_crystal_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.EXPERIENCE_BOTTLE)
                .requires(crystal)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_crystal", has(crystal))
                .save(output, id("experience_bottle"));

        ring(output, "experience_conversion_card", SpawnerModule.EXPERIENCE_CONVERSION_CARD, AEItems.ADVANCED_CARD,
                Items.NETHER_STAR);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, SpawnerModule.EXPERIENCE_DIFFERENTIATION_CARD)
                .pattern("BBB")
                .pattern("FAF")
                .pattern("CCC")
                .define('B', crystalBlock)
                .define('F', AEBlocks.QUARTZ_FIXTURE)
                .define('A', AEItems.ADVANCED_CARD)
                .define('C', crystal)
                .unlockedBy("has_crystal", has(crystal))
                .save(output, id("experience_differentiation_card"));
        cross(output, "probability_card", SpawnerModule.PROBABILITY_CARD, AEItems.FLUIX_PEARL, AEItems.SINGULARITY);
        cross(output, "looting_card", SpawnerModule.LOOTING_CARD, Items.EMERALD_BLOCK, AEBlocks.SKY_STONE_BLOCK);
        compress(output, "compressed_looting_card", SpawnerModule.COMPRESSED_LOOTING_CARD,
                SpawnerModule.LOOTING_CARD);
        compress(output, "ultimate_looting_card", SpawnerModule.ULTIMATE_LOOTING_CARD,
                SpawnerModule.COMPRESSED_LOOTING_CARD);

        var cells = SpawnerModule.SPAWNER_CELLS;
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, cells.get(0))
                .pattern("ABA")
                .pattern("B B")
                .pattern("CCC")
                .define('A', AEItems.ENDER_DUST)
                .define('B', Items.EGG)
                .define('C', AEItems.SINGULARITY)
                .unlockedBy("has_singularity", has(AEItems.SINGULARITY))
                .save(output, id(cells.get(0).id().getPath()));
        var cores = new ItemLike[] { AEItems.FLUIX_PEARL, AEItems.SPATIAL_2_CELL_COMPONENT,
                AEItems.SPATIAL_16_CELL_COMPONENT, AEItems.SPATIAL_128_CELL_COMPONENT };
        for (var i = 1; i < cells.size(); i++) {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, cells.get(i))
                    .pattern("ABA")
                    .pattern("BCB")
                    .pattern("DDD")
                    .define('A', AEItems.ENDER_DUST)
                    .define('B', cells.get(i - 1))
                    .define('C', cores[i - 1])
                    .define('D', AEItems.SINGULARITY)
                    .unlockedBy("has_previous", has(cells.get(i - 1)))
                    .save(output, id(cells.get(i).id().getPath()));
        }

        for (var i = 0; i < cells.size(); i++) {
            var disk = SpawnerModule.MONSTER_DISKS.get(i);
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, disk)
                    .pattern("AB")
                    .pattern("CD")
                    .define('A', AEBlocks.ME_CHEST)
                    .define('B', cells.get(i))
                    .define('C', AEBlocks.ENERGY_CELL)
                    .define('D', AEItems.ITEM_CELL_HOUSING)
                    .unlockedBy("has_cell", has(cells.get(i)))
                    .save(output, id(disk.id().getPath()));
        }

        SpecialRecipeBuilder.special(DiskEggRecipe::new).save(output, id("disk_egg_crafting").toString());
    }

    private static net.minecraft.resources.ResourceLocation id(String name) {
        return AppEng.makeId("spawner/" + name);
    }

    /** Eight of the outer item around the center. */
    private void ring(RecipeOutput output, String name, ItemLike result, ItemLike outer, ItemLike center) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, result)
                .pattern("AAA")
                .pattern("ACA")
                .pattern("AAA")
                .define('A', outer)
                .define('C', center)
                .unlockedBy("has_center", has(center))
                .save(output, id(name));
    }

    /** An advanced card with the two ingredients alternating around it. */
    private void cross(RecipeOutput output, String name, ItemLike result, ItemLike corner, ItemLike edge) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, result)
                .pattern("ABA")
                .pattern("BCB")
                .pattern("ABA")
                .define('A', corner)
                .define('B', edge)
                .define('C', AEItems.ADVANCED_CARD)
                .unlockedBy("has_card", has(AEItems.ADVANCED_CARD))
                .save(output, id(name));
    }

    private void compress(RecipeOutput output, String name, ItemLike result, ItemLike ingredient) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, result)
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ingredient)
                .unlockedBy("has_previous", has(ingredient))
                .save(output, id(name));
    }

    @Override
    public String getName() {
        return "AE2 Spawner Recipes";
    }
}
