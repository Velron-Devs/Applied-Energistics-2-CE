package appeng.api.integrations.botania;

import net.minecraft.util.FastColor;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import velrondevs.botania.api.BotaniaClientCapabilities;
import velrondevs.botania.client.render.block_entity.ManaPoolBlockEntityRenderer;
import velrondevs.botania.common.block.block_entity.mana.ManaPoolBlockEntity;

import appeng.items.tools.powered.PortableCellItem;

final class BotaniaClientIntegration {
    private BotaniaClientIntegration() {
    }

    static void init(IEventBus modEventBus) {
        modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> event.registerBlockEntityRenderer(
                BotaniaIntegration.fluixPoolBlockEntity(), ManaPoolBlockEntityRenderer::new));
        modEventBus.addListener((RegisterCapabilitiesEvent event) -> event.registerBlockEntity(
                BotaniaClientCapabilities.WAND_HUD, BotaniaIntegration.fluixPoolBlockEntity(),
                (be, context) -> new ManaPoolBlockEntity.WandHud(be)));
        modEventBus.addListener((RegisterColorHandlersEvent.Item event) -> event.register(
                (stack, tintIndex) -> FastColor.ARGB32.opaque(PortableCellItem.getColor(stack, tintIndex)),
                BotaniaIntegration.portableCells().stream().map(cell -> cell.get()).toArray(ItemLike[]::new)));
    }
}
