package appeng.integration.modules.jei;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.minecraft.world.item.crafting.ShapelessRecipe;

import appeng.api.upgrades.Upgrades;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.items.tools.powered.UniversalTerminalItem;
import appeng.wireless.WirelessTerminalKind;
import appeng.core.FacadeCreativeTab;
import appeng.core.definitions.AEParts;
import appeng.items.parts.FacadeItem;
import appeng.recipes.game.StorageCellUpgradeRecipe;

/**
 * JEI does not display AE2s special crafting recipes on its own, so we generate stand-ins for them.
 */
final class ExtraCraftingRecipes {
    private ExtraCraftingRecipes() {
    }

    static List<RecipeHolder<CraftingRecipe>> storageCellUpgrades(RecipeManager recipeManager) {
        var result = new ArrayList<RecipeHolder<CraftingRecipe>>();
        for (var holder : recipeManager.getAllRecipesFor(RecipeType.CRAFTING)) {
            if (holder.value() instanceof StorageCellUpgradeRecipe recipe) {
                result.add(shapeless(holder.id(), new ItemStack(recipe.getResultCell()),
                        Ingredient.of(recipe.getInputCell()), Ingredient.of(recipe.getInputComponent())));
            }
        }
        return result;
    }

    static List<RecipeHolder<CraftingRecipe>> itemUpgrades() {
        var result = new ArrayList<RecipeHolder<CraftingRecipe>>();
        for (var entry : Upgrades.getUpgradableItems().entrySet()) {
            var baseItem = entry.getKey();
            for (var upgrade : entry.getValue()) {
                var upgraded = new ItemStack(baseItem);
                baseItem.getUpgrades(upgraded).addItems(new ItemStack(upgrade));

                var id = AppEng.makeId("add_item_upgrade/" + BuiltInRegistries.ITEM.getKey(baseItem.asItem()).getPath()
                        + "/" + BuiltInRegistries.ITEM.getKey(upgrade).getPath());
                result.add(shapeless(id, upgraded, Ingredient.of(baseItem), Ingredient.of(upgrade)));
            }
        }
        return result;
    }

    /**
     * The pairs of single terminals that can be combined into a universal terminal.
     */
    static List<RecipeHolder<CraftingRecipe>> universalTerminals() {
        var result = new ArrayList<RecipeHolder<CraftingRecipe>>();
        var kinds = WirelessTerminalKind.values();
        var universal = AEItems.WIRELESS_UNIVERSAL_TERMINAL.get();
        for (int i = 0; i < kinds.length; i++) {
            for (int j = i + 1; j < kinds.length; j++) {
                var first = new ItemStack(UniversalTerminalItem.getSingleTerminal(kinds[i]));
                var second = new ItemStack(UniversalTerminalItem.getSingleTerminal(kinds[j]));
                var output = universal.merge(List.of(first, second), kinds[i].bit() | kinds[j].bit()).result();
                var id = AppEng.makeId("universal_terminal/" + i + "_" + j);
                result.add(shapeless(id, output, Ingredient.of(first), Ingredient.of(second)));
            }
        }
        return result;
    }

    /**
     * The sky stone conversions are a special recipe, which the viewer cannot list by itself.
     */
    static List<RecipeHolder<CraftingRecipe>> skyStoneConversions() {
        var result = new ArrayList<RecipeHolder<CraftingRecipe>>();
        int index = 0;
        for (var variant : appeng.core.definitions.SkyStoneVariants.getVariants()) {
            var base = variant.base().asItem();
            var skyStone = variant.skyStone().asItem();
            result.add(shapeless(AppEng.makeId("sky_stone_conversion/to/" + index), new ItemStack(skyStone),
                    Ingredient.of(base), Ingredient.of(AEItems.SKY_DUST)));
            result.add(shapeless(AppEng.makeId("sky_stone_conversion/back/" + index++), new ItemStack(base),
                    Ingredient.of(skyStone), Ingredient.of(AEItems.CERTUS_QUARTZ_DUST)));
        }
        return result;
    }

    static List<RecipeHolder<CraftingRecipe>> facades() {
        var result = new ArrayList<RecipeHolder<CraftingRecipe>>();
        var anchor = Ingredient.of(AEParts.CABLE_ANCHOR.stack());
        int index = 0;
        for (var facade : FacadeCreativeTab.getDisplayItems()) {
            if (!(facade.getItem() instanceof FacadeItem facadeItem)) {
                continue;
            }
            var texture = facadeItem.getTextureItem(facade);
            if (texture.isEmpty()) {
                continue;
            }

            var ingredients = NonNullList.withSize(9, Ingredient.EMPTY);
            ingredients.set(1, anchor);
            ingredients.set(3, anchor);
            ingredients.set(4, Ingredient.of(texture));
            ingredients.set(5, anchor);
            ingredients.set(7, anchor);

            var pattern = new ShapedRecipePattern(3, 3, ingredients, java.util.Optional.empty());
            var recipe = new ShapedRecipe("", CraftingBookCategory.MISC, pattern, facade.copyWithCount(4));
            result.add(new RecipeHolder<>(AppEng.makeId("facade/" + index++), recipe));
        }
        return result;
    }

    private static RecipeHolder<CraftingRecipe> shapeless(ResourceLocation id, ItemStack output,
            Ingredient... inputs) {
        var ingredients = NonNullList.<Ingredient>create();
        for (var input : inputs) {
            ingredients.add(input);
        }
        return new RecipeHolder<>(id, new ShapelessRecipe("", CraftingBookCategory.MISC, output, ingredients));
    }
}
