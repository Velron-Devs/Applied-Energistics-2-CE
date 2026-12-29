package appeng.integration.modules.occultism.client;

import com.mojang.blaze3d.vertex.PoseStack;

import org.joml.Matrix4f;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.Level;

import appeng.api.client.AEKeyRenderHandler;
import appeng.integration.modules.occultism.MobSoulKey;

/**
 * Souls look like their mob in screens, and like its spawn egg on monitors.
 */
class MobSoulRenderHandler implements AEKeyRenderHandler<MobSoulKey> {
    @Override
    public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, MobSoulKey soul) {
        MobIconRenderer.draw(guiGraphics, soul.getEntityType(), x, y);
    }

    @Override
    public void drawOnBlockFace(PoseStack poseStack, MultiBufferSource buffers, MobSoulKey soul, float scale,
            int combinedLight, Level level) {
        poseStack.pushPose();
        poseStack.translate(0, 0, 0.01F);
        poseStack.mulPose(new Matrix4f().scale(scale, scale, 0.001F));
        // As for items: light them from the front
        poseStack.last().normal().rotateX(Mth.DEG_TO_RAD * -45);
        Minecraft.getInstance().getItemRenderer().renderStatic(MobIconRenderer.getEgg(soul.getEntityType()),
                ItemDisplayContext.GUI, combinedLight, OverlayTexture.NO_OVERLAY, poseStack, buffers, level, 0);
        poseStack.popPose();
    }

    @Override
    public Component getDisplayName(MobSoulKey soul) {
        return soul.getDisplayName();
    }
}
