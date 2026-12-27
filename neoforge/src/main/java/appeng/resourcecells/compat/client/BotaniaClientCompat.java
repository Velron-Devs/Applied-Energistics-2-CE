package appeng.resourcecells.compat.client;

import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import velrondevs.botania.api.BotaniaClientCapabilities;
import velrondevs.botania.client.render.block_entity.ManaPoolBlockEntityRenderer;
import velrondevs.botania.common.block.block_entity.mana.ManaPoolBlockEntity;

import appeng.core.definitions.ResourceContent;

/**
 * Only load this class if Botania Revived is installed.
 */
public final class BotaniaClientCompat {
    private BotaniaClientCompat() {
    }

    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ResourceContent.Mana.FLUIX_MANA_POOL_ENTITY.get(),
                ManaPoolBlockEntityRenderer::new);
    }

    /**
     * Shows the mana when looking at the pool with a wand.
     */
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(BotaniaClientCapabilities.WAND_HUD, ResourceContent.Mana.FLUIX_MANA_POOL_ENTITY.get(),
                (pool, context) -> new ManaPoolBlockEntity.WandHud(pool));
    }
}
