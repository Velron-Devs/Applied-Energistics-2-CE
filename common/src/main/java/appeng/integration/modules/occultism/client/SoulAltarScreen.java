package appeng.integration.modules.occultism.client;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.Icon;
import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.localization.GuiText;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.SoulAltarMenu;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.util.TagExpression;

public class SoulAltarScreen extends UpgradeableScreen<SoulAltarMenu> {
    private final ToggleButton filterMode;
    private final ToggleButton showRange;
    private final AETextField tagFilter;

    public SoulAltarScreen(SoulAltarMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);

        // A list with a cross and one with a tick. AE2 no longer has a texture for Icon.WHITELIST and BLACKLIST
        filterMode = new ToggleButton(Icon.COPY_MODE_OFF, Icon.COPY_MODE_ON, menu::setBlacklist);
        filterMode.setTooltipOn(List.of(OccultismText.AltarFilterMode.text(), OccultismText.AltarBlacklist.text()));
        filterMode.setTooltipOff(List.of(OccultismText.AltarFilterMode.text(), OccultismText.AltarWhitelist.text()));
        addToLeftToolbar(filterMode);

        var pos = menu.getHost().getBlockPos();
        showRange = new ToggleButton(Icon.OVERLAY_ON, Icon.OVERLAY_OFF, OccultismText.AltarShowRange.text(),
                OccultismText.AltarShowRangeHint.text(), shown -> AltarRangeView.setShown(pos, shown));
        addToLeftToolbar(showRange);

        tagFilter = widgets.addTextField("tagFilter");
        tagFilter.setMaxLength(TagExpression.MAX_LENGTH);
        tagFilter.setPlaceholder(GuiText.TagFilterPlaceholder.text());
        tagFilter.setTooltipMessage(List.of(OccultismText.AltarTagTooltip.text()));
        tagFilter.setResponder(this::onTagFilterChanged);
    }

    private void onTagFilterChanged(String value) {
        var valid = value.isBlank() || TagExpression.parse(value) != null;
        tagFilter.setTextColor(valid ? 0xFFFFFF : 0xFF5555);
        if (!value.equals(menu.tagFilter)) {
            menu.setTagFilter(value);
        }
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        setTextContent(TEXT_ID_DIALOG_TITLE, Ascension.getTitle(menu.getBlockEntity()));

        if (!tagFilter.isFocused() && !tagFilter.getValue().equals(menu.tagFilter)) {
            tagFilter.setValue(menu.tagFilter);
        }
        filterMode.setState(menu.blacklist);
        showRange.setState(AltarRangeView.isShown(menu.getHost().getBlockPos()));

        var side = 2 * menu.radius + 1;
        setTextContent("area", OccultismText.AltarArea.text(side, side, side));
        setTextContent("status", menu.online ? OccultismText.AltarHarvested.text(menu.harvested)
                : OccultismText.AltarOffline.text().withStyle(ChatFormatting.RED));
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        // The generated background has no slots of its own
        for (var slot : menu.slots) {
            // Upgrade and toolbox slots are drawn by their panels, outside of the background
            if (slot.isActive() && slot.x >= 0 && slot.x < imageWidth) {
                Icon.SLOT_BACKGROUND.getBlitter().dest(offsetX + slot.x - 1, offsetY + slot.y - 1).blit(guiGraphics);
            }
        }
    }
}
