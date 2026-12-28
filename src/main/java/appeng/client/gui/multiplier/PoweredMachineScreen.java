/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.client.gui.multiplier;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.client.gui.Icon;
import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.ServerSettingToggleButton;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.definitions.AEItems;
import appeng.core.localization.MultiplierText;
import appeng.blockentity.multiplier.PoweredMachineBlockEntity;
import appeng.menu.multiplier.PoweredMachineMenu;

public class PoweredMachineScreen<M extends PoweredMachineMenu<?>> extends UpgradeableScreen<M> {
    private final ToggleButton storageMode;
    private final ServerSettingToggleButton<RedstoneMode> redstoneMode;

    public PoweredMachineScreen(M menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);

        storageMode = new ToggleButton(Icon.AUTO_EXPORT_ON, Icon.AUTO_EXPORT_OFF, state -> menu.toggleStorageMode());
        storageMode.setTooltipOn(List.of(MultiplierText.StorageMode.text(), MultiplierText.PushToSides.text()));
        storageMode.setTooltipOff(List.of(MultiplierText.StorageMode.text(), MultiplierText.StoreInNetwork.text()));
        addToLeftToolbar(storageMode);

        redstoneMode = new ServerSettingToggleButton<>(Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
        addToLeftToolbar(redstoneMode);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        storageMode.setState(menu.pushesToSides);
        redstoneMode.set(menu.getRedStoneMode());
        redstoneMode.setVisibility(menu.hasUpgrade(AEItems.REDSTONE_CARD));
        setTextContent("status", statusText());
        setTextContent("power", MultiplierText.PowerDraw.text(menu.powerDraw));
    }

    protected Component statusText() {
        MutableComponent text = switch (menu.status) {
            case PoweredMachineBlockEntity.STATUS_WORKING -> MultiplierText.StatusWorking.text();
            case PoweredMachineBlockEntity.STATUS_NO_POWER -> MultiplierText.StatusNoPower.text();
            case PoweredMachineBlockEntity.STATUS_OUTPUT_FULL -> MultiplierText.StatusOutputFull.text();
            case PoweredMachineBlockEntity.STATUS_REDSTONE -> MultiplierText.StatusRedstone.text();
            default -> MultiplierText.StatusIdle.text();
        };
        return text.withStyle(menu.status == PoweredMachineBlockEntity.STATUS_WORKING ? ChatFormatting.DARK_BLUE
                : ChatFormatting.DARK_GRAY);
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
