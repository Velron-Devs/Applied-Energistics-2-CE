package appeng.integration.modules.occultism.client;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;

import appeng.api.client.AEKeyRendering;
import appeng.init.client.InitScreens;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.MobSoulKeyType;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.SoulAltarMenu;
import appeng.items.storage.BasicStorageCell;

/**
 * Only load this class if the integration is active.
 */
public final class OccultismClient {
    private OccultismClient() {
    }

    public static void init(IEventBus modEventBus) {
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event, SoulAltarMenu.TYPE,
                SoulAltarScreen::new, "/screens/soul_reliquary.json"));
        modEventBus.addListener((RegisterColorHandlersEvent.Block event) -> event.register(
                (state, level, pos, tintIndex) -> OccultismContent.ANIMA_COLOR, OccultismContent.ANIMA_GLYPH.get()));
        modEventBus.addListener((RegisterColorHandlersEvent.Item event) -> {
            event.register((stack, tintIndex) -> tintIndex == 0 ? OccultismContent.ANIMA_COLOR : -1,
                    OccultismContent.ANIMA_CHALK, OccultismContent.IMPURE_ANIMA_CHALK, OccultismContent.ANIMA_ALLOY);
            for (var cell : OccultismContent.CELLS.values()) {
                event.register(BasicStorageCell::getColor, cell);
            }
        });
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> AltarRangeView.tick());
    }

    public static void registerKeyRendering() {
        AEKeyRendering.register(MobSoulKeyType.INSTANCE, MobSoulKey.class, new MobSoulRenderHandler());
    }
}
