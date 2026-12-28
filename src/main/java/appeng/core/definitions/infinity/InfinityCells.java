/*
 * Ported from AE2 Additional Solutions (MIT License, Copyright (c) 2026 Velron-Devs).
 */

package appeng.core.definitions.infinity;

import java.util.LinkedHashMap;
import java.util.Map;

import net.neoforged.fml.ModList;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

import appeng.api.client.StorageCellModels;
import appeng.api.storage.StorageCells;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ItemDefinition;
import appeng.items.storage.infinity.InfinityCellItem;
import appeng.items.storage.infinity.InfinityCellType;
import appeng.me.cells.infinity.InfinityCellHandler;

/**
 * The infinity cells. A cell whose mod is missing has no item, except during data generation.
 */
public final class InfinityCells {
    private static final Map<InfinityCellType, ItemDefinition<InfinityCellItem>> CELLS = new LinkedHashMap<>();

    private InfinityCells() {
    }

    public static Map<InfinityCellType, ItemDefinition<InfinityCellItem>> cells() {
        return CELLS;
    }

    public static void init() {
        for (var type : InfinityCellType.ALL) {
            if (type.requiredMod() == null || DatagenModLoader.isRunningDataGen()
                    || ModList.get().isLoaded(type.requiredMod())) {
                CELLS.put(type, AEItems.item(englishName(type), AppEng.makeId(type.id()),
                        properties -> new InfinityCellItem(type, properties.stacksTo(1))));
            }
        }
    }

    public static void initStorage() {
        StorageCells.addCellHandler(InfinityCellHandler.INSTANCE);
        CELLS.forEach((type, cell) -> StorageCellModels.registerModel(cell, AppEng.makeId(driveModel(type))));
    }

    /**
     * @return Path of the model showing this cell inside a drive.
     */
    public static String driveModel(InfinityCellType type) {
        return "block/drive/cells/" + type.id();
    }

    private static String englishName(InfinityCellType type) {
        var content = new StringBuilder();
        for (var word : type.name().split("_")) {
            content.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(' ');
        }
        return "ME Infinity " + content + "Cell";
    }
}
