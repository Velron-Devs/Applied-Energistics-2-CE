/*
 * Based on the hotkeys of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.wireless;

import net.minecraft.world.entity.player.Player;

import appeng.api.features.HotkeyAction;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.StorageHelper;
import appeng.core.definitions.AEItems;
import appeng.core.localization.PlayerMessages;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.me.helpers.PlayerSource;

public final class WirelessHotkeys {
    public static final String RESTOCK = "wireless_restock";
    public static final String MAGNET = "wireless_magnet";
    public static final String STOW = "wireless_stow";

    private WirelessHotkeys() {
    }

    public static final class Restock implements HotkeyAction {
        @Override
        public boolean run(Player player) {
            var terminals = WirelessTerminals.find(player);
            if (terminals.isEmpty()) {
                return false;
            }
            var terminal = terminals.getFirst().locateItem(player);
            boolean enabled = !WirelessFlag.RESTOCK.get(terminal);
            for (var locator : terminals) {
                WirelessFlag.RESTOCK.set(locator.locateItem(player), enabled);
            }
            player.displayClientMessage(
                    (enabled ? PlayerMessages.WirelessRestockOn : PlayerMessages.WirelessRestockOff).text(), true);
            return true;
        }
    }

    public static final class Magnet implements HotkeyAction {
        @Override
        public boolean run(Player player) {
            for (var locator : WirelessTerminals.find(player)) {
                var terminal = locator.locateItem(player);
                if (!WirelessTerminals.hasCard(terminal, AEItems.MAGNET_CARD)) {
                    continue;
                }

                // Off -> to inventory -> to network -> only picked up items to network
                boolean magnet = WirelessFlag.MAGNET.get(terminal);
                boolean toMe = WirelessFlag.PICKUP_TO_ME.get(terminal);
                PlayerMessages message;
                if (!magnet && !toMe) {
                    magnet = true;
                    message = PlayerMessages.WirelessMagnetInventory;
                } else if (magnet && !toMe) {
                    toMe = true;
                    message = PlayerMessages.WirelessMagnetNetwork;
                } else if (magnet) {
                    magnet = false;
                    message = PlayerMessages.WirelessMagnetPickupOnly;
                } else {
                    toMe = false;
                    message = PlayerMessages.WirelessMagnetOff;
                }
                WirelessFlag.MAGNET.set(terminal, magnet);
                WirelessFlag.PICKUP_TO_ME.set(terminal, toMe);
                player.displayClientMessage(message.text(), true);
                return true;
            }
            return false;
        }
    }

    public static final class Stow implements HotkeyAction {
        @Override
        public boolean run(Player player) {
            var stack = player.getMainHandItem();
            if (stack.isEmpty() || stack.getItem() instanceof WirelessTerminalItem) {
                return false;
            }
            var host = WirelessTerminals.findConnected(player, WirelessTerminals.find(player), terminal -> true);
            if (host == null) {
                return false;
            }
            long inserted = StorageHelper.poweredInsert(host, host.getInventory(), AEItemKey.of(stack),
                    stack.getCount(), new PlayerSource(player));
            stack.shrink((int) inserted);
            return true;
        }
    }
}
