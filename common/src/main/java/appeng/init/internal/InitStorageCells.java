/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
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

package appeng.init.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import net.minecraft.resources.ResourceLocation;

import appeng.api.client.StorageCellModels;
import appeng.api.storage.StorageCells;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.infinity.InfinityCells;
import appeng.items.storage.BulkCellItem;
import appeng.me.cells.BasicCellHandler;
import appeng.me.cells.CreativeCellHandler;

public final class InitStorageCells {

    private static final ResourceLocation MODEL_BASE = ResourceLocation.parse(
            "ae2:block/drive/drive_base");
    private static final ResourceLocation MODEL_CELL_EMPTY = ResourceLocation.parse(
            "ae2:block/drive/drive_cell_empty");
    private static final ResourceLocation MODEL_CELL_ITEMS_1K = ResourceLocation.parse(
            "ae2:block/drive/cells/1k_item_cell");
    private static final ResourceLocation MODEL_CELL_ITEMS_4K = ResourceLocation.parse(
            "ae2:block/drive/cells/4k_item_cell");
    private static final ResourceLocation MODEL_CELL_ITEMS_16K = ResourceLocation.parse(
            "ae2:block/drive/cells/16k_item_cell");
    private static final ResourceLocation MODEL_CELL_ITEMS_64K = ResourceLocation.parse(
            "ae2:block/drive/cells/64k_item_cell");
    private static final ResourceLocation MODEL_CELL_ITEMS_256K = ResourceLocation.parse(
            "ae2:block/drive/cells/256k_item_cell");
    private static final ResourceLocation MODEL_CELL_FLUIDS_1K = ResourceLocation.parse(
            "ae2:block/drive/cells/1k_fluid_cell");
    private static final ResourceLocation MODEL_CELL_FLUIDS_4K = ResourceLocation.parse(
            "ae2:block/drive/cells/4k_fluid_cell");
    private static final ResourceLocation MODEL_CELL_FLUIDS_16K = ResourceLocation.parse(
            "ae2:block/drive/cells/16k_fluid_cell");
    private static final ResourceLocation MODEL_CELL_FLUIDS_64K = ResourceLocation.parse(
            "ae2:block/drive/cells/64k_fluid_cell");
    private static final ResourceLocation MODEL_CELL_FLUIDS_256K = ResourceLocation.parse(
            "ae2:block/drive/cells/256k_fluid_cell");
    private static final ResourceLocation MODEL_CELL_CREATIVE = ResourceLocation.parse(
            "ae2:block/drive/cells/creative_cell");

    private static final ResourceLocation[] MODELS = { MODEL_BASE, MODEL_CELL_EMPTY,
            StorageCellModels.getDefaultModel(),
            MODEL_CELL_ITEMS_1K, MODEL_CELL_ITEMS_4K, MODEL_CELL_ITEMS_16K, MODEL_CELL_ITEMS_64K, MODEL_CELL_ITEMS_256K,
            MODEL_CELL_FLUIDS_1K, MODEL_CELL_FLUIDS_4K, MODEL_CELL_FLUIDS_16K, MODEL_CELL_FLUIDS_64K,
            MODEL_CELL_FLUIDS_256K, MODEL_CELL_CREATIVE };

    public static Collection<ResourceLocation> getModels() {
        return Arrays.asList(MODELS);
    }

    private InitStorageCells() {
    }

