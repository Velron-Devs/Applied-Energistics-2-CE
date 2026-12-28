package appeng.hotkeys;

import static appeng.api.features.HotkeyAction.PORTABLE_FLUID_CELL;
import static appeng.api.features.HotkeyAction.PORTABLE_ITEM_CELL;
import static appeng.api.features.HotkeyAction.WIRELESS_TERMINAL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.server.level.ServerPlayer;

import net.minecraft.world.level.ItemLike;

import appeng.api.features.HotkeyAction;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ItemDefinition;
import appeng.items.tools.powered.AbstractPortableCell;
import appeng.items.tools.powered.WirelessPatternAccessTerminalItem;
import appeng.items.tools.powered.WirelessDriveTerminalItem;
import appeng.items.tools.powered.WirelessFilterTerminalItem;
import appeng.items.tools.powered.WirelessPatternEncodingTerminalItem;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.wireless.WirelessActions;
import appeng.wireless.WirelessHotkeys;
import appeng.wireless.WirelessTerminalKind;

/**
 * Registry of {@link HotkeyAction}
 */
public class HotkeyActions {
    public static final Map<String, List<HotkeyAction>> REGISTRY = new HashMap<>();

    public static void init() {
        register(AEItems.WIRELESS_TERMINAL,
                (player, locator) -> AEItems.WIRELESS_TERMINAL.get().openFromInventory(player, locator),
                WIRELESS_TERMINAL);
        register(AEItems.WIRELESS_CRAFTING_TERMINAL,
                (player, locator) -> AEItems.WIRELESS_CRAFTING_TERMINAL.get().openFromInventory(player, locator),
                WIRELESS_TERMINAL);

        registerWireless(AEItems.WIRELESS_PATTERN_ENCODING_TERMINAL,
                WirelessPatternEncodingTerminalItem.HOTKEY_ID);
        registerWireless(AEItems.WIRELESS_PATTERN_ACCESS_TERMINAL, WirelessPatternAccessTerminalItem.HOTKEY_ID);
        registerWireless(AEItems.WIRELESS_FILTER_TERMINAL, WirelessFilterTerminalItem.HOTKEY_ID);
        registerWireless(AEItems.WIRELESS_DRIVE_TERMINAL, WirelessDriveTerminalItem.HOTKEY_ID);
        registerUniversal(WirelessTerminalKind.CRAFTING, WIRELESS_TERMINAL);
        registerUniversal(WirelessTerminalKind.PATTERN_ENCODING, WirelessPatternEncodingTerminalItem.HOTKEY_ID);
        registerUniversal(WirelessTerminalKind.PATTERN_ACCESS, WirelessPatternAccessTerminalItem.HOTKEY_ID);
        registerUniversal(WirelessTerminalKind.FILTER, WirelessFilterTerminalItem.HOTKEY_ID);
        registerUniversal(WirelessTerminalKind.DRIVE, WirelessDriveTerminalItem.HOTKEY_ID);

        register(new WirelessHotkeys.Restock(), WirelessHotkeys.RESTOCK);
        register(new WirelessHotkeys.Magnet(), WirelessHotkeys.MAGNET);
        register(new WirelessHotkeys.Stow(), WirelessHotkeys.STOW);

        registerPortableCell(AEItems.PORTABLE_ITEM_CELL1K, PORTABLE_ITEM_CELL);
        registerPortableCell(AEItems.PORTABLE_ITEM_CELL4K, PORTABLE_ITEM_CELL);
        registerPortableCell(AEItems.PORTABLE_ITEM_CELL16K, PORTABLE_ITEM_CELL);
        registerPortableCell(AEItems.PORTABLE_ITEM_CELL64K, PORTABLE_ITEM_CELL);
        registerPortableCell(AEItems.PORTABLE_ITEM_CELL256K, PORTABLE_ITEM_CELL);

        registerPortableCell(AEItems.PORTABLE_FLUID_CELL1K, PORTABLE_FLUID_CELL);
        registerPortableCell(AEItems.PORTABLE_FLUID_CELL4K, PORTABLE_FLUID_CELL);
        registerPortableCell(AEItems.PORTABLE_FLUID_CELL16K, PORTABLE_FLUID_CELL);
        registerPortableCell(AEItems.PORTABLE_FLUID_CELL64K, PORTABLE_FLUID_CELL);
        registerPortableCell(AEItems.PORTABLE_FLUID_CELL256K, PORTABLE_FLUID_CELL);

        for (var chemical : appeng.core.definitions.ChemicalCells.cells()) {
            registerPortableCell(chemical.portableCell(), appeng.api.features.HotkeyAction.PORTABLE_CHEMICAL_CELL);
        }

        for (var tier : AEItems.HIGH_TIERS) {
            registerPortableCell(tier.portableItemCell(), PORTABLE_ITEM_CELL);
            registerPortableCell(tier.portableFluidCell(), PORTABLE_FLUID_CELL);
        }
    }

    private static void registerWireless(ItemDefinition<? extends WirelessTerminalItem> terminal, String id) {
        register(terminal, (player, locator) -> terminal.get().openFromInventory(player, locator), id);
    }

    private static void registerUniversal(WirelessTerminalKind kind, String id) {
        register(AEItems.WIRELESS_UNIVERSAL_TERMINAL,
                (player, locator) -> player instanceof ServerPlayer serverPlayer
                        && WirelessActions.openUniversal(serverPlayer, locator, kind),
                id);
    }

    /**
     * a convenience helper for registering hotkeys for portable cells
     */
    public static void registerPortableCell(ItemDefinition<? extends AbstractPortableCell> cell, String id) {
        register(cell, (player, locator) -> cell.get().openFromInventory(player, locator), id);
    }

    /**
     * a convenience Helper for registering Hotkeys for both the Inventory and Curios (if applicable)
     */
    public static void register(ItemLike item, InventoryHotkeyAction.Opener opener, String id) {
        register(new InventoryHotkeyAction(item, opener), id);
        register(new CuriosHotkeyAction(item, opener), id);
    }

    /**
     * see {@link HotkeyAction#register(HotkeyAction, String)}
     */
    public static synchronized void register(HotkeyAction hotkeyAction, String id) {
        if (REGISTRY.containsKey(id)) {
            REGISTRY.get(id).addFirst(hotkeyAction);
        } else {
            REGISTRY.put(id, new ArrayList<>(List.of(hotkeyAction)));
            AppEng.instance().registerHotkey(id);
        }
    }
}
