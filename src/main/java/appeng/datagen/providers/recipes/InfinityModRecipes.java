package appeng.datagen.providers.recipes;

import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import appeng.api.ids.AEItemIds;
import appeng.core.AppEng;
import appeng.items.storage.infinity.InfinityCellType;

/**
 * Recipes of the infinity cells for materials of other mods, written as JSON with mod conditions since those items are
 * not present during data generation.
 */
public class InfinityModRecipes implements DataProvider {
    private final PackOutput.PathProvider recipes;

    public InfinityModRecipes(PackOutput output) {
        this.recipes = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        var futures = new ArrayList<CompletableFuture<?>>();
        for (var type : InfinityCellType.ALL) {
            if (type.requiredMod() != null) {
                futures.add(DataProvider.saveStable(output, recipe(type),
                        recipes.json(AppEng.makeId("infinity/" + type.id()))));
            }
        }
        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    private static JsonObject recipe(InfinityCellType type) {
        var condition = new JsonObject();
        condition.addProperty("type", "neoforge:mod_loaded");
        condition.addProperty("modid", type.requiredMod());
        var conditions = new JsonArray();
        conditions.add(condition);

        var pattern = new JsonArray();
        pattern.add("mmm");
        pattern.add("mcm");
        pattern.add("mhm");

        var key = new JsonObject();
        key.add("m", item(type.ingredient().toString()));
        key.add("c", item(type.componentId().toString()));
        key.add("h", item(AEItemIds.ITEM_CELL_HOUSING.toString()));

        var result = new JsonObject();
        result.addProperty("id", AppEng.makeId(type.id()).toString());
        result.addProperty("count", 1);

        var recipe = new JsonObject();
        recipe.add("neoforge:conditions", conditions);
        recipe.addProperty("type", "minecraft:crafting_shaped");
        recipe.addProperty("category", "misc");
        recipe.add("pattern", pattern);
        recipe.add("key", key);
        recipe.add("result", result);
        return recipe;
    }

    private static JsonObject item(String id) {
        var ingredient = new JsonObject();
        ingredient.addProperty("item", id);
        return ingredient;
    }

    @Override
    public String getName() {
        return "Infinity cell recipes for other mods";
    }
}
