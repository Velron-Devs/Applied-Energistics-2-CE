package appeng.init.client.astral;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

import hellfirepvp.astralsorcery.client.ClientProxy;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;

import appeng.api.client.AEKeyRenderHandler;
import appeng.api.client.AEKeyRendering;
import appeng.client.gui.astral.AutoChiselScreen;
import appeng.client.gui.astral.MECelestialGatewayScreen;
import appeng.client.gui.astral.MEChaliceScreen;
import appeng.client.gui.astral.MELumenArrayScreen;
import appeng.client.gui.astral.MELumenFilamentScreen;
import appeng.client.gui.astral.MEResonatingWandScreen;
import appeng.client.gui.astral.StarlightTransmutationScreen;
import appeng.client.gui.astral.UpgradeScreen;
import appeng.client.render.astral.ConstellationRelayEffects;
import appeng.client.render.astral.ConstellationRelayRenderer;
import appeng.client.render.astral.IridescentAttunementEffects;
import appeng.client.render.astral.IridescentAttunementRenderer;
import appeng.client.render.astral.StarlightTransmutationRenderer;
import appeng.core.definitions.astral.AstralContent;
import appeng.integration.modules.astralsorcery.lumen.LumenKey;
import appeng.integration.modules.astralsorcery.lumen.LumenKeyType;
import appeng.items.storage.BasicStorageCell;

public final class LumenClient {
    private LumenClient() {
    }

