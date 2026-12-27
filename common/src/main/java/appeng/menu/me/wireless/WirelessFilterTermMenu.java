/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */

package appeng.menu.me.wireless;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.helpers.WirelessFilterTerminalMenuHost;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.FilterTerminalMenu;
import appeng.menu.implementations.MenuTypeBuilder;

public class WirelessFilterTermMenu extends FilterTerminalMenu {
    public static final MenuType<WirelessFilterTermMenu> TYPE = MenuTypeBuilder
            .create(WirelessFilterTermMenu::new, WirelessFilterTerminalMenuHost.class)
            .build("wireless_filter_terminal");

    public WirelessFilterTermMenu(int id, Inventory ip, WirelessFilterTerminalMenuHost<?> host) {
        super(TYPE, id, ip, host, true);
        setupUpgrades(host.getUpgrades());
        addSlot(WirelessSlots.singularity(host), SlotSemantics.UPGRADE);
    }
}
