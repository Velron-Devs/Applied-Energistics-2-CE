package appeng.integration.modules.occultism.client;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.Icon;
import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AE2Button;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.ChamberLine;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.chamber.RitualChamberMenu;

public class RitualChamberScreen extends UpgradeableScreen<RitualChamberMenu> {
    private static final int PANEL_X = 182;
    private static final int PANEL_WIDTH = 126;
    private static final int GRID_Y = 20;
    private static final int COLUMNS = 7;
    private static final int ROWS = 4;
    private static final int MAX_RESULTS = 12;

    private final AE2Button advance;

    public RitualChamberScreen(RitualChamberMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        widgets.addButton("previousLine", Component.literal("<"), () -> cycle(-1));
        widgets.addButton("nextLine", Component.literal(">"), () -> cycle(1));
        advance = widgets.addButton("advance", Component.empty(), menu::advance);
    }

    private void cycle(int offset) {
        var lines = ChamberLine.values();
        menu.show(lines[Math.floorMod(menu.line.ordinal() + offset, lines.length)]);
    }

    @Nullable
    private ChamberLine.Level getNext() {
        var levels = menu.line.getLevels();
        return menu.level < levels.size() ? levels.get(menu.level) : null;
    }

    private boolean needsTier() {
        var next = getNext();
        return next != null && menu.tier.ordinal() < next.minTier().ordinal();
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        var next = getNext();
        setTextContent("line", OccultismText.ChamberLine.text(menu.line.getDisplayName(), menu.level,
                menu.line.getLevels().size()));
        advance.active = menu.canAdvance;
        advance.setMessage(next == null ? OccultismText.ChamberComplete.text()
                : OccultismText.ChamberAdvance.text(next.getDisplayName()));

        setTextContent("tier", OccultismText.ChamberSpirit.text(menu.tier.getDisplayName()));
        setTextContent("rituals", menu.running > 0
                ? OccultismText.ChamberRitualsTime.text(menu.running, menu.capacity, menu.secondsLeft)
                : OccultismText.ChamberRituals.text(menu.running, menu.capacity));
        setTextContent("status", getStatus());
    }

    private Component getStatus() {
        if (menu.evolving) {
            return OccultismText.ChamberEvolving.text();
        }
        if (!menu.online) {
            return OccultismText.AltarOffline.text().withStyle(ChatFormatting.RED);
        }
        if (needsTier()) {
            return OccultismText.ChamberNeedsSpirit.text(getNext().minTier().getDisplayName())
                    .withStyle(ChatFormatting.RED);
        }
        if (menu.tier != ChamberTier.EMPTY && menu.coProcessors == 0) {
            return OccultismText.ChamberNoCoProcessors.text().withStyle(ChatFormatting.RED);
        }
        if (menu.outOfEnergy) {
            return OccultismText.ChamberNoEnergy.text().withStyle(ChatFormatting.RED);
        }
        return OccultismText.ChamberCoProcessors.text(menu.coProcessors);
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

        var materials = menu.next.materials();
        for (var i = 0; i < COLUMNS * ROWS; i++) {
            var x = offsetX + PANEL_X + i % COLUMNS * 18;
            var y = offsetY + GRID_Y + i / COLUMNS * 18;
            Icon.SLOT_BACKGROUND.getBlitter().dest(x, y).blit(guiGraphics);
            if (i < materials.size()) {
                var material = materials.get(i);
                guiGraphics.renderItem(material.icon().getReadOnlyStack(), x + 1, y + 1);
                var amount = String.valueOf(material.missing() > 0 ? material.missing() : material.required());
                guiGraphics.pose().pushPose();
                guiGraphics.pose().translate(0, 0, 200);
                guiGraphics.drawString(font, amount, x + 18 - font.width(amount), y + 10,
                        material.missing() > 0 ? 0xFFFF5555 : 0xFF55FF55, true);
                guiGraphics.pose().popPose();
            }
        }
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        var materials = menu.next.materials();
        for (var i = 0; i < Math.min(materials.size(), COLUMNS * ROWS); i++) {
            if (isHovering(PANEL_X + i % COLUMNS * 18, GRID_Y + i / COLUMNS * 18, 18, 18, mouseX, mouseY)) {
                drawTooltip(guiGraphics, mouseX, mouseY, getMaterialTooltip(materials.get(i)));
                return;
            }
        }
        // Also while it is not active
        if (getNext() != null
                && isHovering(PANEL_X, advance.getY() - topPos, PANEL_WIDTH, advance.getHeight(), mouseX, mouseY)) {
            drawTooltip(guiGraphics, mouseX, mouseY, getResultsTooltip());
            return;
        }
        super.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    private static List<Component> getMaterialTooltip(RitualChamberMenu.Material material) {
        var lines = new ArrayList<Component>();
        lines.add(material.icon().getDisplayName());
        lines.add((material.chalk() ? OccultismText.ChamberGlyphs : OccultismText.ChamberItems)
                .text(material.required() - material.missing(), material.required())
                .withStyle(material.missing() > 0 ? ChatFormatting.RED : ChatFormatting.GREEN));
        if (material.chalk()) {
            lines.add(OccultismText.ChamberGlyphsHint.text().withStyle(ChatFormatting.GRAY));
        }
        return lines;
    }

    private List<Component> getResultsTooltip() {
        var results = menu.next.results();
        if (results.isEmpty()) {
            return List.of(OccultismText.ChamberUnlocksNothing.text());
        }
        var lines = new ArrayList<Component>();
        lines.add(OccultismText.ChamberUnlocks.text());
        for (var result : results.subList(0, Math.min(results.size(), MAX_RESULTS))) {
            lines.add(Component.literal("• ").append(result.getDisplayName()).withStyle(ChatFormatting.GRAY));
        }
        if (results.size() > MAX_RESULTS) {
            lines.add(OccultismText.ChamberUnlocksMore.text(results.size() - MAX_RESULTS)
                    .withStyle(ChatFormatting.DARK_GRAY));
        }
        return lines;
    }
}
