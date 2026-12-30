package appeng.integration.modules.sophisticated.client;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.gui.screens.MenuScreens;
import net.p3pp3rf1y.sophisticatedcore.client.gui.StorageScreenBase;

import appeng.client.gui.me.common.MEStorageScreen;
import appeng.client.gui.me.items.CraftingTermScreen;
import appeng.init.client.InitScreens;
import appeng.integration.modules.sophisticated.RemoteCraftingTermMenu;
import appeng.integration.modules.sophisticated.RemoteMenus;
import appeng.menu.me.common.MEStorageMenu;

public final class SophisticatedClientInit {
    private SophisticatedClientInit() {
    }

    public static void init() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof StorageScreenBase<?>) {
                ScreenMouseEvents.allowMouseClick(screen).register((current, mouseX, mouseY,
                        button) -> !SophisticatedClient.shiftClickIntoNetwork(current, mouseX, mouseY, button));
            }
        });
        InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(MenuScreens::register,
                RemoteMenus.TERMINAL, MEStorageScreen::new, "/screens/terminals/terminal.json");
        InitScreens.<RemoteCraftingTermMenu, CraftingTermScreen<RemoteCraftingTermMenu>>register(MenuScreens::register,
                RemoteMenus.CRAFTING, CraftingTermScreen::new, "/screens/terminals/crafting_terminal.json");
        SophisticatedClient.setup();
    }
}
