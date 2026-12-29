/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.wireless;

import org.jetbrains.annotations.Nullable;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

import appeng.core.localization.PlayerMessages;
import appeng.core.network.serverbound.WirelessTerminalActionPacket;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.items.tools.powered.UniversalTerminalItem;
import appeng.menu.AEBaseMenu;
import appeng.menu.MenuOpener;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.me.wireless.TransferCardMenu;
import appeng.menu.me.wireless.WirelessFilterMenu;
import appeng.menu.me.wireless.WirelessTrashMenu;

/**
 * Server-side handling of the actions a client can request from a wireless terminal. Except for switching the held
 * universal terminal, they only apply to the terminal whose menu the player has open.
 */
public final class WirelessActions {
    private WirelessActions() {
    }

    public static void handle(ServerPlayer player, WirelessTerminalActionPacket packet) {
        if (player.isSpectator()) {
            return;
        }

        var host = getOpenTerminal(player);
        if (host != null) {
            var stack = host.getItemStack();
            var locator = host.getLocator();
            switch (packet.action()) {
                case SET_FLAG -> {
                    var flags = WirelessFlag.values();
                    if (packet.arg() >= 0 && packet.arg() < flags.length) {
                        flags[packet.arg()].set(stack, packet.value() != 0);
                    }
                }
                case SWITCH_TERMINAL -> switchTerminal(player, locator, stack, packet.arg(), packet.value() != 0);
                case OPEN_MAGNET_FILTER -> MenuOpener.open(WirelessFilterMenu.MAGNET_TYPE, player, locator);
                case OPEN_IMPORT_CARD -> openCard(player, host, TransferCards.Kind.IMPORT);
                case OPEN_EXPORT_CARD -> openCard(player, host, TransferCards.Kind.EXPORT);
                case OPEN_TRASH -> MenuOpener.open(WirelessTrashMenu.TYPE, player, locator);
                case SET_RAINBOW -> TerminalColor.setRainbow(stack, packet.value() != 0);
            }
        } else if (packet.action() == WirelessTerminalActionPacket.Action.SWITCH_TERMINAL
                && player.containerMenu == player.inventoryMenu) {
            cycleHeldTerminal(player, packet.value() != 0);
        }
    }

    /**
     * @return The host of the wireless terminal whose menu the player has open.
     */
    @Nullable
    public static WirelessTerminalMenuHost<?> getOpenTerminal(ServerPlayer player) {
        return !player.isSpectator() && player.containerMenu instanceof AEBaseMenu menu
                && menu.getTarget() instanceof WirelessTerminalMenuHost<?> host && host.isValid() ? host : null;
    }

    private static void openCard(ServerPlayer player, WirelessTerminalMenuHost<?> host, TransferCards.Kind kind) {
        if (!TransferCards.getCard(host.getItemStack(), kind).isEmpty()) {
            MenuOpener.open(
                    kind == TransferCards.Kind.IMPORT ? TransferCardMenu.IMPORT_TYPE : TransferCardMenu.EXPORT_TYPE,
                    player, host.getLocator());
        }
    }

    private static void switchTerminal(ServerPlayer player, ItemMenuHostLocator locator, ItemStack stack,
            int target, boolean reverse) {
        if (!(stack.getItem() instanceof UniversalTerminalItem universal)) {
            return;
        }

        var kinds = WirelessTerminalKind.values();
        var next = target >= 0 && target < kinds.length ? kinds[target]
                : UniversalTerminalItem.nextTerminal(stack, reverse);
        if (!UniversalTerminalItem.hasTerminal(stack, next)) {
            return;
        }
        UniversalTerminalItem.setCurrentTerminal(stack, next);
        universal.openFromInventory(player, locator);
    }

    private static void cycleHeldTerminal(ServerPlayer player, boolean reverse) {
        for (var hand : InteractionHand.values()) {
            var stack = player.getItemInHand(hand);
            if (stack.getItem() instanceof UniversalTerminalItem) {
                var next = UniversalTerminalItem.nextTerminal(stack, reverse);
                UniversalTerminalItem.setCurrentTerminal(stack, next);
                player.displayClientMessage(
                        PlayerMessages.WirelessCurrentTerminal.text(UniversalTerminalItem.getTerminalName(next)), true);
                return;
            }
        }
    }

    /**
     * Used by the hotkeys of the single terminal types to open a universal terminal in the right mode.
     */
    public static boolean openUniversal(ServerPlayer player, ItemMenuHostLocator locator, WirelessTerminalKind kind) {
        var stack = locator.locateItem(player);
        if (!(stack.getItem() instanceof UniversalTerminalItem universal)
                || !UniversalTerminalItem.hasTerminal(stack, kind)) {
            return false;
        }
        UniversalTerminalItem.setCurrentTerminal(stack, kind);
        return universal.openFromInventory(player, locator);
    }

}
