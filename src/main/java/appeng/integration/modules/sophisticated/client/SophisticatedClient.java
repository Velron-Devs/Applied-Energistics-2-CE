package appeng.integration.modules.sophisticated.client;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.item.ItemProperties;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

import net.p3pp3rf1y.sophisticatedcore.client.gui.StorageScreenBase;
import net.p3pp3rf1y.sophisticatedcore.client.gui.UpgradeGuiManager;

import appeng.client.gui.me.common.MEStorageScreen;
import appeng.client.gui.me.items.CraftingTermScreen;
import appeng.core.AppEng;
import appeng.init.client.InitScreens;
import appeng.integration.modules.sophisticated.RemoteCraftingTermMenu;
import appeng.integration.modules.sophisticated.RemoteMenus;
import appeng.integration.modules.sophisticated.RemoteUpgradeContainer;
import appeng.integration.modules.sophisticated.RemoteUpgradeItem;
import appeng.integration.modules.sophisticated.SophisticatedCompat;
import appeng.menu.me.common.MEStorageMenu;

public final class SophisticatedClient {
    private SophisticatedClient() {
    }

    /** Shift clicking a storage slot sends it to the network while a terminal or deposit tab is open. */
    private static void shiftClickIntoNetwork(ScreenEvent.MouseButtonPressed.Pre event) {
        if (event.getButton() != 0 || !Screen.hasShiftDown()
                || !(event.getScreen() instanceof StorageScreenBase<?> screen)) {
            return;
        }
        var menu = screen.getMenu();
        var slot = screen.getSlotUnderMouse();
        if (slot == null || !slot.hasItem() || !menu.getCarried().isEmpty()
                || !menu.isStorageInventorySlot(slot.index)
                || !(menu.getOpenContainer().orElse(null) instanceof RemoteUpgradeContainer container)
                || !container.getUpgradeWrapper().kind().acceptsSentSlots()
                || !container.getUpgradeWrapper().isEnabled()) {
            return;
        }
        container.sendSlot(slot.index);
        event.setCanceled(true);
    }

    public static void init(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(SophisticatedClient::shiftClickIntoNetwork);
        modEventBus.addListener((RegisterMenuScreensEvent event) -> {
            InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(event, RemoteMenus.TERMINAL.get(),
                    MEStorageScreen::new, "/screens/terminals/terminal.json");
            InitScreens.<RemoteCraftingTermMenu, CraftingTermScreen<RemoteCraftingTermMenu>>register(event,
                    RemoteMenus.CRAFTING.get(), CraftingTermScreen::new,
                    "/screens/terminals/crafting_terminal.json");
        });
        modEventBus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(() -> {
            SophisticatedCompat.UPGRADES.values().forEach(item -> ItemProperties.register(item.get(),
                    AppEng.makeId("linked"),
                    (stack, level, entity, seed) -> RemoteUpgradeItem.isLinked(stack) ? 1 : 0));
            registerTabs();
        }));
    }

    private static void registerTabs() {
        UpgradeGuiManager.registerTab(RemoteUpgradeContainer.TYPE, RemoteUpgradeTab::new);
    }
}
