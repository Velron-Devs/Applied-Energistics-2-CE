/*
 * The import and export card screen is based on AE2 Import Export Card by Ultramega (MIT License).
 */
package appeng.client.gui.me.wireless;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;

import appeng.api.config.FuzzyMode;
import appeng.api.config.Settings;
import appeng.api.upgrades.Upgrades;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.implementations.AESubScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.SettingToggleButton;
import appeng.client.gui.widgets.UpgradesPanel;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import appeng.menu.me.wireless.TransferCardMenu;
import appeng.menu.slot.FakeSlot;
import appeng.menu.slot.OptionalFakeSlot;
import appeng.wireless.TransferCards;

/**
 * Filter and inventory slot selection of the import and export cards. Clicking a slot of the inventory with an empty
 * cursor selects it, right-clicking clears it.
 */
public class TransferCardScreen extends AEBaseScreen<TransferCardMenu> {
    private final SettingToggleButton<FuzzyMode> fuzzyMode;
    private Slot pressedSlot;
    private boolean draggedSlot;

    public TransferCardScreen(TransferCardMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
        AESubScreen.addBackButton(menu, "back", widgets);
        widgets.add("upgrades", new UpgradesPanel(menu.getSlots(SlotSemantics.UPGRADE), this::getCompatibleUpgrades));
        fuzzyMode = new SettingToggleButton<>(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL,
                (button, backwards) -> menu.cycleFuzzyMode(backwards));
        addToLeftToolbar(fuzzyMode);
        widgets.addButton("select_inventory", Component.literal("*"),
                () -> selectRange(Inventory.getSelectionSize(), Inventory.INVENTORY_SIZE));
        widgets.addButton("select_hotbar", Component.literal("*"),
                () -> selectRange(0, Inventory.getSelectionSize()));

        var importing = menu.getKind() == TransferCards.Kind.IMPORT;
        setTextContent(TEXT_ID_DIALOG_TITLE,
                (importing ? AEItems.IMPORT_CARD : AEItems.EXPORT_CARD).asItem().getDescription());
        setTextContent("hint",
                (importing ? GuiText.TransferCardImportHint : GuiText.TransferCardExportHint).text());
    }

    // Shift-clicking the button clears the slots instead
    private void selectRange(int start, int end) {
        for (int i = start; i < end; i++) {
            if (hasShiftDown()) {
                menu.clearSlot(i);
            } else {
                menu.cycleSlot(i);
            }
        }
    }

    private List<Component> getCompatibleUpgrades() {
        var list = new ArrayList<Component>();
        list.add(GuiText.CompatibleUpgrades.text());
        list.addAll(Upgrades.getTooltipLinesForMachine(menu.getUpgrades().getUpgradableItem()));
        return list;
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        fuzzyMode.set(menu.fuzzyMode);
        fuzzyMode.setVisibility(menu.getUpgrades().isInstalled(AEItems.FUZZY_CARD));
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);
        for (var slot : menu.slots) {
            if (!(slot instanceof OptionalFakeSlot) && (slot instanceof FakeSlot
                    || menu.getInventoryIndex(slot) != -1)) {
                Icon.SLOT_BACKGROUND.getBlitter().dest(offsetX + slot.x - 1, offsetY + slot.y - 1).blit(guiGraphics);
            }
        }
    }

    @Override
    public void renderSlot(GuiGraphics guiGraphics, Slot slot) {
        super.renderSlot(guiGraphics, slot);

        String marker = null;
        if (menu.getKind() == TransferCards.Kind.EXPORT && slot instanceof FakeSlot fake && fake.isSlotEnabled()) {
            // The number that inventory slots refer to
            marker = String.valueOf(menu.getSlots(SlotSemantics.CONFIG).indexOf(slot) + 1);
        } else {
            int selection = menu.getSelection(menu.getInventoryIndex(slot));
            if (selection > 0) {
                marker = menu.getKind() == TransferCards.Kind.IMPORT ? "✔" : String.valueOf(selection);
            }
        }

        if (marker != null) {
            var pose = guiGraphics.pose();
            pose.pushPose();
            pose.translate(slot.x + 16, slot.y, 300);
            pose.scale(0.5f, 0.5f, 1);
            guiGraphics.drawString(font, marker, -font.width(marker), 0, 0x55FF55, true);
            pose.popPose();
        }
    }

    private Slot inventorySlotAt(double x, double y) {
        for (var slot : menu.slots) {
            if (menu.getInventoryIndex(slot) != -1 && isHovering(slot.x, slot.y, 16, 16, x, y)) {
                return slot;
            }
        }
        return null;
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        pressedSlot = null;
        if ((button == 0 || button == 1) && menu.getCarried().isEmpty() && !hasShiftDown()) {
            pressedSlot = inventorySlotAt(x, y);
            draggedSlot = false;
            if (pressedSlot != null) {
                return true;
            }
        }
        return super.mouseClicked(x, y, button);
    }

    // Dragging still picks the item up, e.g. to move an upgrade card
    @Override
    public boolean mouseDragged(double x, double y, int button, double dragX, double dragY) {
        if (pressedSlot != null) {
            if (!draggedSlot && inventorySlotAt(x, y) != pressedSlot) {
                draggedSlot = true;
                slotClicked(pressedSlot, pressedSlot.index, button, ClickType.PICKUP);
            }
            return true;
        }
        return super.mouseDragged(x, y, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double x, double y, int button) {
        if (pressedSlot != null) {
            if (!draggedSlot && inventorySlotAt(x, y) == pressedSlot) {
                if (button == 0) {
                    menu.cycleSlot(menu.getInventoryIndex(pressedSlot));
                } else {
                    menu.clearSlot(menu.getInventoryIndex(pressedSlot));
                }
            }
            pressedSlot = null;
            return true;
        }
        return super.mouseReleased(x, y, button);
    }
}
