package appeng.integration.modules.occultism.client;

import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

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

    public static void init() {
        InitScreens.register(MenuScreens::register, SoulAltarMenu.TYPE, SoulAltarScreen::new,
                "/screens/soul_reliquary.json");
        InitScreens.register(MenuScreens::register, RitualChamberMenu.TYPE, RitualChamberScreen::new,
                "/screens/ritual_chamber.json");
        InitScreens.register(MenuScreens::register, SummonerMenu.TYPE, SummonerScreen::new,
                "/screens/summoner.json");
        InitScreens.register(MenuScreens::register, SoulEmitterMenu.TYPE, SoulEmitterScreen::new,
                "/screens/soul_emitter.json");
        InitScreens.register(MenuScreens::register, RitualTerminalMenu.TYPE, RitualTerminalScreen::new,
                "/screens/ritual_terminal.json");
        InitScreens.register(MenuScreens::register, SpiritMachineMenu.TYPE, SpiritMachineScreen::new,
                "/screens/spirit_machine.json");
        InitScreens.register(MenuScreens::register, LampWardenMenu.TYPE, LampWardenScreen::new,
                "/screens/lamp_warden.json");
        InitScreens.register(MenuScreens::register, ConclaveMenu.TYPE, ConclaveScreen::new,
                "/screens/conclave.json");
        BlockEntityRenderers.register(OccultismContent.CONCLAVE_THRONE_ENTITY.get(), ConclaveThroneRenderer::new);
        BlockEntityRenderers.register(OccultismContent.ETHEREAL_CABLE_ENTITY.get(), EtherealCableRenderer::new);
        BlockEntityRenderers.register(OccultismContent.SPIRIT_MACHINE_ENTITY.get(), SpiritMachineRenderer::new);
        BlockEntityRenderers.register(OccultismContent.RITUAL_CHAMBER_ENTITY.get(), RitualChamberRenderer::new);
        // NeoForge reads this from the model
        BlockRenderLayerMap.INSTANCE.putBlock(OccultismContent.SOUL_ALTAR.block(), RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(OccultismContent.LAMP_WARDEN.block(), RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(OccultismContent.CONCLAVE_THRONE.block(), RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(OccultismContent.CONCLAVE_PILLAR.block(), RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(OccultismContent.CONCLAVE_STONE.block(), RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(OccultismContent.SUMMONER.block(), RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(OccultismContent.RITUAL_TERMINAL.block(), RenderType.cutout());
        for (var chamber : OccultismContent.RITUAL_CHAMBERS.values()) {
            BlockRenderLayerMap.INSTANCE.putBlock(chamber.block(), RenderType.cutout());
        }
        for (var machine : OccultismContent.SPIRIT_MACHINES.values()) {
            BlockRenderLayerMap.INSTANCE.putBlock(machine.block(), RenderType.cutout());
        }
        for (var stage : OccultismContent.SPIRIT_QUARTZ_STAGES) {
            BlockRenderLayerMap.INSTANCE.putBlock(stage.block(), RenderType.cutout());
        }
        BlockRenderLayerMap.INSTANCE.putBlock(OccultismContent.ANIMA_GLYPH.get(), RenderType.cutout());
        ColorProviderRegistry.BLOCK.register((state, level, pos, tintIndex) -> OccultismContent.ANIMA_COLOR,
                OccultismContent.ANIMA_GLYPH.get());
        ColorProviderRegistry.ITEM.register((stack, tintIndex) -> tintIndex == 0 ? OccultismContent.ANIMA_COLOR : -1,
                OccultismContent.ANIMA_CHALK, OccultismContent.IMPURE_ANIMA_CHALK, OccultismContent.ANIMA_ALLOY);
        for (var cell : OccultismContent.CELLS.values()) {
            ColorProviderRegistry.ITEM.register(OccultismClient::getCellColor, cell);
        }
        ItemTooltipCallback.EVENT
                .register((stack, context, flag, lines) -> OccultismClient.addTooltip(stack, lines));
        ClientTickEvents.END_CLIENT_TICK.register(client -> AltarRangeView.tick());
    }
}
