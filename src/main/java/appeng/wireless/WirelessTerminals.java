/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.wireless;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import appeng.helpers.WirelessTerminalMenuHost;
import appeng.integration.modules.curios.CuriosIntegration;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.locator.MenuLocators;

/**
 * Finds the wireless terminals carried by a player.
 */
public final class WirelessTerminals {
    private WirelessTerminals() {
    }

    public static List<ItemMenuHostLocator> find(Player player) {
        var result = new ArrayList<ItemMenuHostLocator>();

        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i).getItem() instanceof WirelessTerminalItem) {
                result.add(MenuLocators.forInventorySlot(i));
            }
        }

        var curios = player.getCapability(CuriosIntegration.ITEM_HANDLER);
        if (curios != null) {
            for (int i = 0; i < curios.getSlots(); i++) {
                if (curios.getStackInSlot(i).getItem() instanceof WirelessTerminalItem) {
                    result.add(MenuLocators.forCurioSlot(i));
                }
            }
        }

        return result;
    }

    public static boolean hasCard(ItemStack terminal, ItemLike card) {
        return terminal.getItem() instanceof WirelessTerminalItem item && item.getUpgrades(terminal).isInstalled(card);
    }

    /**
     * @return A host for the first carried terminal that matches the filter and is connected to its network.
     */
    @Nullable
    public static WirelessTerminalMenuHost<?> findConnected(Player player, List<ItemMenuHostLocator> terminals,
            Predicate<ItemStack> filter) {
        for (var locator : terminals) {
            var stack = locator.locateItem(player);
            if (!(stack.getItem() instanceof WirelessTerminalItem item) || !filter.test(stack)) {
                continue;
            }
            var host = item.getMenuHost(player, locator, null);
            if (host != null && host.getLinkStatus().connected()) {
                return host;
            }
        }
        return null;
    }
}
