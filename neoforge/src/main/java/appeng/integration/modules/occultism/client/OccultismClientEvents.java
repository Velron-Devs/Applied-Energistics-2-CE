package appeng.integration.modules.occultism.client;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import appeng.init.client.InitScreens;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.SoulAltarMenu;
import appeng.integration.modules.occultism.chamber.RitualChamberMenu;
import appeng.integration.modules.occultism.conclave.ConclaveMenu;
import appeng.integration.modules.occultism.machine.LampWardenMenu;
import appeng.integration.modules.occultism.machine.SpiritMachineMenu;
import appeng.integration.modules.occultism.summoner.RitualTerminalMenu;
import appeng.integration.modules.occultism.summoner.SoulEmitterMenu;
import appeng.integration.modules.occultism.summoner.SummonerMenu;

/**
 * Only load this class if the integration is active.
 */
public final class OccultismClientEvents {
    private OccultismClientEvents() {
    }

    public static void init(IEventBus modEventBus) {
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event, SoulAltarMenu.TYPE,
                SoulAltarScreen::new, "/screens/soul_reliquary.json"));
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event, RitualChamberMenu.TYPE,
                RitualChamberScreen::new, "/screens/ritual_chamber.json"));
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event, SummonerMenu.TYPE,
                SummonerScreen::new, "/screens/summoner.json"));
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event, SoulEmitterMenu.TYPE,
                SoulEmitterScreen::new, "/screens/soul_emitter.json"));
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event, RitualTerminalMenu.TYPE,
                RitualTerminalScreen::new, "/screens/ritual_terminal.json"));
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event, SpiritMachineMenu.TYPE,
                SpiritMachineScreen::new, "/screens/spirit_machine.json"));
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event, LampWardenMenu.TYPE,
                LampWardenScreen::new, "/screens/lamp_warden.json"));
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens.register(event, ConclaveMenu.TYPE,
                ConclaveScreen::new, "/screens/conclave.json"));
        modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> event.registerBlockEntityRenderer(
                OccultismContent.CONCLAVE_THRONE_ENTITY.get(), ConclaveThroneRenderer::new));
        modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> event.registerBlockEntityRenderer(
                OccultismContent.ETHEREAL_CABLE_ENTITY.get(), EtherealCableRenderer::new));
        modEventBus.addListener(
                (ModelEvent.RegisterAdditional event) -> EtherealCableRenderer.MODELS.forEach(event::register));
        modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> event.registerBlockEntityRenderer(
                OccultismContent.SPIRIT_MACHINE_ENTITY.get(), SpiritMachineRenderer::new));
        modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> event.registerBlockEntityRenderer(
                OccultismContent.RITUAL_CHAMBER_ENTITY.get(), RitualChamberRenderer::new));
        modEventBus.addListener((RegisterColorHandlersEvent.Block event) -> event.register(
                (state, level, pos, tintIndex) -> OccultismContent.ANIMA_COLOR, OccultismContent.ANIMA_GLYPH.get()));
        modEventBus.addListener((RegisterColorHandlersEvent.Item event) -> {
            event.register((stack, tintIndex) -> tintIndex == 0 ? OccultismContent.ANIMA_COLOR : -1,
                    OccultismContent.ANIMA_CHALK, OccultismContent.IMPURE_ANIMA_CHALK, OccultismContent.ANIMA_ALLOY);
            for (var cell : OccultismContent.CELLS.values()) {
                event.register(OccultismClient::getCellColor, cell);
            }
        });
        NeoForge.EVENT_BUS.addListener((ItemTooltipEvent event) -> OccultismClient
                .addTooltip(event.getItemStack(), event.getToolTip()));
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> AltarRangeView.tick());
    }
}
