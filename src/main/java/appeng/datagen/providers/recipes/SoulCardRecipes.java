/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.datagen.providers.recipes;

import java.util.concurrent.CompletableFuture;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import appeng.api.ids.AEItemIds;
import appeng.core.AppEng;

/**
 * The Soul Card is made in the Dissolution Chamber of Industrial Foregoing, which is not present during data generation,
 * so the recipe is written as JSON with mod conditions.
 */
public class SoulCardRecipes implements DataProvider {
    private final PackOutput.PathProvider recipes;

    public SoulCardRecipes(PackOutput output) {
        this.recipes = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        var conditions = new JsonArray();
        for (var modId : new String[] { "industrialforegoing", "industrialforegoingsouls", "soulplied_energistics" }) {
            var condition = new JsonObject();
            condition.addProperty("type", "neoforge:mod_loaded");
            condition.addProperty("modid", modId);
            conditions.add(condition);
        }

        var surge = "industrialforegoingsouls:soul_surge";
        var input = new JsonArray();
        for (var item : new String[] { surge, "ae2:advanced_card", surge, surge, surge, surge, "ae2:fluix_crystal",
                surge }) {
            var ingredient = new JsonObject();
            ingredient.addProperty("item", item);
            input.add(ingredient);
        }

        var fluid = new JsonObject();
        fluid.addProperty("amount", 500);
        fluid.addProperty("fluid", "industrialforegoing:pink_slime");

        var result = new JsonObject();
        result.addProperty("id", AEItemIds.SOUL_CARD.toString());
        result.addProperty("count", 1);

        var recipe = new JsonObject();
        recipe.add("neoforge:conditions", conditions);
        recipe.addProperty("type", "industrialforegoing:dissolution_chamber");
        recipe.add("input", input);
        recipe.add("inputFluid", fluid);
        recipe.addProperty("processingTime", 300);
        recipe.add("output", result);

        return DataProvider.saveStable(output, recipe, recipes.json(AppEng.makeId("materials/soul_card")));
    }

    @Override
    public String getName() {
        return "Soul Card recipe";
    }
}
