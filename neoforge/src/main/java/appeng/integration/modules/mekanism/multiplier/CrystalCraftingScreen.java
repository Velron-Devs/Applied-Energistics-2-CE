/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.integration.modules.mekanism.multiplier;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.IconButton;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.localization.MultiplierText;

public class CrystalCraftingScreen extends AEBaseScreen<CrystalCraftingMenu> {
    private final ToggleButton lock;
    private final ToggleButton autoInput;
    private final IconButton slotLimit;

    public CrystalCraftingScreen(CrystalCraftingMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        setTextContent(TEXT_ID_DIALOG_TITLE, title);

        lock = new ToggleButton(Icon.LOCKED, Icon.UNLOCKED, state -> menu.toggleLock());
        lock.setTooltipOn(List.of(MultiplierText.RecipeLock.text(), MultiplierText.RecipeLocked.text()));
        lock.setTooltipOff(List.of(MultiplierText.RecipeLock.text(), MultiplierText.RecipeUnlocked.text()));
        addToLeftToolbar(lock);

        autoInput = new ToggleButton(Icon.AUTO_EXPORT_ON, Icon.AUTO_EXPORT_OFF, state -> menu.toggleAutoInput());
        autoInput.setTooltipOn(List.of(MultiplierText.AutoInput.text(), MultiplierText.AutoInputOn.text()));
        autoInput.setTooltipOff(List.of(MultiplierText.AutoInput.text(), MultiplierText.AutoInputOff.text()));
        addToLeftToolbar(autoInput);

        slotLimit = new IconButton(button -> menu.cycleSlotLimit()) {
            @Override
            protected Icon getIcon() {
                return Icon.COG;
            }
        };
        addToLeftToolbar(slotLimit);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        lock.setState(menu.locked);
        autoInput.setState(menu.autoInput);
        slotLimit.setMessage(MultiplierText.SlotLimit.text(menu.slotLimit));
        setTextContent("limit", MultiplierText.SlotLimit.text(menu.slotLimit));
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        // The generated background has no slots of its own
        for (var slot : menu.slots) {
            if (slot.isActive()) {
                Icon.SLOT_BACKGROUND.getBlitter().dest(offsetX + slot.x - 1, offsetY + slot.y - 1).blit(guiGraphics);
            }
        }
    }
}
