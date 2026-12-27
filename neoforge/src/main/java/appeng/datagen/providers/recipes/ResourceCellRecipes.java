package appeng.datagen.providers.recipes;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.ResourceCells;
import appeng.datagen.providers.tags.ConventionTags;
import appeng.recipes.game.StorageCellDisassemblyRecipe;
import appeng.recipes.game.StorageCellUpgradeRecipe;
import appeng.resourcecells.ResourceType;

/**
 * Recipes of the energy, experience, source, mana, blood and soul cells. Added through CraftingRecipes, since only one
 * recipe provider can be registered.
 */
abstract class ResourceCellRecipes extends AE2RecipeProvider {
    private static final TagKey<Item> PLASTIC = ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "plastics"));
    private static final TagKey<Item> PINK_SLIME = ItemTags
            .create(ResourceLocation.fromNamespaceAndPath("c", "ingots/pink_slime"));

    private ResourceCellRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    static void addRecipes(RecipeOutput consumer) {
        for (var resource : ResourceType.values()) {
            var housing = ResourceCells.housing(resource);
            cell(housing, resource, null)
                    .unlockedBy("has_dusts/redstone", has(ConventionTags.REDSTONE))
                    .save(conditional(consumer, resource),
                            AppEng.makeId("network/cells/" + resource.id() + "_cell_housing"));
        }

        for (var entry : ResourceCells.CELLS) {
            var resource = entry.resource();
            var cell = entry.cell();
            var component = entry.tier().componentSupplier().get();
            var housing = ResourceCells.housing(resource);
            var name = resource.id() + "_storage_cell_" + entry.tier().idSuffix();
            var output = conditional(consumer, resource);

            cell(cell, resource, component)
                    .unlockedBy("has_component", has(component))
                    .save(output, AppEng.makeId("network/cells/" + name));

            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, cell)
                    .requires(housing)
                    .requires(component)
                    .unlockedBy("has_component", has(component))
                    .save(output, AppEng.makeId("network/cells/" + name + "_storage"));

            output.accept(AppEng.makeId("upgrade/" + name + "_disassembly"),
                    new StorageCellDisassemblyRecipe(cell.asItem(),
                            List.of(component.getDefaultInstance(), housing.stack())),
                    null);
        }

        for (var portable : ResourceCells.PORTABLES) {
            var resource = portable.resource();
            var cell = portable.cell();
            var component = portable.tier().componentSupplier().get();
            var housing = ResourceCells.housing(resource);
            var output = conditional(consumer, resource);

            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, cell)
                    .requires(ConventionTags.ME_CHEST)
                    .requires(component)
                    .requires(ConventionTags.ENERGY_CELL)
                    .requires(housing)
                    .unlockedBy("has_" + housing.id().getPath(), has(housing))
                    .unlockedBy("has_energy_cell", has(AEBlocks.ENERGY_CELL))
                    .save(output, cell.get().getRecipeId());

            output.accept(cell.id().withPrefix("cell_upgrade/"),
                    new StorageCellDisassemblyRecipe(cell.asItem(),
                            List.of(AEBlocks.ME_CHEST.stack(), AEBlocks.ENERGY_CELL.stack(), housing.stack(),
                                    component.getDefaultInstance())),
                    null);
        }

        for (var resource : ResourceType.values()) {
            addUpgrades(conditional(consumer, resource), ResourceCells.CELLS.stream()
                    .filter(cell -> cell.resource() == resource)
                    .map(cell -> new UpgradeRecipes.CellUpgradeTier(cell.tier().idSuffix(), cell.cell(),
                            cell.tier().componentSupplier().get()))
                    .toList());
            addUpgrades(conditional(consumer, resource), ResourceCells.PORTABLES.stream()
                    .filter(cell -> cell.resource() == resource)
                    .map(cell -> new UpgradeRecipes.CellUpgradeTier(cell.tier().idSuffix(), cell.cell(),
                            cell.tier().componentSupplier().get()))
                    .toList());
        }
    }

    /**
     * @param component Null for an empty housing.
     */
    private static ShapedRecipeBuilder cell(ItemLike result, ResourceType resource, @Nullable ItemLike component) {
        var recipe = ShapedRecipeBuilder.shaped(RecipeCategory.MISC, result)
                .pattern("aba")
                .pattern(component == null ? "b b" : "bdb")
                // Like the machines of Industrial Foregoing, the soul cells are made of plastic and pink slime
                .pattern(resource == ResourceType.SOUL ? "cec" : "ccc")
                .define('a', AEBlocks.QUARTZ_GLASS);
        if (resource == ResourceType.SOUL) {
            recipe.define('b', resource.housingMaterial())
                    .define('c', PLASTIC)
                    .define('e', PINK_SLIME);
        } else {
            recipe.define('b', ConventionTags.REDSTONE)
                    .define('c', resource.housingMaterial());
        }
        if (component != null) {
            recipe.define('d', component);
        }
        return recipe;
    }

    /**
     * Upgrades a cell in the crafting grid without emptying it.
     */
    private static void addUpgrades(RecipeOutput output, List<UpgradeRecipes.CellUpgradeTier> tiers) {
        for (int i = 0; i < tiers.size(); i++) {
            var from = tiers.get(i);
            for (var to : tiers.subList(i + 1, Math.min(tiers.size(), i + 1 + UpgradeRecipes.MAX_UPGRADE_STEPS))) {
                output.accept(from.cell().id().withPath(path -> "upgrade/" + path + "_to_" + to.suffix()),
                        new StorageCellUpgradeRecipe(from.cell().asItem(), to.component().asItem(),
                                to.cell().asItem(), from.component().asItem()),
                        null);
            }
        }
    }

    private static RecipeOutput conditional(RecipeOutput consumer, ResourceType resource) {
        var mod = resource.requiredMod();
        return mod == null ? consumer : consumer.withConditions(new ModLoadedCondition(mod));
    }
}
