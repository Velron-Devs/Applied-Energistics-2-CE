package appeng.datagen.providers.recipes;

import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.block.connector.ConnectorType;

/**
 * Recipes and loot tables of the connectors. The storage mods are not present during data generation, so both are
 * written as JSON with a mod condition.
 */
public class ConnectorData implements DataProvider {
    private final PackOutput.PathProvider recipes;
    private final PackOutput.PathProvider lootTables;

    public ConnectorData(PackOutput output) {
        this.recipes = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
        this.lootTables = output.createPathProvider(PackOutput.Target.DATA_PACK, "loot_table");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        var writes = new ArrayList<CompletableFuture<?>>();
        for (var type : ConnectorType.values()) {
            writes.add(DataProvider.saveStable(output, recipe(type),
                    recipes.json(AppEng.makeId("inventory_connectors/" + type.id()))));
            writes.add(DataProvider.saveStable(output, lootTable(type),
                    lootTables.json(AppEng.makeId("blocks/" + type.id()))));
        }
        return CompletableFuture.allOf(writes.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "Inventory connector recipes and loot";
    }

    /** Iron, two storage buses, two items of the storage mod and an engineering processor. */
    private static JsonObject recipe(ConnectorType type) {
        var pattern = new JsonArray();
        pattern.add("IBI");
        pattern.add("CPC");
        pattern.add("IBI");

        var key = new JsonObject();
        key.add("I", object("tag", "c:ingots/iron"));
        key.add("B", object("item", "ae2:storage_bus"));
        key.add("C", object("item", type.modId() + ":" + type.ingredient()));
        key.add("P", object("item", "ae2:engineering_processor"));

        var result = object("id", AppEng.makeId(type.id()).toString());
        result.addProperty("count", 1);

        var recipe = conditional(type, "minecraft:crafting_shaped");
        recipe.add("pattern", pattern);
        recipe.add("key", key);
        recipe.add("result", result);
        return recipe;
    }

    private static JsonObject lootTable(ConnectorType type) {
        var entry = object("type", "minecraft:item");
        entry.addProperty("name", AppEng.makeId(type.id()).toString());
        var entries = new JsonArray();
        entries.add(entry);

        var conditions = new JsonArray();
        conditions.add(object("condition", "minecraft:survives_explosion"));

        var pool = new JsonObject();
        pool.addProperty("rolls", 1);
        pool.add("entries", entries);
        pool.add("conditions", conditions);
        var pools = new JsonArray();
        pools.add(pool);

        var table = conditional(type, "minecraft:block");
        table.add("pools", pools);
        table.addProperty("random_sequence", AppEng.makeId("blocks/" + type.id()).toString());
        return table;
    }

    private static JsonObject conditional(ConnectorType type, String jsonType) {
        var condition = object("type", "neoforge:mod_loaded");
        condition.addProperty("modid", type.modId());
        var conditions = new JsonArray();
        conditions.add(condition);

        var json = new JsonObject();
        json.add("neoforge:conditions", conditions);
        json.addProperty("type", jsonType);
        return json;
    }

    private static JsonObject object(String name, String value) {
        var json = new JsonObject();
        json.addProperty(name, value);
        return json;
    }
}
