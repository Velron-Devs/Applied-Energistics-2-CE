package appeng.integration.modules.occultism.client;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.Icon;
import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AE2Button;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.machine.SpiritMachineBlockEntity;
import appeng.integration.modules.occultism.machine.SpiritMachineMenu;

public class SpiritMachineScreen extends UpgradeableScreen<SpiritMachineMenu> {
    private static final int BAR_X = 67;
    private static final int BAR_Y = 48;
    private static final int BAR_WIDTH = 42;
    private static final int BAR_HEIGHT = 6;

    private final AE2Button output;
    private final AE2Button enabled;

    public SpiritMachineScreen(SpiritMachineMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        // All of the machines share this screen
        setTextContent(TEXT_ID_DIALOG_TITLE,
                title.getString().isEmpty() ? menu.getHost().getBlockState().getBlock().getName() : title);
        output = widgets.addButton("output", Component.empty(), () -> {
            var modes = SpiritMachineBlockEntity.Output.values();
            menu.setOutput(modes[(menu.output.ordinal() + 1) % modes.length]);
        });
        output.setTooltip(Tooltip.create(OccultismText.MachineOutputHint.text()));
        enabled = widgets.addButton("enabled", Component.empty(), () -> menu.setEnabled(!menu.enabled));
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        output.setMessage(menu.output.getText().text());
        enabled.setMessage((menu.enabled ? OccultismText.MachineOn : OccultismText.MachineOff).text());

        var spirit = menu.getHost().getSpirit();
        setTextContent("spirit", spirit == null ? Component.empty()
                : OccultismText.ChamberSpirit.text(spirit.getDisplayName()));
        setTextContent("speed", spirit == null || menu.status == SpiritMachineBlockEntity.Status.WRONG_SPIRIT
                ? Component.empty()
                : menu.ticksPerOperation > 1
                        ? OccultismText.MachineSpeed.text(menu.itemsPerOperation, menu.ticksPerOperation)
                        : OccultismText.MachineSpeedInstant.text(
                                menu.itemsPerOperation * SpiritMachineBlockEntity.INSTANT_OPERATIONS));
        var status = menu.status.getText().text();
        setTextContent("status", menu.status.isProblem() ? status.withStyle(ChatFormatting.RED) : status);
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

        var x = offsetX + BAR_X;
        var y = offsetY + BAR_Y;
        guiGraphics.fill(x, y, x + BAR_WIDTH, y + BAR_HEIGHT, 0xFF413F54);
        // One that is instant never shows any progress
        var progress = menu.status != SpiritMachineBlockEntity.Status.WORKING ? 0
                : menu.workTotal <= 1 ? 1 : Math.min(1, menu.workTicks / (float) menu.workTotal);
        guiGraphics.fill(x + 1, y + 1, x + 1 + (int) ((BAR_WIDTH - 2) * progress), y + BAR_HEIGHT - 1, 0xFF9D8CFF);
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        if (isHovering(BAR_X, BAR_Y, BAR_WIDTH, BAR_HEIGHT, mouseX, mouseY)) {
            drawTooltip(guiGraphics, mouseX, mouseY,
                    List.of(OccultismText.MachineProcessed.text(menu.processed)));
            return;
        }
        super.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
