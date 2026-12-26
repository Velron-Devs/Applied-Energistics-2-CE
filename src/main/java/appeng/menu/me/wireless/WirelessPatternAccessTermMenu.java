/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.menu.me.wireless;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.helpers.WirelessPatternAccessTerminalMenuHost;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.implementations.PatternAccessTermMenu;

public class WirelessPatternAccessTermMenu extends PatternAccessTermMenu {
    public static final MenuType<WirelessPatternAccessTermMenu> TYPE = MenuTypeBuilder
            .create(WirelessPatternAccessTermMenu::new, WirelessPatternAccessTerminalMenuHost.class)
            .build("wireless_pattern_access_terminal");

    public WirelessPatternAccessTermMenu(int id, Inventory ip, WirelessPatternAccessTerminalMenuHost<?> host) {
        super(TYPE, id, ip, host, true);
        setupUpgrades(host.getUpgrades());
        addSlot(WirelessSlots.singularity(host), SlotSemantics.UPGRADE);
    }
}