    public static void init() {
        StorageCells.addCellHandler(BasicCellHandler.INSTANCE);
        StorageCells.addCellHandler(CreativeCellHandler.INSTANCE);
        StorageCells.addCellHandler(BulkCellItem.HANDLER);
        InfinityCells.initStorage();

        StorageCellModels.registerModel(AEItems.ITEM_CELL_1K, MODEL_CELL_ITEMS_1K);
        StorageCellModels.registerModel(AEItems.ITEM_CELL_4K, MODEL_CELL_ITEMS_4K);
        StorageCellModels.registerModel(AEItems.ITEM_CELL_16K, MODEL_CELL_ITEMS_16K);
        StorageCellModels.registerModel(AEItems.ITEM_CELL_64K, MODEL_CELL_ITEMS_64K);
        StorageCellModels.registerModel(AEItems.ITEM_CELL_256K, MODEL_CELL_ITEMS_256K);
        StorageCellModels.registerModel(AEItems.FLUID_CELL_1K, MODEL_CELL_FLUIDS_1K);
        StorageCellModels.registerModel(AEItems.FLUID_CELL_4K, MODEL_CELL_FLUIDS_4K);
        StorageCellModels.registerModel(AEItems.FLUID_CELL_16K, MODEL_CELL_FLUIDS_16K);
        StorageCellModels.registerModel(AEItems.FLUID_CELL_64K, MODEL_CELL_FLUIDS_64K);
        StorageCellModels.registerModel(AEItems.FLUID_CELL_256K, MODEL_CELL_FLUIDS_256K);
        StorageCellModels.registerModel(AEItems.TYPELESS_ITEM_CELL_1K,
                AppEng.makeId("block/drive/cells/1k_typeless_item_cell"));
        StorageCellModels.registerModel(AEItems.TYPELESS_ITEM_CELL_4K,
                AppEng.makeId("block/drive/cells/4k_typeless_item_cell"));
        StorageCellModels.registerModel(AEItems.TYPELESS_ITEM_CELL_16K,
                AppEng.makeId("block/drive/cells/16k_typeless_item_cell"));
        StorageCellModels.registerModel(AEItems.TYPELESS_ITEM_CELL_64K,
                AppEng.makeId("block/drive/cells/64k_typeless_item_cell"));
        StorageCellModels.registerModel(AEItems.TYPELESS_ITEM_CELL_256K,
                AppEng.makeId("block/drive/cells/256k_typeless_item_cell"));
        StorageCellModels.registerModel(AEItems.TYPELESS_FLUID_CELL_1K,
                AppEng.makeId("block/drive/cells/1k_typeless_fluid_cell"));
        StorageCellModels.registerModel(AEItems.TYPELESS_FLUID_CELL_4K,
                AppEng.makeId("block/drive/cells/4k_typeless_fluid_cell"));
        StorageCellModels.registerModel(AEItems.TYPELESS_FLUID_CELL_16K,
                AppEng.makeId("block/drive/cells/16k_typeless_fluid_cell"));
        StorageCellModels.registerModel(AEItems.TYPELESS_FLUID_CELL_64K,
                AppEng.makeId("block/drive/cells/64k_typeless_fluid_cell"));
        StorageCellModels.registerModel(AEItems.TYPELESS_FLUID_CELL_256K,
                AppEng.makeId("block/drive/cells/256k_typeless_fluid_cell"));
        StorageCellModels.registerModel(AEItems.CREATIVE_CELL, MODEL_CELL_CREATIVE);
        StorageCellModels.registerModel(AEItems.BULK_ITEM_CELL, AppEng.makeId("block/drive/cells/bulk_item_cell"));

        for (var tier : AEItems.HIGH_TIERS) {
            var prefix = "block/drive/cells/" + tier.tier().idSuffix();
            StorageCellModels.registerModel(tier.typelessItemCell(), AppEng.makeId(prefix + "_typeless_item_cell"));
            StorageCellModels.registerModel(tier.typelessFluidCell(), AppEng.makeId(prefix + "_typeless_fluid_cell"));
            for (var cell : List.of(tier.itemCell(), tier.portableItemCell())) {
                StorageCellModels.registerModel(cell, AppEng.makeId(prefix + "_item_cell"));
            }
            for (var cell : List.of(tier.fluidCell(), tier.portableFluidCell())) {
                StorageCellModels.registerModel(cell, AppEng.makeId(prefix + "_fluid_cell"));
            }
        }

        StorageCellModels.registerModel(AEItems.PORTABLE_ITEM_CELL1K, MODEL_CELL_ITEMS_1K);
        StorageCellModels.registerModel(AEItems.PORTABLE_ITEM_CELL4K, MODEL_CELL_ITEMS_4K);
        StorageCellModels.registerModel(AEItems.PORTABLE_ITEM_CELL16K, MODEL_CELL_ITEMS_16K);
        StorageCellModels.registerModel(AEItems.PORTABLE_ITEM_CELL64K, MODEL_CELL_ITEMS_64K);
        StorageCellModels.registerModel(AEItems.PORTABLE_ITEM_CELL256K, MODEL_CELL_ITEMS_256K);
        StorageCellModels.registerModel(AEItems.PORTABLE_FLUID_CELL1K, MODEL_CELL_FLUIDS_1K);
        StorageCellModels.registerModel(AEItems.PORTABLE_FLUID_CELL4K, MODEL_CELL_FLUIDS_4K);
        StorageCellModels.registerModel(AEItems.PORTABLE_FLUID_CELL16K, MODEL_CELL_FLUIDS_16K);
        StorageCellModels.registerModel(AEItems.PORTABLE_FLUID_CELL64K, MODEL_CELL_FLUIDS_64K);
        StorageCellModels.registerModel(AEItems.PORTABLE_FLUID_CELL256K, MODEL_CELL_FLUIDS_256K);
    }

}
