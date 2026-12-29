package appeng.client.gui.machines;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AEFluidKey;
import appeng.client.gui.style.ScreenStyle;
import appeng.core.localization.MachinesText;
import appeng.menu.machines.BrewingMachineMenu;

public class BrewingMachineScreen extends ExportingMachineScreen<BrewingMachineMenu> {
    private static final int WATER_X = 16;
    private static final int WATER_Y = 18;
    private static final int WATER_WIDTH = 16;
    private static final int WATER_HEIGHT = 72;

    public BrewingMachineScreen(BrewingMachineMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style, new ItemStack(Items.BREWING_STAND), 86, 43);
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        var x = offsetX + WATER_X;
        var y = offsetY + WATER_Y;
        guiGraphics.enableScissor(x, y, x + WATER_WIDTH, y + WATER_HEIGHT);
        for (var row = 0; row < WATER_HEIGHT; row += 16) {
            AEKeyRendering.drawInGui(minecraft, guiGraphics, x, y + row, AEFluidKey.of(Fluids.WATER));
        }
        guiGraphics.disableScissor();
        // The scale of the tank
        for (var mark = 5; mark < WATER_HEIGHT; mark += 9) {
            guiGraphics.fill(x, y + mark, x + 4, y + mark + 1, 0xfff2f2f2);
        }
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        if (isHovering(WATER_X, WATER_Y, WATER_WIDTH, WATER_HEIGHT, mouseX, mouseY)) {
            drawTooltip(guiGraphics, mouseX, mouseY,
                    List.of(MachinesText.BrewingWater.text(), MachinesText.BrewingWaterHint.text()));
        } else {
            super.renderTooltip(guiGraphics, mouseX, mouseY);
        }
    }
}
