/*
 * Based on AE2 Storage Warnings by Unfamily (MIT License).
 */

package appeng.client.gui.widgets;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import appeng.client.gui.Icon;
import appeng.client.gui.style.Blitter;
import appeng.core.AppEng;
import appeng.core.localization.GuiText;

/**
 * Toolbar button that opens the selection of storage warning types.
 */
public class StorageWarningButton extends IconButton {

    private static final ResourceLocation TEXTURE = AppEng.makeId("textures/guis/storage_warning.png");

    public StorageWarningButton(Runnable onPress) {
        super(btn -> onPress.run());
    }

    @Override
    public List<Component> getTooltipMessage() {
        return List.of(
                GuiText.StorageWarningTypesTitle.text(),
                GuiText.StorageWarningTypesHint.text());
    }

    @Override
    protected Icon getIcon() {
        // The texture is not part of the icon atlas, it's drawn on top of the button background
        return null;
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        if (visible) {
            Blitter.texture(TEXTURE, 16, 16)
                    .src(0, 0, 16, 16)
                    .dest(getX(), getY() + 1 + (isHovered() ? 1 : 0))
                    .zOffset(3)
                    .blit(guiGraphics);
        }
    }
}
