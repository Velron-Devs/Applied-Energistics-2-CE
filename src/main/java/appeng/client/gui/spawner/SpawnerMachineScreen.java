package appeng.client.gui.spawner;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.Icon;
import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.core.localization.SpawnerText;
import appeng.menu.spawner.SpawnerMachineMenu;

/**
 * Adds the buttons for the storage mode and the output sides.
 */
public class SpawnerMachineScreen<M extends SpawnerMachineMenu<?>> extends UpgradeableScreen<M> {
    private final SpawnerButton outputSides;

    public SpawnerMachineScreen(M menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);

        addToLeftToolbar(new SpawnerButton(
                () -> menu.exportToNetwork ? Icon.VIEW_MODE_STORED : Icon.AUTO_EXPORT_ON,
                menu::toggleExport)
                        .tooltip(() -> List.of(
                                SpawnerText.StorageMode.text(),
                                menu.exportToNetwork ? SpawnerText.StorageModeNetwork.text()
                                        : SpawnerText.StorageModeAdjacent.text())));

        outputSides = new SpawnerButton(() -> Icon.COG,
                () -> switchToScreen(new OutputSidesScreen<M, SpawnerMachineScreen<M>>(this)))
                        .tooltip(() -> List.of(SpawnerText.OutputSidesOpen.text()));
        addToLeftToolbar(outputSides);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        outputSides.setVisibility(!menu.exportToNetwork);
    }

    protected final void setStatus() {
        setTextContent("status", switch (menu.status) {
            case 1 -> SpawnerText.StatusWorking.text();
            case 2 -> SpawnerText.StatusNoPower.text();
            default -> SpawnerText.StatusIdle.text();
        });
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        // The generated background has no slots of its own
        if (style.getGeneratedBackground() != null) {
            for (var slot : menu.slots) {
                // Upgrade and toolbox slots are drawn by their panels, outside of the background
                if (slot.isActive() && slot.x >= 0 && slot.x < imageWidth) {
                    Icon.SLOT_BACKGROUND.getBlitter().dest(offsetX + slot.x - 1, offsetY + slot.y - 1)
                            .blit(guiGraphics);
                }
            }
        }
    }
}
