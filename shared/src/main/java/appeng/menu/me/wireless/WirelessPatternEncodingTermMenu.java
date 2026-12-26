/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.menu.me.wireless;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.api.networking.IGridNode;
import appeng.helpers.WirelessPatternEncodingTerminalMenuHost;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.me.items.PatternEncodingTermMenu;

public class WirelessPatternEncodingTermMenu extends PatternEncodingTermMenu {
    public static final MenuType<WirelessPatternEncodingTermMenu> TYPE = MenuTypeBuilder
            .create(WirelessPatternEncodingTermMenu::new, WirelessPatternEncodingTerminalMenuHost.class)
            .build("wireless_pattern_encoding_terminal");

    private final WirelessPatternEncodingTerminalMenuHost<?> menuHost;

    public WirelessPatternEncodingTermMenu(int id, Inventory ip, WirelessPatternEncodingTerminalMenuHost<?> host) {
        super(TYPE, id, ip, host, true);
        this.menuHost = host;
    }

    @Override
    public IGridNode getGridNode() {
        return menuHost.getActionableNode();
    }
}
