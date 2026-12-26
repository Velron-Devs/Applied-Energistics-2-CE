/*
 * Based on the trash menu of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.menu.me.wireless;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.helpers.WirelessTerminalMenuHost;
import appeng.menu.AEBaseMenu;
import appeng.menu.ISubMenu;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.AppEngSlot;
import appeng.util.inv.AppEngInternalInventory;

/**
 * Items placed in here are destroyed when the menu is closed.
 */
public class WirelessTrashMenu extends AEBaseMenu implements ISubMenu {
    public static final MenuType<WirelessTrashMenu> TYPE = MenuTypeBuilder
            .create(WirelessTrashMenu::new, WirelessTerminalMenuHost.class)
            .build("wireless_trash");

    private final WirelessTerminalMenuHost<?> host;

    public WirelessTrashMenu(int id, Inventory ip, WirelessTerminalMenuHost<?> host) {
        super(TYPE, id, ip, host);
        this.host = host;

        var trash = new AppEngInternalInventory(27);
        for (int i = 0; i < trash.size(); i++) {
            addSlot(new AppEngSlot(trash, i), SlotSemantics.WIRELESS_TRASH);
        }
        createPlayerInventorySlots(ip);
    }

    @Override
    public WirelessTerminalMenuHost<?> getHost() {
        return host;
    }
}