    @SubscribeEvent
    public static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(
                () -> AstralContent.CONSTELLATION_RELAY.get().setClientEffectsFactory(ConstellationRelayEffects::new));
        event.enqueueWork(() -> AstralContent.IRIDESCENT_ATTUNEMENT_ALTAR.get()
                .setClientEffectsFactory(IridescentAttunementEffects::new));
        event.enqueueWork(() -> AEKeyRendering.register(LumenKeyType.INSTANCE, LumenKey.class, new Renderer()));
        event.enqueueWork(() -> net.minecraft.client.renderer.item.ItemProperties.register(
                AstralContent.ASTRAL_FLUIX_CLUSTER_ITEM.get(),
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("astralsorcery", "stage"),
                (stack, level, entity,
                        seed) -> hellfirepvp.astralsorcery.common.item.block.CelestialCrystalClusterBlockItem
                                .getStage(stack) / 5.0F));
    }

    @SubscribeEvent
    public static void screens(RegisterMenuScreensEvent event) {
        event.register(AstralContent.UPGRADE_MENU.get(), UpgradeScreen::new);
        event.register(AstralContent.GATEWAY_MENU.get(), MECelestialGatewayScreen::new);
        event.register(AstralContent.AUTO_CHISEL_MENU.get(), AutoChiselScreen::new);
        event.register(AstralContent.TRANSMUTATION_MENU.get(), StarlightTransmutationScreen::new);
        event.register(AstralContent.FILAMENT_MENU.get(), MELumenFilamentScreen::new);
        event.register(AstralContent.ARRAY_MENU.get(), MELumenArrayScreen::new);
        event.register(AstralContent.ALCHEMY_ARRAY_MENU.get(), MELumenArrayScreen::new);
        event.register(AstralContent.CHALICE_MENU.get(), MEChaliceScreen::new);
        event.register(AstralContent.WAND_MENU.get(), MEResonatingWandScreen::new);
    }

    @SubscribeEvent
    public static void renderers(net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(AstralContent.CRYSTALLIZER_ENTITY.get(),
                appeng.client.render.astral.MELumenCrystallizerRenderer::new);
        event.registerBlockEntityRenderer(AstralContent.STARLIGHT_INFUSER_ENTITY.get(),
                context -> new hellfirepvp.astralsorcery.client.tile.TileInfuserRenderer(context.getItemRenderer()));
        event.registerBlockEntityRenderer(AstralContent.CONSTELLATION_RELAY_ENTITY.get(),
                ConstellationRelayRenderer::new);
        event.registerBlockEntityRenderer(AstralContent.IRIDESCENT_ATTUNEMENT_ENTITY.get(),
                context -> new IridescentAttunementRenderer());
        event.registerBlockEntityRenderer(AstralContent.TRANSMUTATION_ENTITY.get(),
                StarlightTransmutationRenderer::new);
        event.registerBlockEntityRenderer(AstralContent.ARRAY_ENTITY.get(),
                context -> new hellfirepvp.astralsorcery.client.tile.TileLumenArrayRenderer(context.getItemRenderer()));
        event.registerBlockEntityRenderer(AstralContent.ALCHEMY_ARRAY_ENTITY.get(),
                context -> new hellfirepvp.astralsorcery.client.tile.TileLumenAlchemyArrayRenderer(
                        context.getItemRenderer()));
        event.registerBlockEntityRenderer(AstralContent.CHALICE_ENTITY.get(),
                context -> new hellfirepvp.astralsorcery.client.tile.TileChaliceRenderer());
    }

    @SubscribeEvent
    public static void models(net.neoforged.neoforge.client.event.ModelEvent.RegisterAdditional event) {
        event.register(IridescentAttunementRenderer.STAR);
        event.register(IridescentAttunementRenderer.CRYSTAL);
    }

    @SubscribeEvent
    public static void blockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> {
            if (level != null && pos != null
                    && level.getBlockEntity(
                            pos) instanceof appeng.blockentity.astral.ConstellationRelayBlockEntity relay
                    && relay.getConstellation() != null)
                return relay.getConstellation().getConstellationColor().getColor();
            return 0xFFB6EFFF;
        }, AstralContent.CONSTELLATION_RELAY.get());
        event.register((state, level, pos, tintIndex) -> {
            if (tintIndex == 1)
                return 0xFF303030;
            if (tintIndex == 0 && level != null && pos != null
                    && level.getBlockEntity(
                            pos) instanceof appeng.blockentity.astral.StarlightTransmutationBlockEntity chamber
                    && chamber.getDisplayConstellation() != null)
                return chamber.getDisplayConstellation().getConstellationColor().getColor();
            return 0xFFFFFFFF;
        }, AstralContent.STARLIGHT_TRANSMUTATION_CHAMBER.get(), AstralContent.AUTO_CHISEL.get(),
                AstralContent.ME_LUMEN_ARRAY.get(), AstralContent.ME_LUMEN_ALCHEMY_ARRAY.get());
    }

    @SubscribeEvent
    public static void colors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, index) -> 0xFFB6EFFF, AstralContent.CONSTELLATION_RELAY_ITEM);
        for (var cell : AstralContent.LUMEN_CELLS) {
            event.register(
                    (stack, index) -> index == 0 ? 0xFFFFFFFF : 0xFF000000 | BasicStorageCell.getColor(stack, index),
                    cell);
        }
    }

    private static final class Renderer implements AEKeyRenderHandler<LumenKey> {
        private TextureAtlasSprite icon(LumenKey key) {
            return Minecraft.getInstance().getModelManager().getAtlas(TexturesAS.ATLAS_LUMEN)
                    .getSprite(key.lumen().getRegistryKey().orElseThrow().location());
        }

        private int color(LumenKey key) {
            return key.lumen().getColor(ClientProxy.getClientTick()).getColor();
        }

        @Override
        public void drawInGui(Minecraft minecraft, GuiGraphics graphics, int x, int y, LumenKey key) {
            int color = color(key);
            graphics.blit(x, y, 0, 16, 16, icon(key),
                    ((color >> 16) & 255) / 255F, ((color >> 8) & 255) / 255F,
                    (color & 255) / 255F, ((color >>> 24) & 255) / 255F);
        }

        @Override
        public void drawOnBlockFace(PoseStack pose, MultiBufferSource buffers, LumenKey key, float scale,
                int light, Level level) {
            var sprite = icon(key);
            int color = color(key);
            var buffer = buffers.getBuffer(RenderType.entityTranslucent(TexturesAS.ATLAS_LUMEN));
            pose.pushPose();
            pose.translate(0, 0, 0.01F);
            float half = scale / 2;
            var transform = pose.last().pose();
            buffer.addVertex(transform, -half, -half, 0).setColor(color).setUv(sprite.getU0(), sprite.getV1())
                    .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose.last(), 0, 0, 1);
            buffer.addVertex(transform, half, -half, 0).setColor(color).setUv(sprite.getU1(), sprite.getV1())
                    .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose.last(), 0, 0, 1);
            buffer.addVertex(transform, half, half, 0).setColor(color).setUv(sprite.getU1(), sprite.getV0())
                    .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose.last(), 0, 0, 1);
            buffer.addVertex(transform, -half, half, 0).setColor(color).setUv(sprite.getU0(), sprite.getV0())
                    .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose.last(), 0, 0, 1);
            pose.popPose();
        }

        @Override
        public Component getDisplayName(LumenKey key) {
            return key.getDisplayName();
        }
    }
}
