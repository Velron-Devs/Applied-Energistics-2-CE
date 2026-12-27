package appeng.resourcecells.client;

import java.util.List;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.client.AEKeyRenderHandler;
import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.client.gui.style.Blitter;
import appeng.resourcecells.ResourceType;
import appeng.util.Platform;

/**
 * Draws the resources of other mods like a fluid, with the texture those mods use for them. The others use a vanilla
 * item as their icon.
 */
public final class ResourceKeyRendering {
    private ResourceKeyRendering() {
    }

    public static void init() {
        for (var resource : ResourceType.values()) {
            if (resource.isAvailable()) {
                register(resource.keyType(), resource.keyType().getKeyClass(), resource);
            }
        }
    }

    /**
     * @return The texture that the mod of a resource uses for it, or null if there is none.
     */
    @Nullable
    private static ResourceLocation texture(ResourceType resource) {
        return switch (resource) {
            case MANA -> ResourceLocation.fromNamespaceAndPath("botania", "block/mana_water");
            case SOURCE -> ResourceLocation.fromNamespaceAndPath("ars_nouveau", "block/mana_still");
            case BLOOD -> ResourceLocation.fromNamespaceAndPath("neovitae", "block/essentia_vitae_still");
            case ENERGY, XP, SOUL -> null;
        };
    }

    private static <T extends AEKey> void register(AEKeyType type, Class<T> keyClass, ResourceType resource) {
        AEKeyRenderHandler<T> handler;
        if (resource == ResourceType.SOUL) {
            handler = new SoulHandler<>();
        } else if (texture(resource) != null) {
            handler = new SpriteHandler<>(texture(resource));
        } else {
            handler = new Handler<>(resource);
        }
        AEKeyRendering.register(type, keyClass, handler);
    }

    private record SpriteHandler<T extends AEKey>(ResourceLocation texture) implements AEKeyRenderHandler<T> {
        private TextureAtlasSprite sprite() {
            return Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(texture);
        }

        @Override
        public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, T stack) {
            Blitter.sprite(sprite()).blending(false).dest(x, y, 16, 16).blit(guiGraphics);
        }

        @Override
        public void drawOnBlockFace(PoseStack poseStack, MultiBufferSource buffers, T what, float scale,
                int combinedLight, Level level) {
            var sprite = sprite();
            drawSquare(poseStack, buffers.getBuffer(RenderType.solid()), scale, sprite.getU0(), sprite.getV0(),
                    sprite.getU1(), sprite.getV1(), combinedLight);
        }

        @Override
        public Component getDisplayName(T stack) {
            return stack.getDisplayName();
        }

        @Override
        public List<Component> getTooltip(T stack) {
            return tooltip(stack);
        }
    }

    private static void drawSquare(PoseStack poseStack, VertexConsumer buffer, float scale, float u0, float v0,
            float u1,
            float v1, int light) {
        poseStack.pushPose();
        // Push it out of the block face a bit to avoid z-fighting
        poseStack.translate(0, 0, 0.01f);
        // Slightly smaller than items, because their icons usually don't extend to the full size
        var half = (scale - 0.05f) / 2;
        var pose = poseStack.last().pose();
        addVertex(buffer, pose, -half, -half, u0, v1, light);
        addVertex(buffer, pose, half, -half, u1, v1, light);
        addVertex(buffer, pose, half, half, u1, v0, light);
        addVertex(buffer, pose, -half, half, u0, v0, light);
        poseStack.popPose();
    }

    private static void addVertex(VertexConsumer buffer, Matrix4f pose, float x, float y, float u, float v, int light) {
        buffer.addVertex(pose, x, y, 0)
                .setColor(0xFFFFFFFF)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(0, 0, 1);
    }

    /**
     * Souls have no texture of their own in Industrial Foregoing Souls. Like Soulplied Energistics, this shows the
     * chest and the beating heart of the warden that they come from.
     */
    private record SoulHandler<T extends AEKey>() implements AEKeyRenderHandler<T> {
        private static final ResourceLocation WARDEN = ResourceLocation
                .withDefaultNamespace("textures/entity/warden/warden.png");
        private static final ResourceLocation HEART = ResourceLocation
                .withDefaultNamespace("textures/entity/warden/warden_heart.png");
        private static final int TEXTURE_SIZE = 128;
        private static final int U = 12;
        private static final int V = 14;
        private static final long BEAT_MILLIS = 1500;

        @Override
        public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, T stack) {
            guiGraphics.blit(WARDEN, x, y, U, V, 16, 16, TEXTURE_SIZE, TEXTURE_SIZE);
            var beat = 1 - Util.getMillis() % BEAT_MILLIS / (float) BEAT_MILLIS;
            RenderSystem.enableBlend();
            guiGraphics.setColor(1, 1, 1, beat);
            guiGraphics.blit(HEART, x, y, U, V, 16, 16, TEXTURE_SIZE, TEXTURE_SIZE);
            guiGraphics.setColor(1, 1, 1, 1);
            RenderSystem.disableBlend();
        }

        @Override
        public void drawOnBlockFace(PoseStack poseStack, MultiBufferSource buffers, T what, float scale,
                int combinedLight, Level level) {
            var size = (float) TEXTURE_SIZE;
            drawSquare(poseStack, buffers.getBuffer(RenderType.entitySolid(WARDEN)), scale, U / size, V / size,
                    (U + 16) / size, (V + 16) / size, combinedLight);
        }

        @Override
        public Component getDisplayName(T stack) {
            return stack.getDisplayName();
        }

        @Override
        public List<Component> getTooltip(T stack) {
            return tooltip(stack);
        }
    }

    private static List<Component> tooltip(AEKey stack) {
        return List.of(stack.getDisplayName(), Component.literal(Platform.formatModName(stack.getModId())));
    }

    private record Handler<T extends AEKey>(ResourceType resource) implements AEKeyRenderHandler<T> {
        @Override
        public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, T stack) {
            guiGraphics.renderItem(new ItemStack(resource.icon()), x, y);
        }

        @Override
        public void drawOnBlockFace(PoseStack poseStack, MultiBufferSource buffers, T what, float scale,
                int combinedLight, Level level) {
            poseStack.pushPose();
            poseStack.translate(0, 0, 0.01f);
            poseStack.mulPose(new Matrix4f().scale(scale, scale, 0.001f));
            poseStack.last().normal().rotateX(Mth.DEG_TO_RAD * -45f);
            Minecraft.getInstance().getItemRenderer().renderStatic(new ItemStack(resource.icon()),
                    ItemDisplayContext.GUI, combinedLight, OverlayTexture.NO_OVERLAY, poseStack, buffers, level, 0);
            poseStack.popPose();
        }

        @Override
        public Component getDisplayName(T stack) {
            return stack.getDisplayName();
        }

        @Override
        public List<Component> getTooltip(T stack) {
            return tooltip(stack);
        }
    }
}
