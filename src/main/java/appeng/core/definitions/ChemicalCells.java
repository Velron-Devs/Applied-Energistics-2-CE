package appeng.core.definitions;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import appeng.api.integrations.mekanism.ChemicalKeyType;
import appeng.api.integrations.mekanism.MekanismSupport;
import appeng.api.stacks.AEKeyType;
import appeng.core.AppEng;
import appeng.items.materials.MaterialItem;
import appeng.items.storage.BasicStorageCell;
import appeng.items.tools.powered.PortableCellItem;
import appeng.menu.me.common.MEStorageMenu;

/**
 * The storage cells for Mekanism chemicals, in the same sizes as the other cells. They only exist while Mekanism is
 * installed, except during data generation.
 */
public final class ChemicalCells {
    private static final int TYPES = 18;

    public record Cell(appeng.items.storage.StorageTier tier,
            ItemDefinition<BasicStorageCell> cell,
            ItemDefinition<BasicStorageCell> typelessCell,
            ItemDefinition<PortableCellItem> portableCell) {
    }

    @Nullable
    private static ItemDefinition<MaterialItem> housing;

    private static final List<Cell> CELLS = new ArrayList<>();

    private ChemicalCells() {
    }

    /** Null without Mekanism. */
    @Nullable
    public static ItemDefinition<MaterialItem> housing() {
        return housing;
    }

    /** Empty without Mekanism. */
    public static List<Cell> cells() {
        return CELLS;
    }

    public static void init() {
        if (!MekanismSupport.isAvailable()) {
            return;
        }

        // Data generation runs without Mekanism, the items then only need some key type
        var keyType = MekanismSupport.isModLoaded() ? ChemicalKeyType.TYPE : AEKeyType.fluids();

        housing = AEItems.item("ME Chemical Cell Housing", AppEng.makeId("chemical_cell_housing"), MaterialItem::new);

        for (var tier : ResourceCells.TIERS) {
            var name = tier.namePrefix();
            var size = tier.idSuffix();
            var kb = tier.kilobytes();
            var bytesPerType = tier.bytes() / 128;
            var drain = tier.idleDrain();

            ItemDefinition<BasicStorageCell> cell = AEItems.item(name + " ME Chemical Storage Cell",
                    AppEng.makeId("chemical_storage_cell_" + size),
                    p -> new BasicStorageCell(p.stacksTo(1), drain, kb, bytesPerType, TYPES, keyType));
            ItemDefinition<BasicStorageCell> typeless = AEItems.item(name + " ME Typeless Chemical Storage Cell",
                    AppEng.makeId("typeless_chemical_storage_cell_" + size),
                    p -> new BasicStorageCell(p.stacksTo(1), drain, kb, 0L, BasicStorageCell.UNLIMITED_TYPES,
                            keyType));
            ItemDefinition<PortableCellItem> portable = AEItems.item(name + " Portable Chemical Cell",
                    AppEng.makeId("portable_chemical_cell_" + size),
                    p -> new PortableCellItem(keyType, TYPES, MEStorageMenu.PORTABLE_CHEMICAL_CELL_TYPE, tier,
                            p.stacksTo(1), 0x80caff));

            CELLS.add(new Cell(tier, cell, typeless, portable));
        }
    }
}
