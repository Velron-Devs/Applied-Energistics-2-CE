package appeng.client.gui.implementations;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.Icon;
import appeng.client.gui.style.PaletteColor;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.PageButton;
import appeng.client.gui.widgets.ProgressBar;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.MegaMolecularAssemblerMenu;

/**
 * Shows one job at a time with buttons to go through them.
 */
public class MegaMolecularAssemblerScreen extends UpgradeableScreen<MegaMolecularAssemblerMenu> {
    private static final int GRID_SIZE = 9;

    private final ProgressBar progressBar;
    private final PageButton previous;
    private final PageButton next;

    public MegaMolecularAssemblerScreen(
            MegaMolecularAssemblerMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
        progressBar = new ProgressBar(menu, style.getImage("progressBar"), ProgressBar.Direction.VERTICAL);
        widgets.add("progressBar", progressBar);

        previous = new PageButton(
                Icon.ARROW_LEFT, GuiText.PreviousCraftingJob.text(), () -> menu.setPage(menu.page - 1));
        next = new PageButton(
                Icon.ARROW_RIGHT, GuiText.NextCraftingJob.text(), () -> menu.setPage(menu.page + 1));
        addToLeftToolbar(next);
        addToLeftToolbar(previous);
    }

    @Override
    protected void init() {
        super.init();

        // Every job's grid and output sit where the first job's do; only the current page's slots are enabled.
        // The style can only place the grid semantic as one 3-column grid, which would stack the jobs below each other.
        var grid = menu.getSlots(SlotSemantics.MACHINE_CRAFTING_GRID);
        for (var i = GRID_SIZE; i < grid.size(); i++) {
            var first = grid.get(i % GRID_SIZE);
            grid.get(i).x = first.x;
            grid.get(i).y = first.y;
        }
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        previous.setVisibility(menu.page > 0);
        next.setVisibility(menu.page < menu.getThreadCount() - 1);
        progressBar.setFullMsg(Component.literal(menu.getCurrentProgress() + "%"));
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        super.drawFG(guiGraphics, offsetX, offsetY, mouseX, mouseY);
        guiGraphics.drawString(
                font,
                GuiText.CraftingJob.text(menu.page + 1, menu.getThreadCount()),
                8,
                18,
                style.getColor(PaletteColor.DEFAULT_TEXT_COLOR).toARGB(),
                false);
    }
}
