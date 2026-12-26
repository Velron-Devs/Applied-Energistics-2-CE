package appeng.client.gui.implementations;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.config.FuzzyMode;
import appeng.api.config.Settings;
import appeng.api.stacks.GenericStack;
import appeng.client.gui.Icon;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.IconButton;
import appeng.client.gui.widgets.ServerSettingToggleButton;
import appeng.client.gui.widgets.SettingToggleButton;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.ReplenisherMenu;

public class ReplenisherScreen extends UpgradeableScreen<ReplenisherMenu> {

    private final SettingToggleButton<FuzzyMode> fuzzyMode;
    private final KeepExcessButton keepExcess;

    public ReplenisherScreen(ReplenisherMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);

        this.fuzzyMode = new ServerSettingToggleButton<>(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        addToLeftToolbar(this.fuzzyMode);
        this.keepExcess = new KeepExcessButton();
        addToLeftToolbar(this.keepExcess);

        widgets.addOpenPriorityButton();
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();

        this.fuzzyMode.set(menu.getFuzzyMode());
        this.fuzzyMode.setVisibility(menu.hasUpgrade(AEItems.FUZZY_CARD));
        this.keepExcess.setMessage(menu.keepExcess ? GuiText.ReplenisherKeepExcess.text()
                : GuiText.ReplenisherReturnExcess.text());
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        // The background is generated, so the slots need to be drawn here
        for (var semantic : List.of(SlotSemantics.CONFIG, SlotSemantics.STORAGE, SlotSemantics.PLAYER_INVENTORY,
                SlotSemantics.PLAYER_HOTBAR)) {
            for (var slot : menu.getSlots(semantic)) {
                Icon.SLOT_BACKGROUND.getBlitter()
                        .dest(offsetX + slot.x - 1, offsetY + slot.y - 1)
                        .blit(guiGraphics);
            }
        }
    }

    @Override
    public boolean mouseClicked(double xCoord, double yCoord, int btn) {
        // Middle-click on a configured slot allows the amount to be entered directly
        if (minecraft.options.keyPickItem.matchesMouse(btn)) {
            var slot = findSlot(xCoord, yCoord);
            var configSlots = menu.getSlots(SlotSemantics.CONFIG);
            var index = slot != null ? configSlots.indexOf(slot) : -1;
            if (index != -1) {
                var stack = GenericStack.fromItemStack(slot.getItem());
                if (stack != null) {
                    switchToScreen(new ReplenisherAmountScreen(this, stack,
                            amount -> menu.setAmount(index, amount)));
                }
                return true;
            }
        }

        return super.mouseClicked(xCoord, yCoord, btn);
    }

    @Override
    protected List<Component> getTooltipFromContainerItem(net.minecraft.world.item.ItemStack stack) {
        var lines = super.getTooltipFromContainerItem(stack);
        if (hoveredSlot != null && menu.getSlots(SlotSemantics.CONFIG).contains(hoveredSlot)) {
            lines = new ArrayList<>(lines);
            lines.add(GuiText.ReplenisherSetAmountHint.text().copy()
                    .withStyle(net.minecraft.ChatFormatting.DARK_GRAY));
        }
        return lines;
    }

    private class KeepExcessButton extends IconButton {
        KeepExcessButton() {
            super(btn -> menu.toggleKeepExcess());
        }

        @Override
        protected Icon getIcon() {
            return menu.keepExcess ? Icon.ACCESS_WRITE : Icon.ACCESS_READ_WRITE;
        }
    }
}
