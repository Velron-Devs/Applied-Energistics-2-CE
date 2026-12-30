package appeng.integration.modules.occultism.client;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AEKey;
import appeng.client.gui.Icon;
import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AE2Button;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.Scrollbar;
import appeng.core.localization.GuiText;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.summoner.SummonPattern;
import appeng.integration.modules.occultism.summoner.SummonTarget;
import appeng.integration.modules.occultism.summoner.SummonerBlockEntity;
import appeng.integration.modules.occultism.summoner.SummonerMenu;

/**
 * What can be summoned is on the left, and the chosen one on the right.
 */
public class SummonerScreen extends UpgradeableScreen<SummonerMenu> {
    private static final int GRID_X = 7;
    private static final int GRID_Y = 18;
    private static final int COLUMNS = 9;
    private static final int ROWS = 4;
    private static final int PANEL_X = 182;
    private static final int PANEL_WIDTH = 126;
    private static final int INPUTS_Y = 17;
    private static final int INPUT_COLUMNS = 7;
    private static final int INPUT_ROWS = 2;
    private static final int STATUS_Y = 128;
    private static final int LINE_HEIGHT = 10;
    private static final int TEXT_COLOR = 0x413F54;
    private static final int PROBLEM_COLOR = 0xAA0000;

    private final Scrollbar scrollbar;
    private final AETextField search;
    private final AETextField count;
    private final AE2Button summon;
    private final AE2Button keep;
    private final AE2Button place;
    private final AE2Button stop;
    @Nullable
    private SummonTarget selected;
    /** Null without a selection, or if the client doesn't know it. */
    @Nullable
    private SummonPattern pattern;

    public SummonerScreen(SummonerMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
        scrollbar = widgets.addScrollBar("scrollbar", Scrollbar.SMALL);
        search = widgets.addTextField("search");
        search.setPlaceholder(GuiText.SearchPlaceholder.text());
        search.setResponder(text -> scrollbar.setCurrentScroll(0));
        count = widgets.addTextField("count");
        count.setMaxLength(2);
        count.setFilter(text -> text.chars().allMatch(c -> c >= '0' && c <= '9'));
        count.setValue("1");
        summon = widgets.addButton("summon", OccultismText.SummonerRequest.text(), () -> request(false));
        summon.setTooltip(Tooltip.create(OccultismText.SummonerRequestHint.text()));
        keep = widgets.addButton("keep", OccultismText.SummonerKeep.text(), () -> request(true));
        keep.setTooltip(Tooltip.create(OccultismText.SummonerKeepHint.text()));
        place = widgets.addButton("place", Component.empty(), menu::useNextAnchor);
        stop = widgets.addButton("stop", OccultismText.SummonerStop.text(), menu::stop);
        stop.setTooltip(Tooltip.create(OccultismText.SummonerStopHint.text()));
    }

    private int getCount(boolean keep) {
        var text = count.getValue();
        return Mth.clamp(text.isEmpty() ? 1 : Integer.parseInt(text), 1,
                keep ? menu.getHost().getLimit() : SummonerBlockEntity.MAX_COUNT);
    }

    private void request(boolean keep) {
        if (selected != null) {
            menu.summon(selected, getCount(keep), keep);
        }
    }

    public void select(SummonTarget target) {
        selected = target;
        pattern = SummonPattern.of(target, menu.getPlayer().level());
    }

    private List<SummonerMenu.Entry> getEntries() {
        var wanted = search.getValue().toLowerCase(Locale.ROOT);
        return wanted.isBlank() ? menu.entries.list()
                : menu.entries.list().stream().filter(entry -> entry.target().getDisplayName().getString()
                        .toLowerCase(Locale.ROOT).contains(wanted)).toList();
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        setTextContent(TEXT_ID_DIALOG_TITLE, Ascension.getTitle(menu.getBlockEntity()));
        var rows = Mth.positiveCeilDiv(getEntries().size(), COLUMNS);
        scrollbar.setRange(0, Math.max(0, rows - ROWS), 1);

        var entry = menu.getEntry(selected);
        summon.active = entry != null && menu.online;
        keep.active = summon.active;
        stop.active = menu.status.current().isPresent() || menu.queued > 0 || menu.status.kept().isPresent();
        var anchorsAllowed = menu.getHost().canUseAnchors();
        place.active = menu.anchors > 0 && anchorsAllowed;
        place.setTooltip(anchorsAllowed ? null
                : Tooltip.create(OccultismText.SummonerAnchorSeal.text(Ascension.getName(ChamberTier.AFRIT))));
        place.setMessage(menu.anchor == 0 ? OccultismText.SummonerPlaceHere.text()
                : OccultismText.SummonerPlaceAnchor.text(menu.anchor, menu.anchors));

        setTextContent("energy", entry == null ? Component.empty() : OccultismText.SummonerEnergy.text(entry.energy()));
    }

