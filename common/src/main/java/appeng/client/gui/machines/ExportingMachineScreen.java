package appeng.client.gui.machines;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

import appeng.client.gui.Icon;
import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.spawner.OutputSidesScreen;
import appeng.client.gui.spawner.SpawnerButton;
import appeng.client.gui.style.ScreenStyle;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.MachinesText;
import appeng.core.localization.SpawnerText;
import appeng.menu.machines.ExportingMachineMenu;

/**
 * Adds the buttons for the output, and shows the progress by filling the silhouette of an item.
 */
public abstract class ExportingMachineScreen<M extends ExportingMachineMenu<?>> extends UpgradeableScreen<M> {
    private static final int PROGRESS_SIZE = 24;

    private final SpawnerButton outputSides;
    private final ItemStack progressItem;
    private final int progressX;
    private final int progressY;

    protected ExportingMachineScreen(M menu, Inventory playerInventory, Component title, ScreenStyle style,
            ItemStack progressItem, int progressX, int progressY) {
        super(menu, playerInventory, title, style);
        this.progressItem = progressItem;
        this.progressX = progressX;
        this.progressY = progressY;

        addToLeftToolbar(new SpawnerButton(
                () -> menu.autoExport ? Icon.AUTO_EXPORT_ON : Icon.AUTO_EXPORT_OFF, menu::toggleExport)
                .tooltip(() -> List.of(
                        ButtonToolTips.AutoExport.text(),
                        menu.autoExport ? ButtonToolTips.AutoExportOn.text() : ButtonToolTips.AutoExportOff.text())));

        outputSides = new SpawnerButton(() -> Icon.COG,
                () -> switchToScreen(new OutputSidesScreen<M, ExportingMachineScreen<M>>(this)))
                .tooltip(() -> List.of(SpawnerText.OutputSidesOpen.text()));
        addToLeftToolbar(outputSides);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        outputSides.setVisibility(menu.autoExport);
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        var filled = Math.min(PROGRESS_SIZE, PROGRESS_SIZE * menu.progress / Math.max(1, menu.duration));
        if (filled > 0) {
            var x = offsetX + progressX;
            var y = offsetY + progressY;
            guiGraphics.enableScissor(x, y + PROGRESS_SIZE - filled, x + PROGRESS_SIZE, y + PROGRESS_SIZE);
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(x, y, 0);
            guiGraphics.pose().scale(PROGRESS_SIZE / 16f, PROGRESS_SIZE / 16f, 1);
            guiGraphics.renderItem(progressItem, 0, 0);
            guiGraphics.pose().popPose();
            guiGraphics.disableScissor();
        }
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        if (isHovering(progressX, progressY, PROGRESS_SIZE, PROGRESS_SIZE, mouseX, mouseY)) {
            var energy = MachinesText.EnergyStored.text(String.format("%,d", menu.energy),
                    String.format("%,d", menu.getMaxEnergy()));
            var progress = Component.literal(100 * menu.progress / Math.max(1, menu.duration) + "%");
            drawTooltip(guiGraphics, mouseX, mouseY, menu.online ? List.of(progress, energy)
                    : List.of(MachinesText.Offline.text(), energy));
        } else {
            super.renderTooltip(guiGraphics, mouseX, mouseY);
        }
    }
}
