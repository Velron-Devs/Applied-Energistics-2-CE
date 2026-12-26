/*
 * Based on the terminal switching of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.client.gui.me.wireless;

import java.util.ArrayList;
import java.util.List;

import com.mojang.blaze3d.platform.InputConstants;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import appeng.api.features.HotkeyAction;
import appeng.client.Hotkeys;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.IconButton;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ItemDefinition;
import appeng.wireless.TransferCards;
import appeng.client.gui.widgets.VerticalButtonBar;
import appeng.core.localization.GuiText;
import appeng.core.network.serverbound.HotkeyPacket;
import appeng.core.network.serverbound.WirelessTerminalActionPacket;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.items.tools.powered.UniversalTerminalItem;
import appeng.items.tools.powered.WirelessPatternAccessTerminalItem;
import appeng.items.tools.powered.WirelessDriveTerminalItem;
import appeng.items.tools.powered.WirelessFilterTerminalItem;
import appeng.items.tools.powered.WirelessPatternEncodingTerminalItem;
import appeng.menu.AEBaseMenu;

/**
 * The toolbar buttons and hotkeys shared by the screens of all wireless terminals.
 */
public final class WirelessTerminalControls {
    private WirelessTerminalControls() {
    }

    public static <M extends AEBaseMenu> List<Button> createButtons(AEBaseScreen<M> screen,
            WirelessTerminalMenuHost<?> host) {
        var buttons = new ArrayList<Button>();
        var stack = host.getItemStack();

        if (stack.getItem() instanceof UniversalTerminalItem) {
            var selector = new TerminalSelectionButton(screen, stack);
            screen.addCompositeWidget("terminalSelection", selector.panelArea());
            buttons.add(selector);
        }

        buttons.add(new CardButton(host, TransferCards.Kind.IMPORT));
        buttons.add(new CardButton(host, TransferCards.Kind.EXPORT));
        buttons.add(button(AEItems.WIRELESS_RECEIVER.asItem(), Icon.COG, GuiText.WirelessSettings.text(),
                () -> screen.switchToScreen(new WirelessSettingsScreen<>(screen, host))));
        buttons.add(button(null, Icon.CONDENSER_OUTPUT_TRASH, GuiText.WirelessTrash.text(),
                () -> send(WirelessTerminalActionPacket.Action.OPEN_TRASH, 0, 0)));
        return buttons;
    }

    /**
     * Opens the configuration of the import or export card, and is only shown while the card is installed.
     */
    private static class CardButton extends IconButton implements VerticalButtonBar.Refreshable {
        private final WirelessTerminalMenuHost<?> host;
        private final TransferCards.Kind kind;

        CardButton(WirelessTerminalMenuHost<?> host, TransferCards.Kind kind) {
            super(btn -> send(kind == TransferCards.Kind.IMPORT ? WirelessTerminalActionPacket.Action.OPEN_IMPORT_CARD
                    : WirelessTerminalActionPacket.Action.OPEN_EXPORT_CARD, 0, 0));
            this.host = host;
            this.kind = kind;
            setMessage(card().asItem().getDescription());
            refresh();
        }

        private ItemDefinition<?> card() {
            return kind == TransferCards.Kind.IMPORT ? AEItems.IMPORT_CARD : AEItems.EXPORT_CARD;
        }

        @Override
        public void refresh() {
            visible = !TransferCards.getCard(host.getItemStack(), kind).isEmpty();
        }

        @Override
        protected Icon getIcon() {
            return Icon.COG;
        }

        @Override
        protected Item getItemOverlay() {
            return card().asItem();
        }
    }

    private static Button button(@Nullable Item itemIcon, Icon icon, Component tooltip, Runnable action) {
        var button = new IconButton(btn -> action.run()) {
            @Override
            protected Icon getIcon() {
                return icon;
            }

            @Nullable
            @Override
            protected Item getItemOverlay() {
                return itemIcon;
            }
        };
        button.setMessage(tooltip);
        return button;
    }

    public static void send(WirelessTerminalActionPacket.Action action, int arg, int value) {
        PacketDistributor.sendToServer(new WirelessTerminalActionPacket(action, arg, value));
    }

    /**
     * Opens another wireless terminal or closes this one if its hotkey was pressed.
     */
    public static boolean handleHotkey(Screen screen, WirelessTerminalMenuHost<?> host, int keyCode, int scanCode) {
        var key = InputConstants.getKey(keyCode, scanCode);
        var closeHotkey = host.getCloseHotkey();
        for (var id : new String[] { HotkeyAction.WIRELESS_TERMINAL, WirelessPatternEncodingTerminalItem.HOTKEY_ID,
                WirelessPatternAccessTerminalItem.HOTKEY_ID, WirelessFilterTerminalItem.HOTKEY_ID,
                WirelessDriveTerminalItem.HOTKEY_ID }) {
            var hotkey = Hotkeys.getHotkeyMapping(id);
            if (hotkey == null || !hotkey.mapping().isActiveAndMatches(key)) {
                continue;
            }
            if (id.equals(closeHotkey)) {
                Minecraft.getInstance().player.closeContainer();
            } else {
                PacketDistributor.sendToServer(new HotkeyPacket(hotkey));
            }
            return true;
        }
        return false;
    }

    /**
     * Shift and scrolling switches the terminal of a held universal terminal.
     */
    public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
        var minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null || minecraft.screen != null || !Screen.hasShiftDown() || event.getScrollDeltaY() == 0) {
            return;
        }
        if (player.getMainHandItem().getItem() instanceof UniversalTerminalItem
                || player.getOffhandItem().getItem() instanceof UniversalTerminalItem) {
            send(WirelessTerminalActionPacket.Action.SWITCH_TERMINAL, -1, event.getScrollDeltaY() < 0 ? 0 : 1);
            event.setCanceled(true);
        }
    }
}
