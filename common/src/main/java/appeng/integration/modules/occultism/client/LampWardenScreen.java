package appeng.integration.modules.occultism.client;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AE2Button;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.machine.LampWardenMenu;

public class LampWardenScreen extends AEBaseScreen<LampWardenMenu> {
    private static final int LIST_X = 8;
    private static final int LIST_Y = 20;
    private static final int LIST_WIDTH = 184;
    private static final int ROW_HEIGHT = 20;

    private final AE2Button mode;

    public LampWardenScreen(LampWardenMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
        mode = widgets.addButton("mode", Component.empty(), () -> menu.setBest(!menu.best));
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        setTextContent(TEXT_ID_DIALOG_TITLE, Ascension.getTitle(menu.getBlockEntity()));
        var modeAllowed = Ascension.isAtLeast(menu.getBlockEntity(), ChamberTier.DJINNI);
        mode.active = modeAllowed;
        mode.setTooltip(Tooltip.create(modeAllowed ? OccultismText.WardenModeHint.text()
                : OccultismText.WardenModeSeal.text(Ascension.getName(ChamberTier.DJINNI))));
        mode.setMessage((menu.best ? OccultismText.WardenBest : OccultismText.WardenSame).text());
        setTextContent("status", menu.online ? OccultismText.WardenStats.text(menu.swaps, menu.ordered)
                : OccultismText.AltarOffline.text().withStyle(ChatFormatting.RED));
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        super.drawFG(guiGraphics, offsetX, offsetY, mouseX, mouseY);
        var lamps = menu.lamps.list();
        if (lamps.isEmpty()) {
            guiGraphics.drawWordWrap(font, OccultismText.WardenNoMineshaft.text(), LIST_X + 4, LIST_Y + 6,
                    LIST_WIDTH - 8, 0x413F54);
        }
        for (var i = 0; i < lamps.size(); i++) {
            var lamp = lamps.get(i);
            var y = LIST_Y + i * ROW_HEIGHT;
            guiGraphics.fill(LIST_X, y, LIST_X + LIST_WIDTH, y + ROW_HEIGHT - 1, 0x30000000);
            if (lamp.stack().isEmpty()) {
                guiGraphics.drawString(font, OccultismText.WardenNoLamp.text(), LIST_X + 23, y + 6, 0xAA0000, false);
                continue;
            }
            guiGraphics.renderItem(lamp.stack(), LIST_X + 3, y + 1);
            var wear = lamp.wear() + "%";
            guiGraphics.drawString(font, font.plainSubstrByWidth(lamp.stack().getHoverName().getString(),
                    LIST_WIDTH - 30 - font.width(wear)), LIST_X + 23, y + 6, 0x413F54, false);
            guiGraphics.drawString(font, wear, LIST_X + LIST_WIDTH - 3 - font.width(wear), y + 6,
                    lamp.wear() >= 75 ? 0xAA0000 : 0x606060, false);
        }
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        var lamps = menu.lamps.list();
        for (var i = 0; i < lamps.size(); i++) {
            var lamp = lamps.get(i);
            if (!lamp.stack().isEmpty()
                    && isHovering(LIST_X, LIST_Y + i * ROW_HEIGHT, LIST_WIDTH, ROW_HEIGHT - 1, mouseX, mouseY)) {
                var lines = getTooltipFromContainerItem(lamp.stack());
                lines.add(OccultismText.WardenWear.text(lamp.wear()).withStyle(ChatFormatting.GRAY));
                drawTooltip(guiGraphics, mouseX, mouseY, lines);
                return;
            }
        }
        super.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
