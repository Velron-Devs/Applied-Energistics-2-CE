package appeng.client.gui.machines;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;

import appeng.client.gui.Icon;

/** The upgrade slots in the column right of the screen. */
final class UpgradePanel {
    private UpgradePanel() {
    }

    private static boolean upgradeSlot(Slot slot) {
        return slot.x == 180 && slot.isActive();
    }

    static int height(AbstractContainerMenu menu) {
        int count = (int) menu.slots.stream().filter(UpgradePanel::upgradeSlot).count();
        return count == 0 ? 0 : count * 18 + 8;
    }

    static void drawSlots(GuiGraphics graphics, AbstractContainerMenu menu, int left, int top) {
        for (var slot : menu.slots) {
            if (upgradeSlot(slot)) {
                Icon.SLOT_BACKGROUND.getBlitter().dest(left + slot.x - 1, top + slot.y - 1).blit(graphics);
                if (!slot.hasItem()) {
                    Icon.BACKGROUND_UPGRADE.getBlitter().dest(left + slot.x, top + slot.y).blit(graphics);
                }
            }
        }
    }
}
