package appeng.integration.modules.sophisticated.client;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

import appeng.client.gui.me.common.MEStorageScreen;
import appeng.client.gui.me.items.CraftingTermScreen;
import appeng.init.client.InitScreens;
import appeng.integration.modules.sophisticated.RemoteCraftingTermMenu;
import appeng.integration.modules.sophisticated.RemoteMenus;
import appeng.menu.me.common.MEStorageMenu;

public final class SophisticatedClientInit {
    private SophisticatedClientInit() {
    }

    public static void init(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener((ScreenEvent.MouseButtonPressed.Pre event) -> {
            if (SophisticatedClient.shiftClickIntoNetwork(event.getScreen(), event.getMouseX(), event.getMouseY(),
                    event.getButton())) {
                event.setCanceled(true);
            }
        });
        modEventBus.addListener((RegisterMenuScreensEvent event) -> {
            InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(event, RemoteMenus.TERMINAL,
                    MEStorageScreen::new, "/screens/terminals/terminal.json");
            InitScreens.<RemoteCraftingTermMenu, CraftingTermScreen<RemoteCraftingTermMenu>>register(event,
                    RemoteMenus.CRAFTING, CraftingTermScreen::new, "/screens/terminals/crafting_terminal.json");
        });
        modEventBus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(SophisticatedClient::setup));
    }
}
