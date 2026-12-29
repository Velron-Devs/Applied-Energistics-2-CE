package appeng.client.gui.upload;

import net.minecraft.client.gui.GuiGraphics;

import appeng.client.gui.Icon;
import appeng.client.gui.widgets.IconButton;
import appeng.core.localization.UploadText;

/**
 * The small button next to the one that encodes the pattern. The half size of other buttons only shrinks their icon and
 * the area to click, and their background would cover its neighbor, so this one is drawn smaller as a whole.
 */
public class UploadPatternButton extends IconButton {
    public static final int SIZE = 8;

    public UploadPatternButton(OnPress onPress) {
        super(onPress);
        setHalfSize(true);
        setMessage(UploadText.UploadButton.text());
        this.width = SIZE;
        this.height = SIZE;
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partial) {
        if (!visible) {
            return;
        }
        var pose = guiGraphics.pose();
        pose.pushPose();
        pose.translate(getX(), getY(), 0);
        pose.scale(0.5f, 0.5f, 1);
        var background = active && isHovered() ? Icon.TOOLBAR_BUTTON_BACKGROUND_HOVER : Icon.TOOLBAR_BUTTON_BACKGROUND;
        background.getBlitter().dest(-1, 0, 18, 20).zOffset(2).blit(guiGraphics);
        getIcon().getBlitter().dest(0, 1).opacity(active ? 1 : 0.4f).zOffset(3).blit(guiGraphics);
        pose.popPose();
    }

    @Override
    protected Icon getIcon() {
        return Icon.ARROW_UP;
    }
}
