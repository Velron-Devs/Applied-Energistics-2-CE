package appeng.client.gui.tiers;

import appeng.client.gui.Icon;
import appeng.client.gui.widgets.IconButton;
import appeng.core.localization.TierText;

/**
 * Goes to another page of a machine that has more slots than fit in its screen.
 */
public final class PageButton extends IconButton {
    private final Icon icon;

    private PageButton(Icon icon, TierText label, Runnable action) {
        super(button -> action.run());
        this.icon = icon;
        setMessage(label.text());
    }

    public static PageButton previous(Runnable action) {
        return new PageButton(Icon.ARROW_LEFT, TierText.PreviousPage, action);
    }

    public static PageButton next(Runnable action) {
        return new PageButton(Icon.ARROW_RIGHT, TierText.NextPage, action);
    }

    @Override
    protected Icon getIcon() {
        return icon;
    }
}
