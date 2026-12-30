/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.integration.modules.mekanism.multiplier;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.style.ScreenStyle;
import appeng.menu.SlotSemantics;

public class CrystalProcessingScreen extends PoweredMachineScreen<CrystalProcessingMenu> {
    public CrystalProcessingScreen(CrystalProcessingMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        setTextContent(TEXT_ID_DIALOG_TITLE, title);
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        var inputs = menu.getSlots(SlotSemantics.MACHINE_INPUT);
        for (int column = 0; column < inputs.size(); column++) {
            var slot = inputs.get(column);
            int percent = (int) (menu.progress >> (7 * column) & 0x7F);
            int x = offsetX + slot.x + 5;
            int y = offsetY + slot.y + 19;
            guiGraphics.fill(x, y, x + 6, y + 14, 0xFF8B8B8B);
            guiGraphics.fill(x, y, x + 6, y + 14 * percent / 100, 0xFF3F76E4);
        }
    }
}
