/*
 * The recipes are ported from AppliedAstralsorcery (https://github.com/Aquariverr/AppliedAstralsorcery) by Aquariverr.
 * MIT License, see META-INF/licenses/AppliedAstralsorcery.txt.
 */

package appeng.datagen.providers.recipes;

import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import appeng.core.AppEng;

/**
 * The recipes of the Astral Sorcery support. They are written as json, because data generation runs without Astral
 * Sorcery and therefore without its recipe classes.
 */
public class AstralRecipes implements DataProvider {
    private final PackOutput.PathProvider recipes;

    public AstralRecipes(PackOutput output) {
        this.recipes = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        var futures = new ArrayList<CompletableFuture<?>>();
        Writer writer = (name, json, requiredMods) -> {
            var recipe = new JsonObject();
            recipe.add("neoforge:conditions", AstralData.conditions(requiredMods));
            JsonParser.parseString(json).getAsJsonObject().entrySet().forEach(entry -> {
                if (!entry.getKey().equals("neoforge:conditions")) {
                    recipe.add(entry.getKey(), entry.getValue());
                }
            });
            futures.add(DataProvider.saveStable(output, recipe, recipes.json(AppEng.makeId("astral/" + name))));
        };

        crystalPrints(writer);
        machines(writer);
        storage(writer);
        materials(writer);
        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    /** One recipe per crystal size: a crystal of size n is worth n + 1 circuit boards. */
    private static void crystalPrints(Writer writer) {
        for (int size = 0; size < 64; size++) {
            writer.add("inscriber/astral_processor_print_size_" + size, """
                    {
                      "type": "ae2:inscriber",
                      "mode": "inscribe",
                      "ingredients": {
                        "top": { "item": "ae2:astral_processor_press" },
                        "middle": { "type": "ae2:crystal_size", "size": %d }
                      },
                      "result": { "id": "ae2:printed_astral_processor", "count": %d }
                    }
                    """.formatted(size, size + 1));
        }
    }

    private static void machines(Writer writer) {
        writer.add("altar_automation_interface", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "G": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:ingots/gold"
                        }
                      },
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:illumination_powder"
                        }
                      },
                      "R": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:resonating_gem"
                        }
                      },
                      "A": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:astral_processor"
                        }
                      },
                      "S": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:stardust"
                        }
                      },
                      "F": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:fluix_crystal"
                        }
                      },
                      "X": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:constellation_core"
                        }
                      }
                    },
                    "pattern": [
                      "FSF",
                      "SXS",
                      "FSF"
                    ],
                    "relay_pattern": [
                      "GGPGG",
                      "GRARG",
                      "PA AP",
                      "GRARG",
                      "GGPGG"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:altar_automation_interface",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [
                    {
                      "ingredient": {
                        "type": "astralsorcery:is_stable_artifact"
                      },
                      "count": 1
                    }
                  ],
                  "required_fluid": [
                    {
                      "id": "astralsorcery:liquid_starlight",
                      "amount": 1000
                    },
                    {
                      "id": "astralsorcery:liquid_starlight",
                      "amount": 1000
                    }
                  ],
                  "required_lumen": [
                    {
                      "lumen": "astralsorcery:prismatic",
                      "amount": 600
                    }
                  ],
                  "required_starlight": [],
                  "required_type": "radiance"
                }
                """);
        writer.add("auto_starmetal_chisel", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "M": {
                        "type": "item",
                        "ingredient": {"item": "astralsorcery:marble_runed"}
                      },
                      "C": {
                        "type": "item",
                        "ingredient": {"item": "astralsorcery:chisel"}
                      },
                      "I": {
                        "type": "item",
                        "ingredient": {"item": "astralsorcery:starmetal_ingot"}
                      },
                      "P": {
                        "type": "item",
                        "ingredient": {"item": "ae2:lumen_processor"}
                      },
                      "W": {
                        "type": "item",
                        "ingredient": {"item": "astralsorcery:infused_wood"}
                      },
                      "G": {
                        "type": "item",
                        "ingredient": {"tag": "c:nuggets/gold"}
                      },
                      "E": {
                        "type": "item",
                        "ingredient": {"item": "astralsorcery:infused_wood_enriched"}
                      },
                      "V": {
                        "type": "item",
                        "ingredient": {"item": "astralsorcery:infused_wood_infused"}
                      }
                    },
                    "pattern": ["MCM", "IPI", "MWM"],
                    "relay_pattern": [
                      "     ",
                      "     ",
                      "     ",
                      " GEG ",
                      "GEVEG"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {"id": "ae2:auto_starmetal_chisel", "count": 1}
                  ],
                  "required_additional_inputs": [],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("constellation_relay", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "G": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:ingots/gold"
                        }
                      },
                      "L": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:glass_lens"
                        }
                      },
                      "W": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:infused_wood_planks"
                        }
                      },
                      "F": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:focus_relay"
                        }
                      },
                      "S": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:sooty_marble_runed"
                        }
                      },
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:astral_processor"
                        }
                      },
                      "Q": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:astral_fluix_crystal"
                        }
                      }
                    },
                    "pattern": [
                      "GLG",
                      "WFW",
                      "SPS"
                    ],
                    "relay_pattern": [
                      "  Q  ",
                      "     ",
                      "Q   Q",
                      "     ",
                      "  Q  "
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:constellation_relay",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("iridescent_attunement_altar", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "G": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:ingots/gold"
                        }
                      },
                      "X": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:lumen_crystal_block"
                        }
                      },
                      "M": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_runed"
                        }
                      },
                      "C": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:constellation_core"
                        }
                      },
                      "A": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:attunement_altar"
                        }
                      },
                      "Q": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:stardust"
                        }
                      },
                      "R": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:nuggets/gold"
                        }
                      },
                      "H": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:resonating_gem"
                        }
                      }
                    },
                    "pattern": [
                      "GXG",
                      "MCM",
                      "MAM"
                    ],
                    "relay_pattern": [
                      "Q R Q",
                      " H H ",
                      "R   R",
                      " H H ",
                      "Q R Q"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:iridescent_attunement_altar",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [
                    {
                      "ingredient": {
                        "item": "astralsorcery:stardust"
                      },
                      "count": 1
                    },
                    {
                      "ingredient": {
                        "item": "astralsorcery:stardust"
                      },
                      "count": 1
                    }
                  ],
                  "required_fluid": [
                    {
                      "id": "astralsorcery:liquid_starlight",
                      "amount": 1000
                    },
                    {
                      "id": "astralsorcery:liquid_starlight",
                      "amount": 1000
                    }
                  ],
                  "required_lumen": [
                    {
                      "lumen": "astralsorcery:akasha",
                      "amount": 600
                    }
                  ],
                  "required_starlight": [],
                  "required_type": "radiance"
                }
                """);
        writer.add("me_celestial_gateway", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "C": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:celestial_gateway"
                        }
                      },
                      "D": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:astral_processor"
                        }
                      },
                      "E": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:spatial_cell_component_128"
                        }
                      },
                      "G": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:ingots/gold"
                        }
                      },
                      "L": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:fluix_block"
                        }
                      },
                      "N": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:nocturnal_powder"
                        }
                      },
                      "R": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_runed"
                        }
                      }
                    },
                    "pattern": [
                      " E ",
                      "LCL",
                      "RRR"
                    ],
                    "relay_pattern": [
                      "D   D",
                      " NNN ",
                      " N N ",
                      "G   G",
                      "DG GD"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "count": 1,
                      "id": "ae2:me_celestial_gateway"
                    }
                  ],
                  "required_additional_inputs": [
                    {
                      "count": 1,
                      "ingredient": {
                        "item": "ae2:astral_processor"
                      }
                    }
                  ],
                  "required_fluid": [
                    {
                      "amount": 1000,
                      "id": "astralsorcery:liquid_starlight"
                    },
                    {
                      "amount": 1000,
                      "id": "astralsorcery:liquid_starlight"
                    }
                  ],
                  "required_lumen": [
                    {
                      "lumen": "astralsorcery:vicio",
                      "amount": 200
                    }
                  ],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("me_celestial_gateway_change_color", """
                {"type": "ae2:me_celestial_gateway_change_color", "category": "misc"}
                """);
        writer.add("me_chalice", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "A": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:gems/aquamarine"
                        }
                      },
                      "G": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:nuggets/gold"
                        }
                      },
                      "M": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_runed"
                        }
                      },
                      "R": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:chalice"
                        }
                      },
                      "S": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:sooty_marble_raw"
                        }
                      },
                      "I": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:interface"
                        }
                      },
                      "F": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:fluix_block"
                        }
                      }
                    },
                    "pattern": [
                      " I ",
                      " R ",
                      "GSG"
                    ],
                    "relay_pattern": [
                      "     ",
                      "     ",
                      "     ",
                      " MFM ",
                      "GGGGG"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:me_chalice",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("me_lumen_alchemy_array", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "A": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:gems/aquamarine"
                        }
                      },
                      "C": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_chiseled"
                        }
                      },
                      "G": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:nuggets/gold"
                        }
                      },
                      "L": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:lumen_processor"
                        }
                      },
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_pillar"
                        }
                      },
                      "S": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:sooty_marble_raw"
                        }
                      },
                      "X": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:lumen_alchemy_array"
                        }
                      },
                      "I": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:interface"
                        }
                      }
                    },
                    "pattern": [
                      "G G",
                      "LXL",
                      "GGG"
                    ],
                    "relay_pattern": [
                      "A   A",
                      "P   P",
                      "P   P",
                      "PGIGP",
                      "CSSSC"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:me_lumen_alchemy_array",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [
                    {
                      "count": 1,
                      "ingredient": {
                        "tag": "c:gems/aquamarine"
                      }
                    },
                    {
                      "count": 1,
                      "ingredient": {
                        "tag": "c:gems/aquamarine"
                      }
                    }
                  ],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("me_lumen_array", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "A": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:gems/aquamarine"
                        }
                      },
                      "C": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_chiseled"
                        }
                      },
                      "G": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:nuggets/gold"
                        }
                      },
                      "L": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:lumen_processor"
                        }
                      },
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_pillar"
                        }
                      },
                      "S": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:sooty_marble_raw"
                        }
                      },
                      "X": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:lumen_array"
                        }
                      },
                      "I": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:interface"
                        }
                      }
                    },
                    "pattern": [
                      "G G",
                      "LXL",
                      "GGG"
                    ],
                    "relay_pattern": [
                      "A   A",
                      "P   P",
                      "P   P",
                      "PGIGP",
                      "CSSSC"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:me_lumen_array",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [
                    {
                      "count": 1,
                      "ingredient": {
                        "tag": "c:gems/aquamarine"
                      }
                    },
                    {
                      "count": 1,
                      "ingredient": {
                        "tag": "c:gems/aquamarine"
                      }
                    }
                  ],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("me_lumen_crystal_collector", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "category": "misc",
                  "ingredients": [
                    { "item": "ae2:annihilation_plane" },
                    { "item": "ae2:lumen_processor" },
                    { "type": "ae2:lumen_crystal" }
                  ],
                  "result": { "id": "ae2:me_lumen_crystal_collector", "count": 1 }
                }
                """);
        writer.add("me_lumen_crystallizer", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:lumen_processor"
                        }
                      },
                      "M": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:lumen_crystallizer"
                        }
                      },
                      "I": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:interface"
                        }
                      },
                      "F": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:fluix_crystal"
                        }
                      },
                      "R": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_runed"
                        }
                      }
                    },
                    "pattern": [
                      " P ",
                      "IMI",
                      "FRF"
                    ],
                    "relay_pattern": [
                      "     ",
                      "     ",
                      "     ",
                      "     ",
                      "     "
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:me_lumen_crystallizer",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("me_lumen_filament", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "E": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:infused_wood_enriched"
                        }
                      },
                      "G": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:nuggets/gold"
                        }
                      },
                      "I": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:fluix_block"
                        }
                      },
                      "L": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:lumen_filament"
                        }
                      },
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:lumen_processor"
                        }
                      }
                    },
                    "pattern": [
                      " P ",
                      " L ",
                      "GGG"
                    ],
                    "relay_pattern": [
                      "     ",
                      "     ",
                      "     ",
                      " GEG ",
                      "GEIEG"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:me_lumen_filament",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("me_resonating_wand", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "ingredients": [
                    { "item": "ae2:entropy_manipulator" },
                    { "item": "astralsorcery:wand" },
                    { "item": "ae2:wireless_receiver" },
                    { "item": "ae2:engineering_processor" }
                  ],
                  "result": { "id": "ae2:me_resonating_wand", "count": 1 }
                }
                """);
        writer.add("me_starlight_infuser", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:astral_processor"
                        }
                      },
                      "M": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:infuser"
                        }
                      },
                      "I": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:interface"
                        }
                      },
                      "F": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:fluix_crystal"
                        }
                      },
                      "R": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_runed"
                        }
                      }
                    },
                    "pattern": [
                      " P ",
                      "IMI",
                      "FRF"
                    ],
                    "relay_pattern": [
                      "     ",
                      "     ",
                      "     ",
                      "     ",
                      "     "
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:me_starlight_infuser",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("me_tree_beacon", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:astral_processor"
                        }
                      },
                      "M": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:tree_beacon"
                        }
                      },
                      "I": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:interface"
                        }
                      },
                      "F": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:fluix_crystal"
                        }
                      },
                      "R": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_runed"
                        }
                      }
                    },
                    "pattern": [
                      " P ",
                      "IMI",
                      "FRF"
                    ],
                    "relay_pattern": [
                      "     ",
                      "     ",
                      "     ",
                      "     ",
                      "     "
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:me_tree_beacon",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("non_empty_annihilation_plane", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "category": "misc",
                  "ingredients": [
                    { "item": "ae2:annihilation_plane" },
                    { "item": "ae2:logic_processor" },
                    { "item": "ae2:annihilation_core" },
                    { "item": "ae2:calculation_processor" }
                  ],
                  "result": { "id": "ae2:non_empty_annihilation_plane", "count": 1 }
                }
                """);
        writer.add("starlight_acceleration_card", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "category": "misc",
                  "ingredients": [
                    { "item": "ae2:advanced_card" },
                    {
                      "type": "neoforge:components",
                      "items": [
                        "astralsorcery:attuned_rock_crystal",
                        "astralsorcery:attuned_celestial_crystal"
                      ],
                      "components": {
                        "astralsorcery:attuned_constellation": {
                          "constellation": "astralsorcery:horologium"
                        }
                      }
                    }
                  ],
                  "result": { "id": "ae2:starlight_acceleration_card" }
                }
                """);
        writer.add("starlight_p2p_tunnel", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "category": "misc",
                  "ingredients": [
                    { "item": "ae2:me_p2p_tunnel" },
                    { "item": "astralsorcery:lens" }
                  ],
                  "result": { "id": "ae2:starlight_p2p_tunnel", "count": 1 }
                }
                """);
        writer.add("starlight_transmutation_chamber", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "P": {
                        "ingredient": {
                          "item": "ae2:astral_processor"
                        },
                        "type": "item"
                      },
                      "Q": {
                        "ingredient": {
                          "item": "ae2:quartz_glass"
                        },
                        "type": "item"
                      },
                      "A": {
                        "ingredient": {
                          "item": "ae2:molecular_assembler"
                        },
                        "type": "item"
                      },
                      "M": {
                        "ingredient": {
                          "item": "astralsorcery:marble_runed"
                        },
                        "type": "item"
                      },
                      "L": {
                        "ingredient": {
                          "item": "astralsorcery:glass_lens"
                        },
                        "type": "item"
                      },
                      "G": {
                        "ingredient": {
                          "tag": "c:ingots/gold"
                        },
                        "type": "item"
                      }
                    },
                    "pattern": [
                      "MLM",
                      "PAP",
                      "MGM"
                    ],
                    "relay_pattern": [
                      "     ",
                      "  Q  ",
                      " Q Q ",
                      "  Q  ",
                      "     "
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "count": 1,
                      "id": "ae2:starlight_transmutation_chamber"
                    }
                  ],
                  "required_additional_inputs": [],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
    }

    private static void storage(Writer writer) {
        writer.add("lumen_cell_housing", """
                {
                  "type": "minecraft:crafting_shaped",
                  "category": "misc",
                  "pattern": ["aba", "b b", "cdc"],
                  "key": {
                    "a": { "item": "ae2:quartz_glass" },
                    "b": { "item": "astralsorcery:stardust" },
                    "c": { "tag": "c:ingots/iron" },
                    "d": { "item": "astralsorcery:starmetal_ingot" }
                  },
                  "result": { "id": "ae2:lumen_cell_housing", "count": 1 }
                }
                """);
        writer.add("lumen_storage_cell_16k", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "category": "misc",
                  "ingredients": [
                    { "item": "ae2:lumen_storage_component_16k" },
                    { "item": "ae2:lumen_cell_housing" }
                  ],
                  "result": { "id": "ae2:lumen_storage_cell_16k", "count": 1 }
                }
                """);
        writer.add("lumen_storage_cell_16k_disassembly", """
                {
                  "type": "ae2:storage_cell_disassembly",
                  "cell": "ae2:lumen_storage_cell_16k",
                  "cell_disassembly_items": [
                    { "id": "ae2:lumen_cell_housing", "count": 1 },
                    { "id": "ae2:lumen_storage_component_16k", "count": 1 }
                  ]
                }
                """);
        writer.add("lumen_storage_cell_1k", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "category": "misc",
                  "ingredients": [
                    { "item": "ae2:lumen_storage_component_1k" },
                    { "item": "ae2:lumen_cell_housing" }
                  ],
                  "result": { "id": "ae2:lumen_storage_cell_1k", "count": 1 }
                }
                """);
        writer.add("lumen_storage_cell_256k", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "category": "misc",
                  "ingredients": [
                    { "item": "ae2:lumen_storage_component_256k" },
                    { "item": "ae2:lumen_cell_housing" }
                  ],
                  "result": { "id": "ae2:lumen_storage_cell_256k", "count": 1 }
                }
                """);
        writer.add("lumen_storage_cell_256k_artifact_enhance", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input",
                    "astralsorcery:default_central_beam"
                  ],
                  "grid": {
                    "key": {
                      "E": {
                        "type": "item",
                        "ingredient": {
                          "type": "ae2:upgradeable_lumen_cell"
                        }
                      },
                      "R": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:resonating_gem"
                        }
                      },
                      "S": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:stardust"
                        }
                      }
                    },
                    "pattern": [
                      "   ",
                      " E ",
                      "   "
                    ],
                    "relay_pattern": [
                      "  S  ",
                      "R   R",
                      "S   S",
                      "     ",
                      "  S  "
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [
                    {
                      "type": "astralsorcery:replace_with_input",
                      "input_slot": 4,
                      "slot_type": "altar_grid"
                    },
                    {
                      "type": "ae2:enhance_lumen_cell"
                    },
                    {
                      "type": "astralsorcery:set_data_component",
                      "component_type": "minecraft:rarity",
                      "value": "astralsorcery:artifact"
                    },
                    {
                      "type": "astralsorcery:set_flag",
                      "flag": "is_artifact_enhanced"
                    }
                  ],
                  "outputs": [
                    {
                      "count": 1,
                      "id": "ae2:lumen_storage_cell_256k",
                      "components": {
                        "ae2:lumen_cell_enhancement": 1,
                        "minecraft:rarity": "astralsorcery:artifact"
                      }
                    }
                  ],
                  "required_additional_inputs": [
                    {
                      "count": 1,
                      "ingredient": {
                        "item": "astralsorcery:artifact_shard"
                      }
                    }
                  ],
                  "required_fluid": [
                    {
                      "amount": 1000,
                      "id": "astralsorcery:liquid_starlight"
                    },
                    {
                      "amount": 1000,
                      "id": "astralsorcery:liquid_starlight"
                    }
                  ],
                  "required_lumen": [
                    {
                      "amount": 200,
                      "lumen": "astralsorcery:prismatic"
                    }
                  ],
                  "required_starlight": [],
                  "required_type": "radiance"
                }
                """);
        writer.add("lumen_storage_cell_256k_disassembly", """
                {
                  "type": "ae2:storage_cell_disassembly",
                  "cell": "ae2:lumen_storage_cell_256k",
                  "cell_disassembly_items": [
                    { "id": "ae2:lumen_cell_housing", "count": 1 },
                    { "id": "ae2:lumen_storage_component_256k", "count": 1 }
                  ]
                }
                """);
        writer.add("lumen_storage_cell_4k", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "category": "misc",
                  "ingredients": [
                    { "item": "ae2:lumen_storage_component_4k" },
                    { "item": "ae2:lumen_cell_housing" }
                  ],
                  "result": { "id": "ae2:lumen_storage_cell_4k", "count": 1 }
                }
                """);
        writer.add("lumen_storage_cell_4k_disassembly", """
                {
                  "type": "ae2:storage_cell_disassembly",
                  "cell": "ae2:lumen_storage_cell_4k",
                  "cell_disassembly_items": [
                    { "id": "ae2:lumen_cell_housing", "count": 1 },
                    { "id": "ae2:lumen_storage_component_4k", "count": 1 }
                  ]
                }
                """);
        writer.add("lumen_storage_cell_64k", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "category": "misc",
                  "ingredients": [
                    { "item": "ae2:lumen_storage_component_64k" },
                    { "item": "ae2:lumen_cell_housing" }
                  ],
                  "result": { "id": "ae2:lumen_storage_cell_64k", "count": 1 }
                }
                """);
        writer.add("lumen_storage_cell_64k_disassembly", """
                {
                  "type": "ae2:storage_cell_disassembly",
                  "cell": "ae2:lumen_storage_cell_64k",
                  "cell_disassembly_items": [
                    { "id": "ae2:lumen_cell_housing", "count": 1 },
                    { "id": "ae2:lumen_storage_component_64k", "count": 1 }
                  ]
                }
                """);
        writer.add("lumen_storage_cell_disassembly", """
                {
                  "type": "ae2:storage_cell_disassembly",
                  "cell": "ae2:lumen_storage_cell_1k",
                  "cell_disassembly_items": [
                    { "id": "ae2:lumen_cell_housing", "count": 1 },
                    { "id": "ae2:lumen_storage_component_1k", "count": 1 }
                  ]
                }
                """);
        writer.add("lumen_storage_component_16k", """
                {
                  "type": "minecraft:crafting_shaped",
                  "category": "misc",
                  "key": {
                    "a": {
                      "item": "astralsorcery:stardust"
                    },
                    "b": {
                      "item": "ae2:calculation_processor"
                    },
                    "c": {
                      "item": "ae2:lumen_storage_component_4k"
                    },
                    "d": {
                      "item": "astralsorcery:glass_lens"
                    }
                  },
                  "pattern": [
                    "aba",
                    "cdc",
                    "aca"
                  ],
                  "result": {
                    "count": 1,
                    "id": "ae2:lumen_storage_component_16k"
                  }
                }
                """);
        writer.add("lumen_storage_component_1k", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input",
                    "astralsorcery:default_central_beam"
                  ],
                  "grid": {
                    "key": {
                      "A": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:gems/aquamarine"
                        }
                      },
                      "C": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_chiseled"
                        }
                      },
                      "G": {
                        "type": "item",
                        "ingredient": {
                          "tag": "c:nuggets/gold"
                        }
                      },
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:marble_pillar"
                        }
                      },
                      "S": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:sooty_marble_raw"
                        }
                      },
                      "F": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:formation_core"
                        }
                      },
                      "D": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:annihilation_core"
                        }
                      },
                      "K": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:lumen_processor"
                        }
                      }
                    },
                    "pattern": [
                      "G G",
                      "FKD",
                      "GGG"
                    ],
                    "relay_pattern": [
                      "A   A",
                      "P   P",
                      "P   P",
                      "PG GP",
                      "CSSSC"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:lumen_storage_component_1k",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [
                    {
                      "count": 1,
                      "ingredient": {
                        "tag": "c:gems/aquamarine"
                      }
                    },
                    {
                      "count": 1,
                      "ingredient": {
                        "tag": "c:gems/aquamarine"
                      }
                    }
                  ],
                  "required_fluid": [],
                  "required_lumen": [],
                  "required_starlight": [],
                  "required_type": "resonance"
                }
                """);
        writer.add("lumen_storage_component_1k_from_astral_processor", """
                {
                  "type": "minecraft:crafting_shaped",
                  "category": "misc",
                  "pattern": [
                    "RQR",
                    "QPQ",
                    "RQR"
                  ],
                  "key": {
                    "R": {
                      "tag": "c:dusts/redstone"
                    },
                    "Q": {
                      "tag": "ae2:all_certus_quartz"
                    },
                    "P": {
                      "item": "ae2:astral_processor"
                    }
                  },
                  "result": {
                    "id": "ae2:lumen_storage_component_1k",
                    "count": 1
                  }
                }
                """);
        writer.add("lumen_storage_component_256k", """
                {
                  "type": "minecraft:crafting_shaped",
                  "category": "misc",
                  "key": {
                    "a": {
                      "item": "astralsorcery:stardust"
                    },
                    "b": {
                      "item": "ae2:calculation_processor"
                    },
                    "c": {
                      "item": "ae2:lumen_storage_component_64k"
                    },
                    "d": {
                      "item": "astralsorcery:glass_lens"
                    }
                  },
                  "pattern": [
                    "aba",
                    "cdc",
                    "aca"
                  ],
                  "result": {
                    "count": 1,
                    "id": "ae2:lumen_storage_component_256k"
                  }
                }
                """);
        writer.add("lumen_storage_component_4k", """
                {
                  "type": "minecraft:crafting_shaped",
                  "category": "misc",
                  "key": {
                    "a": {
                      "item": "astralsorcery:stardust"
                    },
                    "b": {
                      "item": "ae2:calculation_processor"
                    },
                    "c": {
                      "item": "ae2:lumen_storage_component_1k"
                    },
                    "d": {
                      "item": "astralsorcery:glass_lens"
                    }
                  },
                  "pattern": [
                    "aba",
                    "cdc",
                    "aca"
                  ],
                  "result": {
                    "count": 1,
                    "id": "ae2:lumen_storage_component_4k"
                  }
                }
                """);
        writer.add("lumen_storage_component_64k", """
                {
                  "type": "minecraft:crafting_shaped",
                  "category": "misc",
                  "key": {
                    "a": {
                      "item": "astralsorcery:stardust"
                    },
                    "b": {
                      "item": "ae2:calculation_processor"
                    },
                    "c": {
                      "item": "ae2:lumen_storage_component_16k"
                    },
                    "d": {
                      "item": "astralsorcery:glass_lens"
                    }
                  },
                  "pattern": [
                    "aba",
                    "cdc",
                    "aca"
                  ],
                  "result": {
                    "count": 1,
                    "id": "ae2:lumen_storage_component_64k"
                  }
                }
                """);
    }

    private static void materials(Writer writer) {
        writer.add("astral_fluix_block", """
                {
                  "type": "minecraft:crafting_shaped",
                  "category": "building",
                  "pattern": ["CCC", "CCC", "CCC"],
                  "key": {
                    "C": { "item": "ae2:astral_fluix_crystal" }
                  },
                  "result": { "id": "ae2:astral_fluix_block", "count": 1 }
                }
                """);
        writer.add("compat/extendedae/assembler/astral_processor", """
                {
                  "neoforge:conditions": [
                    {
                      "type": "neoforge:mod_loaded",
                      "modid": "extendedae"
                    }
                  ],
                  "type": "extendedae:crystal_assembler",
                  "input_items": [
                    {
                      "amount": 4,
                      "ingredient": {
                        "item": "ae2:printed_astral_processor"
                      }
                    },
                    {
                      "amount": 4,
                      "ingredient": {
                        "item": "ae2:printed_silicon"
                      }
                    },
                    {
                      "amount": 4,
                      "ingredient": {
                        "tag": "c:dusts/redstone"
                      }
                    }
                  ],
                  "output": {
                    "count": 4,
                    "id": "ae2:astral_processor"
                  }
                }
                """, "extendedae");
        writer.add("compat/extendedae/assembler/lumen_processor", """
                {
                  "neoforge:conditions": [
                    {
                      "type": "neoforge:mod_loaded",
                      "modid": "extendedae"
                    }
                  ],
                  "type": "extendedae:crystal_assembler",
                  "input_items": [
                    {
                      "amount": 4,
                      "ingredient": {
                        "item": "ae2:printed_lumen_processor"
                      }
                    },
                    {
                      "amount": 4,
                      "ingredient": {
                        "item": "ae2:printed_silicon"
                      }
                    },
                    {
                      "amount": 4,
                      "ingredient": {
                        "tag": "c:dusts/redstone"
                      }
                    }
                  ],
                  "output": {
                    "count": 4,
                    "id": "ae2:lumen_processor"
                  }
                }
                """, "extendedae");
        writer.add("compat/extendedae/cutter/astral_processor", """
                {
                  "neoforge:conditions": [
                    {
                      "type": "neoforge:mod_loaded",
                      "modid": "extendedae"
                    }
                  ],
                  "type": "extendedae:circuit_cutter",
                  "input": {
                    "ingredient": {
                      "item": "ae2:astral_fluix_block"
                    }
                  },
                  "output": {
                    "count": 9,
                    "id": "ae2:printed_astral_processor"
                  }
                }
                """, "extendedae");
        writer.add("compat/extendedae/cutter/lumen_processor", """
                {
                  "neoforge:conditions": [
                    {
                      "type": "neoforge:mod_loaded",
                      "modid": "extendedae"
                    }
                  ],
                  "type": "extendedae:circuit_cutter",
                  "input": {
                    "ingredient": {
                      "item": "ae2:lumen_crystal_block"
                    }
                  },
                  "output": {
                    "count": 9,
                    "id": "ae2:printed_lumen_processor"
                  }
                }
                """, "extendedae");
        writer.add("constellation_core", """
                {
                  "type": "astralsorcery:altar_crafting",
                  "base_focus_shatter_chance": 0.0,
                  "duration": 100,
                  "effects": [
                    "astralsorcery:default_central_beam",
                    "astralsorcery:default_altar_sparkle",
                    "astralsorcery:default_lumen_input",
                    "astralsorcery:default_relay_input"
                  ],
                  "grid": {
                    "key": {
                      "P": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:illumination_powder"
                        }
                      },
                      "A": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:astral_processor"
                        }
                      },
                      "R": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:resonating_gem"
                        }
                      },
                      "F": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:stellar_filament"
                        }
                      },
                      "S": {
                        "type": "item",
                        "ingredient": {
                          "item": "astralsorcery:stardust"
                        }
                      },
                      "X": {
                        "type": "item",
                        "ingredient": {
                          "item": "ae2:astral_fluix_crystal"
                        }
                      },
                      "a": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:aevitas"
                            }
                          }
                        }
                      },
                      "b": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:armara"
                            }
                          }
                        }
                      },
                      "c": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:discidia"
                            }
                          }
                        }
                      },
                      "d": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:evorsio"
                            }
                          }
                        }
                      },
                      "e": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:vicio"
                            }
                          }
                        }
                      },
                      "f": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:lucerna"
                            }
                          }
                        }
                      },
                      "g": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:mineralis"
                            }
                          }
                        }
                      },
                      "h": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:horologium"
                            }
                          }
                        }
                      },
                      "i": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:octans"
                            }
                          }
                        }
                      },
                      "j": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:bootes"
                            }
                          }
                        }
                      },
                      "k": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:fornax"
                            }
                          }
                        }
                      },
                      "l": {
                        "type": "item",
                        "ingredient": {
                          "type": "neoforge:components",
                          "items": [
                            "astralsorcery:attuned_rock_crystal",
                            "astralsorcery:attuned_celestial_crystal"
                          ],
                          "components": {
                            "astralsorcery:attuned_constellation": {
                              "constellation": "astralsorcery:pelotrio"
                            }
                          }
                        }
                      }
                    },
                    "pattern": [
                      "FFF",
                      "SXS",
                      "FFF"
                    ],
                    "relay_pattern": [
                      "abPcd",
                      "eARAf",
                      "PR RP",
                      "gARAh",
                      "ijPkl"
                    ]
                  },
                  "may_chain": false,
                  "only_night": true,
                  "output_modifiers": [],
                  "outputs": [
                    {
                      "id": "ae2:constellation_core",
                      "count": 1
                    }
                  ],
                  "required_additional_inputs": [
                    {
                      "ingredient": {
                        "item": "astralsorcery:stardust"
                      },
                      "count": 1
                    },
                    {
                      "ingredient": {
                        "item": "astralsorcery:stardust"
                      },
                      "count": 1
                    }
                  ],
                  "required_fluid": [
                    {
                      "id": "astralsorcery:liquid_starlight",
                      "amount": 1000
                    },
                    {
                      "id": "astralsorcery:liquid_starlight",
                      "amount": 1000
                    }
                  ],
                  "required_lumen": [
                    {
                      "lumen": "astralsorcery:aion",
                      "amount": 600
                    }
                  ],
                  "required_starlight": [],
                  "required_type": "radiance"
                }
                """);
        writer.add("focal_transmutation/starlight_mysterious_cube", """
                {
                  "type": "astralsorcery:focal_transmutation",
                  "color": -8599297,
                  "duration": 400,
                  "input_display_stacks": [
                    {
                      "item": "ae2:mysterious_cube"
                    },
                    {
                      "item": "ae2:not_so_mysterious_cube"
                    }
                  ],
                  "input_predicates": [
                    {
                      "type": "minecraft:matching_blocks",
                      "blocks": [
                        "ae2:mysterious_cube",
                        "ae2:not_so_mysterious_cube"
                      ]
                    }
                  ],
                  "output_states": [
                    {
                      "weight": 1,
                      "data": {
                        "Name": "ae2:starlight_mysterious_cube"
                      }
                    }
                  ],
                  "requires_focused_starlight": false
                }
                """);
        writer.add("inscriber/astral_processor", """
                {
                  "type": "ae2:inscriber",
                  "ingredients": {
                    "middle": {
                      "item": "minecraft:redstone"
                    },
                    "bottom": {
                      "item": "ae2:printed_silicon"
                    },
                    "top": {
                      "item": "ae2:printed_astral_processor"
                    }
                  },
                  "mode": "press",
                  "result": {
                    "count": 1,
                    "id": "ae2:astral_processor"
                  }
                }
                """);
        writer.add("inscriber/lumen_processor", """
                {
                  "type": "ae2:inscriber",
                  "ingredients": {
                    "top": { "item": "ae2:printed_lumen_processor" },
                    "middle": { "item": "minecraft:redstone" },
                    "bottom": { "item": "ae2:printed_silicon" }
                  },
                  "mode": "press",
                  "result": { "id": "ae2:lumen_processor", "count": 1 }
                }
                """);
        writer.add("inscriber/lumen_processor_print", """
                {
                  "type": "ae2:inscriber",
                  "ingredients": {
                    "middle": { "type": "ae2:lumen_crystal" },
                    "top": { "item": "ae2:lumen_processor_press" }
                  },
                  "mode": "inscribe",
                  "result": { "id": "ae2:printed_lumen_processor", "count": 1 }
                }
                """);
        writer.add("liquid_starlight/form_astral_fluix_cluster", """
                {
                  "type": "astralsorcery:liquid_starlight",
                  "color": -6312705,
                  "consumes_inputs": false,
                  "consumes_liquid": false,
                  "duration": 80,
                  "random_additional_duration": 40,
                  "input": { "count": 1, "ingredient": { "item": "astralsorcery:stardust" } },
                  "other_inputs": [
                    { "count": 1, "ingredient": { "item": "ae2:singularity" } },
                    { "count": 1, "ingredient": { "item": "ae2:fluix_crystal" } }
                  ],
                  "output_modifiers": [ { "type": "ae2:form_astral_fluix_cluster" } ]
                }
                """);
        writer.add("liquid_starlight/grow_astral_fluix_crystal", """
                {
                  "type": "astralsorcery:liquid_starlight",
                  "color": -4810001,
                  "consumes_inputs": false,
                  "consumes_liquid": true,
                  "duration": 80,
                  "input": {
                    "count": 1,
                    "ingredient": {
                      "item": "ae2:astral_fluix_crystal"
                    }
                  },
                  "other_inputs": [],
                  "output_modifiers": [
                    {
                      "type": "astralsorcery:grow_size"
                    }
                  ],
                  "random_additional_duration": 40
                }
                """);
        writer.add("liquid_starlight/merge_astral_fluix_crystals", """
                {
                  "type": "astralsorcery:liquid_starlight",
                  "color": -4810001,
                  "consumes_inputs": false,
                  "consumes_liquid": true,
                  "duration": 60,
                  "input": {
                    "count": 1,
                    "ingredient": {
                      "item": "ae2:astral_fluix_crystal"
                    }
                  },
                  "other_inputs": [
                    {
                      "count": 1,
                      "ingredient": {
                        "item": "ae2:astral_fluix_crystal"
                      }
                    }
                  ],
                  "output_modifiers": [
                    {
                      "type": "astralsorcery:merge_crystal"
                    }
                  ],
                  "random_additional_duration": 20
                }
                """);
        writer.add("lumen_crystal_block", """
                {
                  "type": "minecraft:crafting_shaped",
                  "category": "building",
                  "pattern": ["CCC", "CCC", "CCC"],
                  "key": {
                    "C": { "type": "ae2:lumen_crystal" }
                  },
                  "result": { "id": "ae2:lumen_crystal_block", "count": 1 }
                }
                """);
    }

    @FunctionalInterface
    private interface Writer {
        void add(String name, String json, String... requiredMods);
    }

    @Override
    public String getName() {
        return "Astral Sorcery recipes";
    }
}
