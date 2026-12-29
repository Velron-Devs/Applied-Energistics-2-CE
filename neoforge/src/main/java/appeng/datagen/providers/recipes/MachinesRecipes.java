package appeng.datagen.providers.recipes;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.ItemExistsCondition;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.machines.MachinesModule;

/** The recipes only load while the machines are registered. */
public class MachinesRecipes extends AE2RecipeProvider {
    public MachinesRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void buildRecipes(RecipeOutput output) {
        var table = MachinesModule.ENCHANTING_TABLE;
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, table)
                .pattern("ECE")
                .pattern("ATA")
                .pattern("FCF")
                .define('E', Items.ECHO_SHARD)
                .define('C', AEBlocks.CRAFTING_UNIT)
                .define('A', Items.AMETHYST_SHARD)
                .define('T', Items.ENCHANTING_TABLE)
                .define('F', AEItems.FLUIX_CRYSTAL)
                .unlockedBy("has_crafting_unit", has(AEBlocks.CRAFTING_UNIT))
                .save(enabled(output, table), recipeId(table));

        var fish = MachinesModule.FISHING_MACHINE;
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, fish)
                .pattern("WAW")
                .pattern("FRF")
                .pattern("CEC")
                .define('W', Items.WATER_BUCKET)
                .define('A', AEParts.ANNIHILATION_PLANE)
                .define('F', AEItems.FLUIX_CRYSTAL)
                .define('R', Items.FISHING_ROD)
                .define('C', AEBlocks.CRAFTING_STORAGE_4K)
                .define('E', AEBlocks.ENERGY_CELL)
                .unlockedBy("has_annihilation_plane", has(AEParts.ANNIHILATION_PLANE))
                .save(enabled(output, fish), recipeId(fish));

        var brewing = MachinesModule.BREWING_MACHINE;
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, brewing)
                .pattern("WDW")
                .pattern("ABA")
                .pattern("PCP")
                .define('W', Items.WATER_BUCKET)
                .define('D', Items.DISPENSER)
                .define('A', AEBlocks.MOLECULAR_ASSEMBLER)
                .define('B', Items.BREWING_STAND)
                .define('P', AEBlocks.CRAFTING_ACCELERATOR)
                .define('C', AEBlocks.CONTROLLER)
                .unlockedBy("has_assembler", has(AEBlocks.MOLECULAR_ASSEMBLER))
                .save(enabled(output, brewing), recipeId(brewing));

        var protection = MachinesModule.CONTAINER_PROTECTION;
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, protection)
                .pattern("SES")
                .pattern("TCT")
                .pattern("SMS")
                .define('S', AEParts.STORAGE_BUS)
                .define('E', AEParts.LEVEL_EMITTER)
                .define('T', AEItems.FLUIX_UPGRADE_SMITHING_TEMPLATE)
                .define('C', Items.CHEST)
                .define('M', AEBlocks.CONTROLLER)
                .unlockedBy("has_storage_bus", has(AEParts.STORAGE_BUS))
                .save(enabled(output, protection), recipeId(protection));
    }

    private static RecipeOutput enabled(RecipeOutput output, BlockDefinition<?> block) {
        return output.withConditions(new ItemExistsCondition(block.id()));
    }

    private static ResourceLocation recipeId(BlockDefinition<?> block) {
        return AppEng.makeId("machines/" + block.id().getPath());
    }

    @Override
    public String getName() {
        return "AE2 Extra Machine Recipes";
    }
}