    private void drawTrimmed(GuiGraphics guiGraphics, Component text, int y, int color) {
        var string = text.getString();
        if (font.width(string) > PANEL_WIDTH) {
            string = font.plainSubstrByWidth(string, PANEL_WIDTH - font.width("...")) + "...";
        }
        guiGraphics.drawString(font, string, PANEL_X, y, color, false);
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        super.drawFG(guiGraphics, offsetX, offsetY, mouseX, mouseY);
        drawTrimmed(guiGraphics, selected == null ? OccultismText.SummonerSelect.text() : selected.getDisplayName(), 6,
                TEXT_COLOR);

        var y = STATUS_Y;
        for (var line : getStatus()) {
            drawTrimmed(guiGraphics, line, y, TEXT_COLOR);
            y += LINE_HEIGHT;
        }
        var problem = getProblem();
        if (problem != null) {
            var lines = font.split(problem, PANEL_WIDTH);
            for (var line : lines.subList(0, Math.min(lines.size(), (imageHeight - 5 - y) / LINE_HEIGHT))) {
                guiGraphics.drawString(font, line, PANEL_X, y, PROBLEM_COLOR, false);
                y += LINE_HEIGHT;
            }
        }
        if (menu.online && menu.entries.list().isEmpty()) {
            guiGraphics.drawWordWrap(font, OccultismText.SummonerEmpty.text(), GRID_X + 6, GRID_Y + 22,
                    COLUMNS * 18 - 12, 0xFFFFFF);
        }
    }

    private List<Component> getStatus() {
        var lines = new ArrayList<Component>();
        menu.status.current().ifPresent(current -> lines.add(
                OccultismText.SummonerWorking.text(current.getDisplayName(), menu.progress)));
        if (menu.queued > 0) {
            lines.add(OccultismText.SummonerQueue.text(menu.queued));
        }
        if (menu.status.kept().isPresent()) {
            lines.add(OccultismText.SummonerKeeping.text(menu.alive, menu.keptCount));
        }
        if (lines.isEmpty()) {
            lines.add(OccultismText.SummonerIdle.text());
        }
        return lines;
    }

    @Nullable
    private Component getProblem() {
        return menu.online ? menu.status.problem().orElse(null) : OccultismText.AltarOffline.text();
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

        var entries = getEntries();
        var first = scrollbar.getCurrentScroll() * COLUMNS;
        for (var i = 0; i < COLUMNS * ROWS; i++) {
            var x = offsetX + GRID_X + i % COLUMNS * 18;
            var y = offsetY + GRID_Y + i / COLUMNS * 18;
            Icon.SLOT_BACKGROUND.getBlitter().dest(x, y).blit(guiGraphics);
            if (first + i < entries.size()) {
                var entry = entries.get(first + i);
                if (entry.target().equals(selected)) {
                    guiGraphics.fill(x + 1, y + 1, x + 17, y + 17, 0xFF6F9FE0);
                }
                SummonRenderHandler.draw(guiGraphics, entry.target(), x + 1, y + 1);
                if (entry.missing() != 0) {
                    drawMissing(guiGraphics, x, y);
                }
            }
        }

        var inputs = getInputs();
        var entry = menu.getEntry(selected);
        for (var i = 0; i < INPUT_COLUMNS * INPUT_ROWS; i++) {
            var x = offsetX + PANEL_X + i % INPUT_COLUMNS * 18;
            var y = offsetY + INPUTS_Y + i / INPUT_COLUMNS * 18;
            Icon.SLOT_BACKGROUND.getBlitter().dest(x, y).blit(guiGraphics);
            if (i < inputs.size()) {
                AEKeyRendering.drawInGui(minecraft, guiGraphics, x + 1, y + 1, inputs.get(i));
                if (entry != null && entry.isMissing(i)) {
                    drawMissing(guiGraphics, x, y);
                }
            }
        }
    }

