package appeng.client.gui.me.common;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import appeng.client.gui.Icon;
import appeng.client.gui.widgets.IconButton;
import appeng.core.AEConfig;
import appeng.core.localization.GuiText;

/**
 * Toolbar button that switches between the light and the dark theme.
 */
class DarkModeButton extends IconButton {
    DarkModeButton() {
        super(btn -> AEConfig.instance().setDarkMode(!AEConfig.instance().isDarkMode()));
        setMessage(GuiText.TerminalSettingsDarkMode.text());
    }

    @Override
    protected Icon getIcon() {
        return Icon.BACKGROUND_PRIMARY_OUTPUT;
    }

    @Override
    protected Item getItemOverlay() {
        return AEConfig.instance().isDarkMode() ? Items.ENDER_PEARL : Items.GLOWSTONE_DUST;
    }
}
