package appeng.client.gui.widgets;

import net.minecraft.network.chat.Component;

import appeng.client.gui.Icon;

/**
 * Goes to the next or previous page of a screen.
 */
public class PageButton extends IconButton {
    private final Icon icon;

    public PageButton(Icon icon, Component message, Runnable turn) {
        super(btn -> turn.run());
        this.icon = icon;
        setMessage(message);
    }

    @Override
    protected Icon getIcon() {
        return icon;
    }
}
