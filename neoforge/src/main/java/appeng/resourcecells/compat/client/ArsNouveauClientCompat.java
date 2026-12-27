package appeng.resourcecells.compat.client;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import appeng.core.definitions.ResourceContent;

/**
 * Only load this class if Ars Nouveau is installed.
 */
public final class ArsNouveauClientCompat {
    private ArsNouveauClientCompat() {
    }

    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ResourceContent.Source.ME_SOURCE_JAR_ENTITY.get(), MESourceJarRenderer::new);
    }
}
