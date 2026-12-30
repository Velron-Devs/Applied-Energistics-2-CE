/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.integration.modules.mekanism.multiplier;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

import appeng.init.client.InitScreens;

/**
 * Client only registrations.
 */
public final class MultiplierClient {
    private MultiplierClient() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener((RegisterMenuScreensEvent event) -> {
            InitScreens.<CrystalMultiplierMenu, CrystalMultiplierScreen>register(event, CrystalMultiplierMenu.TYPE,
                    CrystalMultiplierScreen::new, "/screens/crystal_multiplier.json");
            InitScreens.<CrystalProcessingMenu, CrystalProcessingScreen>register(event, CrystalProcessingMenu.TYPE,
                    CrystalProcessingScreen::new, "/screens/crystal_processing_machine.json");
            InitScreens.<CrystalCraftingMenu, CrystalCraftingScreen>register(event, CrystalCraftingMenu.TYPE,
                    CrystalCraftingScreen::new, "/screens/crystal_crafting_machine.json");
        });
    }
}
