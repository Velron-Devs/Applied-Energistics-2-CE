package appeng.datagen.providers;

import static appeng.core.definitions.OritechBlockType.ME_DOCK;
import static appeng.core.definitions.OritechBlockType.ME_INTERFACE_ADDON;
import static appeng.core.definitions.OritechBlockType.ME_INTERFACE_CORE;
import static appeng.core.definitions.OritechBlockType.ME_PATTERN_CORE;
import static appeng.core.definitions.OritechBlockType.ME_PATTERN_PROVIDER_ADDON;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.core.definitions.OritechBlockType;

/**
 * Models, recipes and loot tables of the ME blocks for Oritech machines. Their blocks extend classes of Oritech, which
 * data generation does not have, so everything is written as JSON with a mod condition. The models only use textures of
 * AE2.
 */
public class OritechDataProvider implements DataProvider {
    /** The boxes of the addons, from their base at the bottom to their top. */
    private static final int[][] ADDON_BOXES = {
            { 4, 0, 4, 12, 1, 12 },
            { 4, 1, 6, 6, 3, 10 },
            { 10, 1, 6, 12, 3, 10 },
            { 2, 3, 2, 14, 5, 14 },
            { 3, 5, 3, 13, 6, 13 },
    };

    private final PackOutput.PathProvider recipes;
    private final PackOutput.PathProvider lootTables;
    private final PackOutput.PathProvider blockStates;
    private final PackOutput.PathProvider models;

