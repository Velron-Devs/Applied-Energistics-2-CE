/*
 * Based on the trash screen of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.client.gui.me.wireless;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.implementations.AESubScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.core.localization.GuiText;
import appeng.menu.me.wireless.WirelessTrashMenu;

public class WirelessTrashScreen extends AEBaseScreen<WirelessTrashMenu> {
    public WirelessTrashScreen(WirelessTrashMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        AESubScreen.addBackButton(menu, "back", widgets);
        setTextContent(TEXT_ID_DIALOG_TITLE, GuiText.WirelessTrash.text());
    }

    @Override
    protected boolean shouldAddToolbar() {
        return false;
    }
}
