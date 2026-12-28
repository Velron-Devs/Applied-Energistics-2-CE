/*
 * Ported from AE2 Additional Solutions (MIT License, Copyright (c) 2026 Velron-Devs).
 */

package appeng.items.storage.infinity;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;

import appeng.core.AppEng;

/**
 * One infinity cell.
 *
 * @param name        short name, the item is {@code infinity_<name>_cell}
 * @param content     id of the item or fluid the cell supplies
 * @param fluid       whether the content is a fluid
 * @param component   size suffix of the storage component its recipe needs, i.e. {@code 4k} or {@code 1m}
 * @param requiredMod mod providing the content, without which the cell does not exist
 */
public record InfinityCellType(String name, ResourceLocation content, boolean fluid, String component,
        @Nullable String requiredMod) {

    public static final List<InfinityCellType> ALL = create();

    public String id() {
        return "infinity_" + name + "_cell";
    }

    /**
     * @return The item used as an ingredient of the recipe.
     */
    public ResourceLocation ingredient() {
        return fluid ? content.withSuffix("_bucket") : content;
    }

    public ResourceLocation componentId() {
        return AppEng.makeId("cell_component_" + component);
    }

    private static List<InfinityCellType> create() {
        var types = new ArrayList<InfinityCellType>();

        add(types, "1k", "cobblestone", "dirt", "netherrack");
        add(types, "4k", "stone", "andesite", "diorite", "granite", "tuff", "cobbled_deepslate", "gravel", "sand");
        add(types, "16k", "red_sand", "clay", "basalt", "blackstone", "end_stone");
        types.add(fluid("water", "16k"));
        add(types, "64k", "calcite", "soul_sand");
        types.add(vanilla("moss", "moss_block", "64k"));
        for (var color : new String[] { "white", "light_gray", "gray", "black", "brown", "red", "orange", "yellow",
                "lime", "green", "cyan", "light_blue", "purple", "magenta", "pink" }) {
            types.add(vanilla(color, color + "_dye", "64k"));
        }
        types.add(fluid("lava", "256k"));
        types.add(new InfinityCellType("sky_stone", AppEng.makeId("sky_stone_block"), false, "256k", null));
        // Lapis lazuli is mined, unlike the sources of the other dyes
        types.add(vanilla("blue", "blue_dye", "1m"));
        add(types, "1m", "obsidian");
        types.add(modded("kivi", "xycraft_world", "kivi", "4m"));
        types.add(modded("ancient_stone", "allthemodium", "ancient_stone", "16m"));

        return List.copyOf(types);
    }

    private static void add(List<InfinityCellType> types, String component, String... names) {
        for (var name : names) {
            types.add(vanilla(name, name, component));
        }
    }

    private static InfinityCellType vanilla(String name, String path, String component) {
        return new InfinityCellType(name, ResourceLocation.withDefaultNamespace(path), false, component, null);
    }

    private static InfinityCellType fluid(String name, String component) {
        return new InfinityCellType(name, ResourceLocation.withDefaultNamespace(name), true, component, null);
    }

    private static InfinityCellType modded(String name, String modId, String path, String component) {
        return new InfinityCellType(name, ResourceLocation.fromNamespaceAndPath(modId, path), false, component, modId);
    }
}