    public OritechDataProvider(PackOutput output) {
        this.recipes = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
        this.lootTables = output.createPathProvider(PackOutput.Target.DATA_PACK, "loot_table");
        this.blockStates = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "blockstates");
        this.models = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "models");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        var writes = new ArrayList<CompletableFuture<?>>();
        for (var type : OritechBlockType.values()) {
            writes.add(save(output, lootTables, "blocks/" + type.id(), lootTable(type)));
        }

        writes.add(save(output, recipes, "oritech/" + ME_DOCK.id(), addonRecipe(ME_DOCK,
                item("oritech:machine_extender"))));
        writes.add(save(output, recipes, "oritech/" + ME_PATTERN_PROVIDER_ADDON.id(),
                addonRecipe(ME_PATTERN_PROVIDER_ADDON, item("ae2:pattern_provider"))));
        writes.add(save(output, recipes, "oritech/" + ME_INTERFACE_ADDON.id(),
                addonRecipe(ME_INTERFACE_ADDON, item("ae2:interface"))));
        writes.add(save(output, recipes, "oritech/" + ME_PATTERN_CORE.id(),
                coreRecipe(ME_PATTERN_CORE, "ae2:pattern_provider")));
        writes.add(save(output, recipes, "oritech/" + ME_INTERFACE_CORE.id(),
                coreRecipe(ME_INTERFACE_CORE, "ae2:interface")));

        // Dock
        writes.add(save(output, models, "block/me_dock", cube("ae2:block/controller_powered")));
        writes.add(save(output, models, "block/me_dock_off", cube("ae2:block/controller")));
        var dock = new JsonObject();
        dock.add("online=true", model("me_dock"));
        dock.add("online=false", model("me_dock_off"));
        writes.add(save(output, blockStates, ME_DOCK.id(), variants(dock)));
        writes.add(save(output, models, "item/me_dock", itemModel("me_dock_off")));

        // Addons
        for (var entry : List.of(
                List.of(ME_PATTERN_PROVIDER_ADDON.id(), "ae2:block/pattern_provider"),
                List.of(ME_INTERFACE_ADDON.id(), "ae2:block/interface"))) {
            var id = entry.get(0);
            writes.add(save(output, models, "block/" + id, addonModel(entry.get(1))));
            writes.add(save(output, blockStates, id, addonBlockState(id)));
            writes.add(save(output, models, "item/" + id, itemModel(id)));
        }

        // Cores
        for (var entry : List.of(
                List.of(ME_PATTERN_CORE.id(), "ae2:block/pattern_provider"),
                List.of(ME_INTERFACE_CORE.id(), "ae2:block/interface"))) {
            var id = entry.get(0);
            writes.add(save(output, models, "block/" + id, cube(entry.get(1))));
            writes.add(save(output, models, "block/" + id + "_formed_on", badge("ae2:block/controller_powered", 15)));
            writes.add(save(output, models, "block/" + id + "_formed_off", badge("ae2:block/controller", 0)));
            writes.add(save(output, blockStates, id, coreBlockState(id)));
            writes.add(save(output, models, "item/" + id, itemModel(id)));
        }

        return CompletableFuture.allOf(writes.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "Oritech block models, recipes and loot";
    }

    private static CompletableFuture<?> save(CachedOutput output, PackOutput.PathProvider paths, String path,
            JsonObject json) {
        return DataProvider.saveStable(output, json, paths.json(AppEng.makeId(path)));
    }

    /** Plastic plates, the device, logic processors and Oritech plating. */
    private static JsonObject addonRecipe(OritechBlockType type, JsonObject center) {
        var key = new JsonObject();
        key.add("A", object("tag", "c:plates/plastic"));
        key.add("B", center);
        key.add("C", item("ae2:logic_processor"));
        key.add("D", object("tag", "oritech:plating"));
        return shaped(type, key, "AAA", "ABA", "CDC");
    }

    private static JsonObject coreRecipe(OritechBlockType type, String device) {
        var key = new JsonObject();
        key.add("A", item("oritech:machine_core_5"));
        key.add("B", item(device));
        return shaped(type, key, "A", "B");
    }

    private static JsonObject shaped(OritechBlockType type, JsonObject key, String... rows) {
        var pattern = new JsonArray();
        for (var row : rows) {
            pattern.add(row);
        }
        var result = object("id", AppEng.makeId(type.id()).toString());
        result.addProperty("count", 1);

        var recipe = conditional("minecraft:crafting_shaped");
        recipe.add("pattern", pattern);
        recipe.add("key", key);
        recipe.add("result", result);
        return recipe;
    }

    private static JsonObject lootTable(OritechBlockType type) {
        var entry = object("type", "minecraft:item");
        entry.addProperty("name", AppEng.makeId(type.id()).toString());

        var pool = new JsonObject();
        pool.addProperty("rolls", 1);
        pool.add("entries", array(entry));
        pool.add("conditions", array(object("condition", "minecraft:survives_explosion")));

        var table = conditional("minecraft:block");
        table.add("pools", array(pool));
        table.addProperty("random_sequence", AppEng.makeId("blocks/" + type.id()).toString());
        return table;
    }

    private static JsonObject conditional(String type) {
        var condition = object("type", "neoforge:mod_loaded");
        condition.addProperty("modid", OritechBlockType.MOD_ID);
        var json = new JsonObject();
        json.add("neoforge:conditions", array(condition));
        json.addProperty("type", type);
        return json;
    }

    private static JsonObject cube(String texture) {
        var textures = object("all", texture);
        var json = object("parent", "minecraft:block/cube_all");
        json.add("textures", textures);
        return json;
    }

    private static JsonObject addonModel(String texture) {
        var textures = object("all", texture);
        textures.addProperty("particle", texture);
        var elements = new JsonArray();
        for (var box : ADDON_BOXES) {
            elements.add(element("#all", 0, box[0], box[1], box[2], box[3], box[4], box[5]));
        }
        var json = object("parent", "minecraft:block/block");
        json.add("textures", textures);
        json.add("elements", elements);
        return json;
    }

    /** A small plate on every face, so that the model of the formed machine stays visible. */
    private static JsonObject badge(String texture, int light) {
        var textures = object("badge", texture);
        textures.addProperty("particle", texture);
        var elements = new JsonArray();
        elements.add(element("#badge", light, 6, -0.01, 6, 10, 0.5, 10));
        elements.add(element("#badge", light, 6, 15.5, 6, 10, 16.01, 10));
        elements.add(element("#badge", light, 6, 6, -0.01, 10, 10, 0.5));
        elements.add(element("#badge", light, 6, 6, 15.5, 10, 10, 16.01));
        elements.add(element("#badge", light, -0.01, 6, 6, 0.5, 10, 10));
        elements.add(element("#badge", light, 15.5, 6, 6, 16.01, 10, 10));
        var json = new JsonObject();
        json.add("textures", textures);
        json.add("elements", elements);
        return json;
    }

    private static JsonObject element(String texture, int light, double x1, double y1, double z1, double x2, double y2,
            double z2) {
        var faces = new JsonObject();
        for (var face : new String[] { "down", "up", "north", "south", "west", "east" }) {
            faces.add(face, object("texture", texture));
        }
        var element = new JsonObject();
        element.add("from", numbers(x1, y1, z1));
        element.add("to", numbers(x2, y2, z2));
        if (light > 0) {
            var data = new JsonObject();
            data.addProperty("block_light", light);
            data.addProperty("sky_light", light);
            element.add("neoforge_data", data);
        }
        element.add("faces", faces);
        return element;
    }

    private static JsonObject addonBlockState(String id) {
        var variants = new JsonObject();
        variants.add("facing=up", model(id));
        variants.add("facing=down", rotated(id, 180, 0));
        variants.add("facing=north", rotated(id, 90, 0));
        variants.add("facing=east", rotated(id, 90, 90));
        variants.add("facing=south", rotated(id, 90, 180));
        variants.add("facing=west", rotated(id, 90, 270));
        return variants(variants);
    }

    private static JsonObject coreBlockState(String id) {
        var variants = new JsonObject();
        for (var online : new boolean[] { false, true }) {
            variants.add("core_used=false,online=" + online, model(id));
            variants.add("core_used=true,online=" + online, model(id + (online ? "_formed_on" : "_formed_off")));
        }
        return variants(variants);
    }

    private static JsonObject variants(JsonObject variants) {
        var json = new JsonObject();
        json.add("variants", variants);
        return json;
    }

    private static JsonObject model(String name) {
        return object("model", AppEng.makeId("block/" + name).toString());
    }

    private static JsonObject rotated(String name, int x, int y) {
        var json = model(name);
        json.addProperty("x", x);
        if (y != 0) {
            json.addProperty("y", y);
        }
        return json;
    }

    private static JsonObject itemModel(String block) {
        return object("parent", AppEng.makeId("block/" + block).toString());
    }

    private static JsonObject item(String id) {
        return object("item", id);
    }

    private static JsonObject object(String name, String value) {
        var json = new JsonObject();
        json.addProperty(name, value);
        return json;
    }

    private static JsonArray array(JsonObject value) {
        var array = new JsonArray();
        array.add(value);
        return array;
    }

    private static JsonArray numbers(double... values) {
        var array = new JsonArray();
        for (var value : values) {
            array.add(value);
        }
        return array;
    }
}
