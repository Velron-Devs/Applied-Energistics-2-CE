/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2013 - 2014, AlgorithmX2, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.core;

import net.minecraft.world.item.ItemStackLinkedSet;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.regex.Pattern;
import java.util.Map;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import appeng.api.ids.AECreativeTabIds;
import appeng.block.AEBaseBlock;
import appeng.block.AEBaseBlockItem;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.ItemDefinition;
import appeng.core.localization.GuiText;
import appeng.items.AEBaseItem;

public final class MainCreativeTab {

    private static final Multimap<ResourceKey<CreativeModeTab>, ItemDefinition<?>> externalItemDefs = HashMultimap
            .create();
    private static final List<ItemDefinition<?>> itemDefs = new ArrayList<>();

    public static void init(Registry<CreativeModeTab> registry) {
        var tab = CreativeModeTab.builder()
                .title(GuiText.CreativeTab.text())
                .icon(() -> AEBlocks.CONTROLLER.stack(1))
                .displayItems(MainCreativeTab::buildDisplayItems)
                .build();
        Registry.register(registry, AECreativeTabIds.MAIN, tab);
    }

    public static void initExternal(BuildCreativeModeTabContentsEvent contents) {
        for (var itemDefinition : externalItemDefs.get(contents.getTabKey())) {
            contents.accept(itemDefinition);
        }
    }

    public static void add(ItemDefinition<?> itemDef) {
        itemDefs.add(itemDef);
    }

    public static void addExternal(ResourceKey<CreativeModeTab> tab, ItemDefinition<?> itemDef) {
        externalItemDefs.put(tab, itemDef);
    }

    private static final List<CreativeModeTab.DisplayItemsGenerator> extraContents = new ArrayList<>();

    private static final List<String> CELL_KINDS = List.of("item", "fluid", "chemical", "energy", "xp", "source",
            "mana", "blood", "lumen", "soul", "spawner", "monster", "infinity");
    private static final Pattern SIZED_CELL = Pattern.compile(
            "(typeless_|portable_)?(item|fluid|chemical|energy|xp|source|mana|blood|lumen|soul|spawner|monster)_"
                    + "(?:storage_cell|cell|disk)_(\\d+)([kmbtq])");
    private static final Pattern CELL_PART = Pattern.compile(
            "(?:(item|fluid|chemical|energy|xp|source|mana|blood|lumen)_)?"
                    + "(?:(cell_housing)|(?:cell|storage)_component_(\\d+)([kmbtq]))");

    /**
     * Adds the items of an optional module to the main tab.
     */
    public static void addContents(CreativeModeTab.DisplayItemsGenerator contents) {
        extraContents.add(contents);
    }

    /**
     * Position of a storage cell or cell part within the block of cells, or -1 for any other item. Cells are grouped by
     * what they store: housing, components, cells, typeless cells and portable cells, each from small to large.
     */
    private static long cellOrder(ItemStack stack) {
        var path = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        if (path.equals("creative_storage_cell")) {
            return 0;
        }
        if (path.startsWith("infinity_") && path.endsWith("_cell")) {
            return cellOrder("infinity", 2, 0);
        }
        var cell = SIZED_CELL.matcher(path);
        if (cell.matches()) {
            var variant = cell.group(1) == null ? 2 : cell.group(1).equals("typeless_") ? 3 : 4;
            return cellOrder(cell.group(2), variant, size(cell.group(3), cell.group(4)));
        }
        var part = CELL_PART.matcher(path);
        if (part.matches()) {
            // Components without a kind are shared by all cells and come first
            if (part.group(2) != null) {
                return part.group(1) == null ? -1 : cellOrder(part.group(1), 0, 0);
            }
            var size = size(part.group(3), part.group(4));
            return part.group(1) == null ? 1 + size : cellOrder(part.group(1), 1, size);
        }
        return -1;
    }

    private static long cellOrder(String kind, int variant, long size) {
        return (CELL_KINDS.indexOf(kind) + 1) * 1_000_000L + variant * 100_000L + size;
    }

    private static long size(String number, String unit) {
        return "kmbtq".indexOf(unit) * 1000L + Integer.parseInt(number);
    }

    private static void buildDisplayItems(CreativeModeTab.ItemDisplayParameters itemDisplayParameters,
            CreativeModeTab.Output output) {
        var stacks = new ArrayList<Map.Entry<ItemStack, CreativeModeTab.TabVisibility>>();
        // The tab does not allow the same stack twice
        var seen = ItemStackLinkedSet.createTypeAndComponentsSet();
        CreativeModeTab.Output collector = (stack, visibility) -> {
            if (seen.add(stack)) {
                stacks.add(Map.entry(stack, visibility));
            }
        };

        collectItems(itemDisplayParameters, collector);
        for (var contents : extraContents) {
            contents.accept(itemDisplayParameters, collector);
        }

        // Move all cells into one block, where the first of them was
        var cells = new ArrayList<Map.Entry<ItemStack, CreativeModeTab.TabVisibility>>();
        var others = new ArrayList<Map.Entry<ItemStack, CreativeModeTab.TabVisibility>>();
        var cellStart = -1;
        for (var entry : stacks) {
            if (cellOrder(entry.getKey()) < 0) {
                others.add(entry);
            } else {
                if (cellStart < 0) {
                    cellStart = others.size();
                }
                cells.add(entry);
            }
        }
        cells.sort(Comparator.comparingLong(entry -> cellOrder(entry.getKey())));
        others.addAll(Math.max(cellStart, 0), cells);

        for (var entry : others) {
            output.accept(entry.getKey(), entry.getValue());
        }
    }

    private static void collectItems(CreativeModeTab.ItemDisplayParameters itemDisplayParameters,
            CreativeModeTab.Output output) {
        for (var itemDef : itemDefs) {
            var item = itemDef.asItem();

            // For block items, the block controls the creative tab
            if (item instanceof AEBaseBlockItem baseItem
                    && baseItem.getBlock() instanceof AEBaseBlock baseBlock) {
                baseBlock.addToMainCreativeTab(itemDisplayParameters, output);
            } else if (item instanceof AEBaseItem baseItem) {
                baseItem.addToMainCreativeTab(itemDisplayParameters, output);
            } else {
                output.accept(itemDef);
            }
        }
    }
}
