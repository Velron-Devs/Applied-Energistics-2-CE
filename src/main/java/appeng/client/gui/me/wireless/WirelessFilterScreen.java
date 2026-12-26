/*
 * The magnet filter screen is based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.client.gui.me.wireless;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.implementations.AESubScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AE2Button;
import appeng.core.localization.GuiText;
import appeng.core.network.serverbound.WirelessTerminalActionPacket;
import appeng.menu.me.wireless.WirelessFilterMenu;
import appeng.wireless.WirelessFlag;

public class WirelessFilterScreen extends AEBaseScreen<WirelessFilterMenu> {
    private final AE2Button leftButton;
    private final AE2Button rightButton;

    public WirelessFilterScreen(WirelessFilterMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        AESubScreen.addBackButton(menu, "back", widgets);

        leftButton = widgets.addButton("left_button", Component.empty(), () -> toggle(
                WirelessFlag.MAGNET_PICKUP_ALLOW));
        rightButton = widgets.addButton("right_button", Component.empty(), () -> toggle(
                WirelessFlag.MAGNET_INSERT_ALLOW));
    }

    private void toggle(WirelessFlag flag) {
        WirelessTerminalControls.send(WirelessTerminalActionPacket.Action.SET_FLAG, flag.ordinal(),
                flag.get(menu.getTerminalStack()) ? 0 : 1);
    }

    @Override
    protected boolean shouldAddToolbar() {
        return false;
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        setTextContent(TEXT_ID_DIALOG_TITLE, GuiText.WirelessMagnetFilterShort.text());

        var stack = menu.getTerminalStack();
        leftButton.setMessage((WirelessFlag.MAGNET_PICKUP_ALLOW.get(stack) ? GuiText.WirelessFilterAllow
                : GuiText.WirelessFilterDeny).text());
        rightButton.setMessage((WirelessFlag.MAGNET_INSERT_ALLOW.get(stack) ? GuiText.WirelessInsertAllow
                : GuiText.WirelessInsertDeny).text());
    }
}

