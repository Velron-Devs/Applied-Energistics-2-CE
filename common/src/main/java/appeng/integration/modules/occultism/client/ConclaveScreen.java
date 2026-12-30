package appeng.integration.modules.occultism.client;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AmountFormat;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AE2Button;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.conclave.ConclaveMenu;

public class ConclaveScreen extends AEBaseScreen<ConclaveMenu> {
    private static final int X = 8;
    private static final int WIDTH = 204;
    private static final int LIST_Y = 64;
    private static final int COLUMN_WIDTH = WIDTH / 2;
    private static final int ROW_HEIGHT = 20;
    private static final int PROBLEM_Y = 126;
    private static final int LINE_HEIGHT = 10;

    private static final int TEXT_COLOR = 0x413F54;
    private static final int GOOD_COLOR = 0x1E6B2E;
    private static final int BAD_COLOR = 0xAA0000;

    private final AE2Button summon;
    private final AE2Button takeSigil;

    public ConclaveScreen(ConclaveMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
        summon = widgets.addButton("summon", Component.empty(), () -> {
            if (menu.getHost().getPact() == null) {
                menu.summon();
            } else {
                menu.dismiss();
            }
        });
        takeSigil = widgets.addButton("takeSigil", OccultismText.ConclaveTakeSigil.text(), menu::takeSigil);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        var throne = menu.getHost();
        var called = throne.getPact() != null;
        summon.setMessage((called ? OccultismText.ConclaveDismiss : OccultismText.ConclaveSummon).text());
        summon.active = called || menu.state.ready();
        takeSigil.active = !throne.getSigil().isEmpty();
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        super.drawFG(guiGraphics, offsetX, offsetY, mouseX, mouseY);
        var throne = menu.getHost();
        var demon = throne.getPact() != null ? throne.getPact() : throne.getSigilDemon();
        guiGraphics.fill(X, 20, X + WIDTH, 60, 0x30000000);
        if (demon != null) {
            guiGraphics.renderItem(throne.getSigil(), X + 3, 22);
            guiGraphics.drawString(font, demon.getDisplayName().copy().withStyle(ChatFormatting.BOLD)
                    .withStyle(style -> style.withColor(TEXT_COLOR)), X + 24, 22, TEXT_COLOR, false);
            guiGraphics.drawString(font, demon.getRank().getDisplayName(), X + 24, 31, 0x606060, false);
            drawLines(guiGraphics, demon.getBoon(), 41, TEXT_COLOR);
        }

        var requirements = menu.state.requirements();
        for (var i = 0; i < requirements.size(); i++) {
            var requirement = requirements.get(i);
            var what = requirement.stack().what();
            var x = X + i % 2 * COLUMN_WIDTH;
            var y = LIST_Y + i / 2 * ROW_HEIGHT;
            AEKeyRendering.drawInGui(minecraft, guiGraphics, x + 2, y, what);
            guiGraphics.drawString(font,
                    what.formatAmount(requirement.stored(), AmountFormat.SLOT) + " / " + requirement.stack().amount(),
                    x + 22, y + 5, requirement.isMet() ? GOOD_COLOR : BAD_COLOR, false);
        }
        var lineY = LIST_Y;
        for (var line : menu.state.lines()) {
            lineY = drawLines(guiGraphics, line, lineY, TEXT_COLOR) + 3;
        }
        menu.state.problem().ifPresent(problem -> drawLines(guiGraphics, problem, PROBLEM_Y, BAD_COLOR));
    }

    private int drawLines(GuiGraphics guiGraphics, Component text, int y, int color) {
        for (var line : font.split(text, WIDTH - 4)) {
            guiGraphics.drawString(font, line, X + 2, y, color, false);
            y += LINE_HEIGHT;
        }
        return y;
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        var requirements = menu.state.requirements();
        for (var i = 0; i < requirements.size(); i++) {
            if (isHovering(X + i % 2 * COLUMN_WIDTH, LIST_Y + i / 2 * ROW_HEIGHT, COLUMN_WIDTH, 16, mouseX, mouseY)) {
                drawTooltip(guiGraphics, mouseX, mouseY,
                        AEKeyRendering.getTooltip(requirements.get(i).stack().what()));
                return;
            }
        }
        super.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
