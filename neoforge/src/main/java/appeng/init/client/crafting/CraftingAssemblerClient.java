package appeng.init.client.crafting;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

import appeng.client.gui.crafting.CraftingAssemblerScreen;
import appeng.init.client.InitScreens;
import appeng.menu.crafting.CraftingAssemblerMenu;

/**
 * Client only: the screen uses the texture of the molecular assembler.
 */
public final class CraftingAssemblerClient {
    private CraftingAssemblerClient() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event,
                CraftingAssemblerMenu.TYPE, CraftingAssemblerScreen::new, "/screens/crafting_assembler.json"));
    }
}
