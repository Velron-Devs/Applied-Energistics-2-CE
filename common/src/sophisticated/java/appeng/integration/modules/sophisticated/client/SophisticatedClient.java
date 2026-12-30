package appeng.integration.modules.sophisticated.client;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.inventory.Slot;
import net.p3pp3rf1y.sophisticatedcore.client.gui.StorageScreenBase;
import net.p3pp3rf1y.sophisticatedcore.client.gui.UpgradeGuiManager;

import appeng.core.AppEng;
import appeng.integration.modules.sophisticated.RemoteUpgradeContainer;
import appeng.integration.modules.sophisticated.RemoteUpgradeItem;
import appeng.integration.modules.sophisticated.SophisticatedCompat;

public final class SophisticatedClient {
    private SophisticatedClient() {
    }

    /** Shift clicking a storage slot sends it to the network while a terminal or deposit tab is open. */
    static boolean shiftClickIntoNetwork(Screen current, double mouseX, double mouseY, int button) {
        if (button != 0 || !Screen.hasShiftDown() || !(current instanceof StorageScreenBase<?> screen)) {
            return false;
        }
        var menu = screen.getMenu();
        Slot slot = screen.findSlot(mouseX, mouseY);
        if (slot == null || !slot.hasItem() || !menu.getCarried().isEmpty()
                || !menu.isStorageInventorySlot(slot.index)
                || !(menu.getOpenContainer().orElse(null) instanceof RemoteUpgradeContainer container)
                || !container.getUpgradeWrapper().kind().acceptsSentSlots()
                || !container.getUpgradeWrapper().isEnabled()) {
            return false;
        }
        container.sendSlot(slot.index);
        return true;
    }

    static void setup() {
        SophisticatedCompat.UPGRADES.values().forEach(item -> ItemProperties.register(item.get(),
                AppEng.makeId("linked"),
                (stack, level, entity, seed) -> RemoteUpgradeItem.isLinked(stack) ? 1 : 0));
        UpgradeGuiManager.registerTab(RemoteUpgradeContainer.TYPE, RemoteUpgradeTab::new);
    }
}
