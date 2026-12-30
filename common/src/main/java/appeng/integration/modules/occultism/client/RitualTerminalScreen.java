package appeng.integration.modules.occultism.client;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AE2Button;
import appeng.client.gui.widgets.Scrollbar;
import appeng.core.localization.Tooltips;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.summoner.RitualTerminalMenu;

public class RitualTerminalScreen extends AEBaseScreen<RitualTerminalMenu> {
    private static final int LIST_X = 8;
    private static final int LIST_Y = 20;
    private static final int LIST_WIDTH = 206;
    private static final int ROW_HEIGHT = 24;
    private static final int ROWS = 6;
    private static final int STOP_WIDTH = 44;

    private final Scrollbar scrollbar;
    private final List<AE2Button> stopButtons = new ArrayList<>();

    public RitualTerminalScreen(RitualTerminalMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        scrollbar = widgets.addScrollBar("scrollbar", Scrollbar.SMALL);
    }

    @Override
    protected void init() {
        super.init();
        stopButtons.clear();
        for (var i = 0; i < ROWS; i++) {
            var row = i;
            stopButtons.add(addRenderableWidget(new AE2Button(leftPos + LIST_X + LIST_WIDTH - STOP_WIDTH - 3,
                    topPos + LIST_Y + i * ROW_HEIGHT + 3, STOP_WIDTH, 18, OccultismText.TerminalStop.text(),
                    button -> {
                        var machine = getMachine(row);
                        if (machine != null) {
                            menu.stop(machine.pos());
                        }
                    })));
        }
        updateButtons();
    }

    private RitualTerminalMenu.@Nullable Machine getMachine(int row) {
        var index = scrollbar.getCurrentScroll() + row;
        var machines = menu.machines.list();
        return index < machines.size() ? machines.get(index) : null;
    }

    private void updateButtons() {
        for (var i = 0; i < stopButtons.size(); i++) {
            var machine = getMachine(i);
            stopButtons.get(i).visible = machine != null && machine.busy();
        }
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        scrollbar.setRange(0, Math.max(0, menu.machines.list().size() - ROWS), 1);
        updateButtons();
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        super.drawFG(guiGraphics, offsetX, offsetY, mouseX, mouseY);
        if (menu.machines.list().isEmpty()) {
            var text = menu.online ? OccultismText.TerminalEmpty : OccultismText.AltarOffline;
            guiGraphics.drawWordWrap(font, text.text(), LIST_X + 4, LIST_Y + 6, LIST_WIDTH - 8, 0x413F54);
            return;
        }
        for (var i = 0; i < ROWS; i++) {
            var machine = getMachine(i);
            if (machine == null) {
                break;
            }
            var y = LIST_Y + i * ROW_HEIGHT;
            guiGraphics.fill(LIST_X, y, LIST_X + LIST_WIDTH, y + ROW_HEIGHT - 1, 0x30000000);
            guiGraphics.renderItem(machine.icon().getReadOnlyStack(), LIST_X + 3, y + 3);
            var width = LIST_WIDTH - 26 - (machine.busy() ? STOP_WIDTH + 6 : 2);
            drawTrimmed(guiGraphics, machine.icon().getDisplayName(), y + 3, width, 0x413F54);
            drawTrimmed(guiGraphics, machine.problem().orElse(machine.status()), y + 13, width,
                    machine.problem().isPresent() ? 0xAA0000 : 0x606060);
        }
    }

    private void drawTrimmed(GuiGraphics guiGraphics, Component text, int y, int width, int color) {
        var string = text.getString();
        if (font.width(string) > width) {
            string = font.plainSubstrByWidth(string, width - font.width("...")) + "...";
        }
        guiGraphics.drawString(font, string, LIST_X + 23, y, color, false);
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        for (var i = 0; i < ROWS; i++) {
            var machine = getMachine(i);
            if (machine != null
                    && isHovering(LIST_X, LIST_Y + i * ROW_HEIGHT, LIST_WIDTH - STOP_WIDTH - 6, ROW_HEIGHT - 1, mouseX,
                            mouseY)) {
                var pos = machine.pos();
                var lines = new ArrayList<Component>();
                lines.add(machine.icon().getDisplayName());
                lines.add(machine.status());
                machine.problem().ifPresent(problem -> lines.add(problem.copy().withStyle(ChatFormatting.RED)));
                lines.add(Component.literal(pos.getX() + ", " + pos.getY() + ", " + pos.getZ())
                        .withStyle(Tooltips.MUTED_COLOR));
                drawTooltip(guiGraphics, mouseX, mouseY, lines);
                return;
            }
        }
        super.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
