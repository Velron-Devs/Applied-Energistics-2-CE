/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.datagen.providers.recipes;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.integration.modules.mekanism.multiplier.MultiplicationRecipe;
import appeng.integration.modules.mekanism.multiplier.MultiplierModule;

/**
 * Recipes and loot tables, all conditional on Mekanism. Written as JSON because the Mekanism items are not there during
 * data generation.
 */
public class MultiplierData implements DataProvider {
    private final PackOutput.PathProvider recipes;
    private final PackOutput.PathProvider lootTables;
    private final List<CompletableFuture<?>> files = new ArrayList<>();
    private CachedOutput cache;

    public MultiplierData(PackOutput output) {
        this.recipes = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
        this.lootTables = output.createPathProvider(PackOutput.Target.DATA_PACK, "loot_table");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        this.cache = output;
        this.files.clear();

        // Multipliers, built like Mekanism machines
        var alloys = List.of("basic", "infused", "reinforced", "atomic");
        var circuits = List.of("basic", "advanced", "elite", "ultimate");
        String previous = null;
        for (int i = 0; i < MultiplierModule.multipliers().size(); i++) {
            var id = MultiplierModule.multipliers().get(i).id().toString();
            shaped(MultiplierModule.multipliers().get(i).id().getPath(), List.of("ACA", "IXI", "ACA"), Map.of(
                    "A", tag("mekanism:alloys/" + alloys.get(i)),
                    "C", tag("c:circuits/" + circuits.get(i)),
                    "I", tag("c:ingots/osmium"),
                    "X", item(previous == null ? "mekanism:steel_casing" : previous)), id);
            previous = id;
        }

        var processorAlloys = List.of("", "mekanism:alloy_infused", "mekanism:alloy_reinforced",
                "mekanism:alloy_atomic");
        previous = null;
        for (int i = 0; i < MultiplierModule.processors().size(); i++) {
            var block = MultiplierModule.processors().get(i);
            var id = block.id().toString();
            if (previous == null) {
                shaped(block.id().getPath(), List.of("IRI", "RXR", "IRI"), Map.of(
                        "I", item("minecraft:iron_ingot"),
                        "R", item("minecraft:redstone"),
                        "X", item("ae2:certus_quartz_crystal")), id);
            } else {
                shaped(block.id().getPath(), List.of("AMA", "MPM", "AMA"), Map.of(
                        "A", item(processorAlloys.get(i)),
                        "M", item("minecraft:iron_ingot"),
                        "P", item(previous)), id);
            }
            previous = id;
        }

        var crafter = MultiplierModule.crafter();
        shaped(crafter.id().getPath(), List.of(" I ", "ICI", " R "), Map.of(
                "I", item("minecraft:iron_ingot"),
                "C", item("minecraft:crafting_table"),
                "R", item("minecraft:redstone")), crafter.id().toString());

        multiplication("certus_quartz_crystal", 200, 200);
        multiplication("charged_certus_quartz_crystal", 240, 220);
        multiplication("fluix_crystal", 280, 240);

        var blocks = new ArrayList<String>();
        MultiplierModule.multipliers().forEach(block -> blocks.add(block.id().getPath()));
        MultiplierModule.processors().forEach(block -> blocks.add(block.id().getPath()));
        blocks.add(crafter.id().getPath());
        blocks.forEach(this::lootTable);

        return CompletableFuture.allOf(files.toArray(CompletableFuture[]::new));
    }

    private static JsonObject tag(String id) {
        var json = new JsonObject();
        json.addProperty("tag", id);
        return json;
    }

    private static JsonObject item(String id) {
        var json = new JsonObject();
        json.addProperty("item", id);
        return json;
    }

    private static JsonObject stack(String id, int count) {
        var json = new JsonObject();
        json.addProperty("id", id);
        json.addProperty("count", count);
        return json;
    }

    private static JsonObject conditional(String type) {
        var condition = new JsonObject();
        condition.addProperty("type", "neoforge:mod_loaded");
        condition.addProperty("modid", MultiplierModule.MEKANISM);
        var conditions = new JsonArray();
        conditions.add(condition);
        var json = new JsonObject();
        json.add("neoforge:conditions", conditions);
        json.addProperty("type", type);
        return json;
    }

    private void shaped(String name, List<String> pattern, Map<String, JsonObject> key, String result) {
        var json = conditional("minecraft:crafting_shaped");
        var rows = new JsonArray();
        pattern.forEach(rows::add);
        json.add("pattern", rows);
        var keys = new JsonObject();
        key.entrySet().stream().sorted(Map.Entry.comparingByKey())
                .forEach(entry -> keys.add(entry.getKey(), entry.getValue()));
        json.add("key", keys);
        json.add("result", stack(result, 1));
        save(recipes, "crystal_multiplier/" + name, json);
    }

    private void multiplication(String crystal, int energy, int ticks) {
        var json = conditional("ae2:crystal_multiplication");
        json.add("seed", item("ae2:" + crystal));
        json.add("result", stack("ae2:" + crystal, 2));
        json.addProperty("energy_per_tick", energy);
        json.addProperty("ticks", ticks);
        json.addProperty("crystals_per_parallel", MultiplicationRecipe.DEFAULT_CRYSTALS_PER_LANE);
        save(recipes, "crystal_multiplication/" + crystal, json);
    }

    private void lootTable(String name) {
        var entry = new JsonObject();
        entry.addProperty("type", "minecraft:item");
        entry.addProperty("name", AppEng.makeId(name).toString());
        var entries = new JsonArray();
        entries.add(entry);
        var explosion = new JsonObject();
        explosion.addProperty("condition", "minecraft:survives_explosion");
        var poolConditions = new JsonArray();
        poolConditions.add(explosion);
        var pool = new JsonObject();
        pool.addProperty("rolls", 1);
        pool.add("entries", entries);
        pool.add("conditions", poolConditions);
        var pools = new JsonArray();
        pools.add(pool);

        var table = conditional("minecraft:block");
        table.add("pools", pools);
        table.addProperty("random_sequence", AppEng.makeId("blocks/" + name).toString());
        save(lootTables, "blocks/" + name, table);
    }

    private void save(PackOutput.PathProvider path, String name, JsonObject json) {
        files.add(DataProvider.saveStable(cache, json, path.json(AppEng.makeId(name))));
    }

    @Override
    public String getName() {
        return "Crystal multiplier recipes and loot tables";
    }
}
