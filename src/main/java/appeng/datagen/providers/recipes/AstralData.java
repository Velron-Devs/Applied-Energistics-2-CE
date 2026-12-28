/*
 * The loot tables and item models are ported from AppliedAstralsorcery
 * (https://github.com/Aquariverr/AppliedAstralsorcery) by Aquariverr. MIT License, see
 * META-INF/licenses/AppliedAstralsorcery.txt.
 */

package appeng.datagen.providers.recipes;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import appeng.core.AppEng;

/**
 * Loot tables and flat item models of the Astral Sorcery support. Everything is referred to by id, because data
 * generation runs without Astral Sorcery. This class must not use the classes of the rest of the package.
 */
public class AstralData implements DataProvider {
    /** Blocks that drop themselves. */
    private static final List<String> SELF_DROPS = List.of("altar_automation_interface", "astral_fluix_block",
            "constellation_relay", "iridescent_attunement_altar", "lumen_crystal_block", "me_chalice",
            "me_lumen_alchemy_array", "me_lumen_array", "me_lumen_crystallizer", "me_lumen_filament",
            "me_starlight_infuser", "me_tree_beacon", "starlight_transmutation_chamber");

    /** Blocks mined with a pickaxe. */
    public static final List<ResourceLocation> PICKAXE_BLOCKS = ids("iridescent_attunement_altar",
            "constellation_relay", "me_celestial_gateway", "auto_starmetal_chisel", "altar_automation_interface",
            "me_lumen_filament", "me_lumen_array", "me_lumen_alchemy_array", "me_chalice", "me_tree_beacon",
            "me_starlight_infuser", "me_lumen_crystallizer", "astral_fluix_cluster", "astral_fluix_block",
            "lumen_crystal_block", "starlight_mysterious_cube", "starlight_transmutation_chamber");

    public static final List<ResourceLocation> INSCRIBER_PRESSES = ids("astral_processor_press",
            "lumen_processor_press");

    private final PackOutput.PathProvider lootTables;
    private final PackOutput.PathProvider itemModels;

