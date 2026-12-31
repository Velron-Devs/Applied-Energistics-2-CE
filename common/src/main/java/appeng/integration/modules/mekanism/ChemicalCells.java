package appeng.integration.modules.mekanism;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import net.minecraft.world.inventory.MenuType;

import appeng.api.client.StorageCellModels;
import appeng.api.features.HotkeyAction;
import appeng.api.implementations.menuobjects.IPortableTerminal;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.Upgrades;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ItemDefinition;
import appeng.core.definitions.ResourceCells;
import appeng.core.localization.GuiText;
import appeng.hotkeys.HotkeyActions;
import appeng.items.materials.MaterialItem;
import appeng.items.storage.BasicStorageCell;
import appeng.items.storage.StorageTier;
import appeng.items.tools.powered.PortableCellItem;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.me.common.MEStorageMenu;

/**
 * The storage cells for chemicals, which hold up to 18 of them like the ones for fluids. The typeless ones have no
 * limit. Without Mekanism there are none.
 */
public final class ChemicalCells {
    private static final int TYPES = 18;

    public record Cell(StorageTier tier, ItemDefinition<BasicStorageCell> cell,
            ItemDefinition<BasicStorageCell> typelessCell, ItemDefinition<PortableCellItem> portableCell) {
    }

    /** By unit. */
    private static Map<String, ItemDefinition<MaterialItem>> housings = Map.of();
    private static final List<Cell> CELLS = new ArrayList<>();

    private ChemicalCells() {
    }

    /** From small to large. */
    public static Collection<ItemDefinition<MaterialItem>> housings() {
        return housings.values();
    }

    public static ItemDefinition<MaterialItem> housing(StorageTier tier) {
        return housings.get(tier.unit());
    }

    public static List<Cell> cells() {
        return CELLS;
    }

    static void init() {
        // Data generation runs without Mekanism, the items then only need some key type
        var keyType = MekanismSupport.isModLoaded() ? ChemicalKeyType.TYPE : AEKeyType.fluids();

        housings = AEItems.cellHousings("ME Chemical Cell Housing", AppEng.makeId("chemical_cell_housing"));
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
                    p -> new PortableCellItem(keyType, TYPES, Menu.TYPE, tier, p.stacksTo(1), 0x80caff));
            CELLS.add(new Cell(tier, cell, typeless, portable));
        }
    }

    /**
     * Runs once all registries are filled.
     */
    static void setup() {
        for (var entry : CELLS) {
            var size = entry.tier().idSuffix();
            var model = AppEng.makeId("block/drive/cells/" + size + "_chemical_cell");
            StorageCellModels.registerModel(entry.cell(), model);
            StorageCellModels.registerModel(entry.typelessCell(), model);
            StorageCellModels.registerModel(entry.portableCell(), model);

            for (var cell : List.of(entry.cell(), entry.typelessCell(), entry.portableCell())) {
                var group = cell == entry.portableCell() ? GuiText.PortableCells : GuiText.StorageCells;
                Upgrades.add(AEItems.INVERTER_CARD, cell, 1, group.getTranslationKey());
                Upgrades.add(AEItems.EQUAL_DISTRIBUTION_CARD, cell, 1, group.getTranslationKey());
                Upgrades.add(AEItems.VOID_CARD, cell, 1, group.getTranslationKey());
            }
            Upgrades.add(AEItems.ENERGY_CARD, entry.portableCell(), 2, GuiText.PortableCells.getTranslationKey());
            Upgrades.add(AEItems.GREATER_ENERGY_CARD, entry.portableCell(), 2,
                    GuiText.PortableCells.getTranslationKey());
        }
    }

    static void registerHotkeys() {
        for (var entry : CELLS) {
            HotkeyActions.registerPortableCell(entry.portableCell(), HotkeyAction.PORTABLE_CHEMICAL_CELL);
        }
    }

    /** Apart, so that the menu is only registered if there are cells for it. */
    public static final class Menu {
        public static final MenuType<MEStorageMenu> TYPE = MenuTypeBuilder
                .<MEStorageMenu, IPortableTerminal>create(MEStorageMenu::new, IPortableTerminal.class)
                .build("portable_chemical_cell");

        private Menu() {
        }
    }
}
