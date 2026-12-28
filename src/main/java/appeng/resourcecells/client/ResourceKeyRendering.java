package appeng.resourcecells.client;

import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;

import org.joml.Matrix4f;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.client.AEKeyRenderHandler;
import appeng.api.client.AEKeyRendering;
import appeng.api.integrations.botania.BotaniaMod;
import appeng.client.gui.style.Blitter;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.resourcecells.ResourceType;
import appeng.util.Platform;

/**
 * Draws each resource using a vanilla item as its icon, until they get their own textures.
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

    private static <T extends AEKey> void register(AEKeyType type, Class<T> keyClass, ResourceType resource) {
        AEKeyRendering.register(type, keyClass, new Handler<T>(resource));
    }

    private record Handler<T extends AEKey>(ResourceType resource) implements AEKeyRenderHandler<T> {
        @Override
        public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, T stack) {
            if (showsManaWater()) {
                Blitter.sprite(manaWater()).blending(false).dest(x, y, 16, 16).blit(guiGraphics);
                return;
            }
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

        private boolean showsManaWater() {
            return resource == ResourceType.MANA && BotaniaMod.isActive();
        }

        private static TextureAtlasSprite manaWater() {
            return Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS)
                    .apply(ResourceLocation.fromNamespaceAndPath(BotaniaMod.MOD_ID, "block/mana_water"));
        }

        @Override
        public Component getDisplayName(T stack) {
            return stack.getDisplayName();
        }

        @Override
        public List<Component> getTooltip(T stack) {
            return List.of(getDisplayName(stack), Component.literal(Platform.formatModName(stack.getModId())));
        }
    }
}
