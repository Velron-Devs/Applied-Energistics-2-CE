package appeng.resourcecells.compat.soul.client;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;

import appeng.init.client.InitScreens;
import appeng.resourcecells.compat.soul.SoulBroadcastMenu;
import appeng.resourcecells.compat.soul.SoulCollectorMenu;

/**
 * Only load this class if Industrial Foregoing Souls is installed.
 */
public final class SoulClientCompat {
    private SoulClientCompat() {
    }

    public static void init(IEventBus modEventBus) {
        modEventBus.addListener(SoulClientCompat::registerScreens);
        NeoForge.EVENT_BUS.addListener(BroadcastHighlightRenderer::render);
    }

    private static void registerScreens(RegisterMenuScreensEvent event) {
        InitScreens.register(event, SoulCollectorMenu.TYPE, SoulCollectorScreen::new, "/screens/soul_collector.json");
        InitScreens.register(event, SoulBroadcastMenu.TYPE, SoulBroadcastScreen::new, "/screens/soul_broadcast.json");
    }
}