    private static void drawMissing(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0, 0, 200);
        guiGraphics.fill(x + 1, y + 1, x + 17, y + 17, 0x60FF3030);
        guiGraphics.pose().popPose();
    }

    /** One of those that are possible for each, taking turns. */
    private List<AEKey> getInputs() {
        var keys = new ArrayList<AEKey>();
        if (pattern != null) {
            var turn = (int) (System.currentTimeMillis() / 1000 & 0xFFFFFF);
            for (var input : pattern.getInputs()) {
                var possible = input.getPossibleInputs();
                keys.add(possible[turn % possible.length].what());
            }
        }
        return keys;
    }

    @Nullable
    private SummonerMenu.Entry getEntryAt(double mouseX, double mouseY) {
        if (!isHovering(GRID_X, GRID_Y, COLUMNS * 18 - 1, ROWS * 18 - 1, mouseX, mouseY)) {
            return null;
        }
        var column = (int) (mouseX - leftPos - GRID_X) / 18;
        var row = (int) (mouseY - topPos - GRID_Y) / 18 + scrollbar.getCurrentScroll();
        var index = row * COLUMNS + column;
        var entries = getEntries();
        return index >= 0 && index < entries.size() ? entries.get(index) : null;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        var entry = getEntryAt(mouseX, mouseY);
        if (entry != null && menu.getCarried().isEmpty()) {
            select(entry.target());
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        var entry = getEntryAt(mouseX, mouseY);
        if (entry != null) {
            var lines = new ArrayList<Component>();
            lines.add(entry.target().getDisplayName());
            if (entry.target().soul()) {
                lines.add(OccultismText.SummonerStored.text(entry.stored()).withStyle(ChatFormatting.GRAY));
            }
            lines.add(OccultismText.SummonerEnergy.text(entry.energy()).withStyle(ChatFormatting.GRAY));
            if (entry.missing() != 0) {
                lines.add(OccultismText.SummonerMissing.text().withStyle(ChatFormatting.RED));
            }
            drawTooltip(guiGraphics, mouseX, mouseY, lines);
            return;
        }
        var inputs = getInputs();
        for (var i = 0; i < Math.min(inputs.size(), INPUT_COLUMNS * INPUT_ROWS); i++) {
            if (isHovering(PANEL_X + i % INPUT_COLUMNS * 18, INPUTS_Y + i / INPUT_COLUMNS * 18, 17, 17, mouseX,
                    mouseY)) {
                var lines = new ArrayList<>(AEKeyRendering.getTooltip(inputs.get(i)));
                if (pattern.getInputs()[i].getRemainingKey(inputs.get(i)) != null) {
                    lines.add(OccultismText.SummonerGivenBack.text().withStyle(ChatFormatting.GRAY));
                }
                var shown = menu.getEntry(selected);
                if (shown != null && shown.isMissing(i)) {
                    lines.add(OccultismText.SummonerMissing.text().withStyle(ChatFormatting.RED));
                }
                drawTooltip(guiGraphics, mouseX, mouseY, lines);
                return;
            }
        }
        if (isHovering(PANEL_X, place.getY() - topPos, PANEL_WIDTH, place.getHeight(), mouseX, mouseY)) {
            var lines = new ArrayList<Component>();
            if (menu.anchor > 0) {
                var pos = BlockPos.of(menu.anchorPos);
                lines.add(OccultismText.SummonerPlaceAt.text(pos.getX(), pos.getY(), pos.getZ()));
            }
            lines.add(OccultismText.SummonerPlaceHint.text().withStyle(ChatFormatting.GRAY));
            drawTooltip(guiGraphics, mouseX, mouseY, lines);
            return;
        }
        var problem = getProblem();
        if (problem != null && isHovering(PANEL_X, STATUS_Y, PANEL_WIDTH, imageHeight - STATUS_Y, mouseX, mouseY)) {
            drawTooltip(guiGraphics, mouseX, mouseY, List.of(problem));
            return;
        }
        super.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