    public AstralData(PackOutput output) {
        this.lootTables = output.createPathProvider(PackOutput.Target.DATA_PACK, "loot_table");
        this.itemModels = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "models/item");
    }

    private static List<ResourceLocation> ids(String... names) {
        return List.of(names).stream().map(AppEng::makeId).toList();
    }

    /** The conditions of everything that needs Astral Sorcery. */
    static JsonArray conditions(String... otherMods) {
        var conditions = new JsonArray();
        conditions.add(modLoaded("astralsorcery"));
        for (var mod : otherMods) {
            conditions.add(modLoaded(mod));
        }
        var not = new JsonObject();
        not.addProperty("type", "neoforge:not");
        not.add("value", modLoaded("appliedas"));
        conditions.add(not);
        return conditions;
    }

    private static JsonObject modLoaded(String mod) {
        var condition = new JsonObject();
        condition.addProperty("type", "neoforge:mod_loaded");
        condition.addProperty("modid", mod);
        return condition;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        var futures = new ArrayList<CompletableFuture<?>>();
        for (var name : SELF_DROPS) {
            loot(output, futures, name, pool(name));
        }
        // Both presses come out of the cube
        loot(output, futures, "starlight_mysterious_cube", pool("astral_processor_press"),
                pool("lumen_processor_press"));
        loot(output, futures, "auto_starmetal_chisel", """
                {
                  "rolls": 1,
                  "conditions": [ { "condition": "minecraft:survives_explosion" } ],
                  "entries": [ {
                    "type": "minecraft:item",
                    "name": "ae2:auto_starmetal_chisel",
                    "functions": [ {
                      "function": "minecraft:copy_components",
                      "source": "block_entity",
                      "include": [ "minecraft:enchantments", "minecraft:repair_cost", "minecraft:custom_name" ]
                    } ]
                  } ]
                }
                """);
        loot(output, futures, "me_celestial_gateway", """
                {
                  "rolls": 1,
                  "conditions": [ { "condition": "minecraft:survives_explosion" } ],
                  "entries": [
                    {
                      "type": "minecraft:item",
                      "name": "ae2:me_celestial_gateway",
                      "functions": [ {
                        "function": "minecraft:copy_components",
                        "source": "block_entity",
                        "include": [ "minecraft:custom_name", "astralsorcery:color" ]
                      } ]
                    },
                    {
                      "type": "minecraft:item",
                      "name": "astralsorcery:aquamarine",
                      "conditions": [ { "condition": "astralsorcery:lockable_tile_entity" } ]
                    }
                  ]
                }
                """);
        loot(output, futures, "astral_fluix_cluster", """
                {
                  "rolls": 1,
                  "conditions": [ {
                    "condition": "minecraft:block_state_property",
                    "block": "ae2:astral_fluix_cluster",
                    "properties": { "stage": "4" }
                  } ],
                  "entries": [ { "type": "minecraft:item", "name": "ae2:astral_fluix_crystal" } ],
                  "functions": [
                    { "function": "astralsorcery:copy_crystal_properties" },
                    { "function": "minecraft:explosion_decay" }
                  ]
                }
                """);

        for (var name : List.of("astral_fluix_crystal", "astral_processor", "astral_processor_press",
                "lumen_cell_housing", "lumen_processor", "lumen_processor_press", "lumen_storage_component_1k",
                "lumen_storage_component_4k", "lumen_storage_component_16k", "lumen_storage_component_64k",
                "lumen_storage_component_256k", "printed_astral_processor", "printed_lumen_processor",
                "starlight_acceleration_card")) {
            flatModel(output, futures, name, "ae2:item/astral/" + name);
        }
        for (var size : List.of("1k", "4k", "16k", "64k", "256k")) {
            var name = "lumen_storage_cell_" + size;
            flatModel(output, futures, name, "ae2:item/astral/" + name, "ae2:item/storage_cell_led");
        }

        // Placeholders: textures of this mod
        flatModel(output, futures, "constellation_core", "ae2:item/quantum_entangled_singularity");
        var wand = model("minecraft:item/handheld", "ae2:item/charged_staff");
        wand.add("overrides", JsonParser.parseString("""
                [ { "predicate": { "ae2:linked": 1 }, "model": "ae2:item/me_resonating_wand_linked" } ]
                """));
        save(output, futures, wand, "me_resonating_wand");
        save(output, futures, model("minecraft:item/handheld", "ae2:item/charged_staff", "ae2:item/memory_card_led"),
                "me_resonating_wand_linked");

        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    private static String pool(String item) {
        return """
                {
                  "rolls": 1,
                  "conditions": [ { "condition": "minecraft:survives_explosion" } ],
                  "entries": [ { "type": "minecraft:item", "name": "ae2:%s" } ]
                }
                """.formatted(item);
    }

    private void loot(CachedOutput output, List<CompletableFuture<?>> futures, String block, String... pools) {
        var array = new JsonArray();
        for (var pool : pools) {
            array.add(JsonParser.parseString(pool));
        }
        var table = new JsonObject();
        table.add("neoforge:conditions", conditions());
        table.addProperty("type", "minecraft:block");
        table.add("pools", array);
        table.addProperty("random_sequence", AppEng.makeId("blocks/" + block).toString());
        futures.add(DataProvider.saveStable(output, table, lootTables.json(AppEng.makeId("blocks/" + block))));
    }

    private static JsonObject model(String parent, String... layers) {
        var textures = new JsonObject();
        for (int i = 0; i < layers.length; i++) {
            textures.addProperty("layer" + i, layers[i]);
        }
        var model = new JsonObject();
        model.addProperty("parent", parent);
        model.add("textures", textures);
        return model;
    }

    private void flatModel(CachedOutput output, List<CompletableFuture<?>> futures, String name, String... layers) {
        save(output, futures, model("minecraft:item/generated", layers), name);
    }

    private void save(CachedOutput output, List<CompletableFuture<?>> futures, JsonObject model, String name) {
        futures.add(DataProvider.saveStable(output, model, itemModels.json(AppEng.makeId(name))));
    }

    @Override
    public String getName() {
        return "Astral Sorcery loot tables and item models";
    }
}
