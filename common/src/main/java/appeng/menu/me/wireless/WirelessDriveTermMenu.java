/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */

package appeng.menu.me.wireless;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.helpers.WirelessDriveTerminalMenuHost;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.DriveTerminalMenu;
import appeng.menu.implementations.MenuTypeBuilder;

public class WirelessDriveTermMenu extends DriveTerminalMenu {
    public static final MenuType<WirelessDriveTermMenu> TYPE = MenuTypeBuilder
            .create(WirelessDriveTermMenu::new, WirelessDriveTerminalMenuHost.class)
            .build("wireless_drive_terminal");

    public WirelessDriveTermMenu(int id, Inventory ip, WirelessDriveTerminalMenuHost<?> host) {
        super(TYPE, id, ip, host, true);
        setupUpgrades(host.getUpgrades());
        addSlot(WirelessSlots.singularity(host), SlotSemantics.UPGRADE);
    }
}
