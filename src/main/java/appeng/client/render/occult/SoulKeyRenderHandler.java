package appeng.client.render.occult;

import appeng.api.client.AEKeyRenderHandler;
import appeng.api.integrations.occultism.soul.SoulKey;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.joml.Matrix4f;

public final class SoulKeyRenderHandler implements AEKeyRenderHandler<SoulKey> {
   static ItemStack icon(SoulKey key) {
      return MobIconRenderer.eggIcon(key.entityType());
   }

   public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, SoulKey key) {
      MobIconRenderer.draw(guiGraphics, key.entityType(), x, y);
   }

   public void drawOnBlockFace(PoseStack poseStack, MultiBufferSource buffers, SoulKey key, float scale, int combinedLight, Level level) {
      poseStack.pushPose();
      poseStack.translate(0.0F, 0.0F, 0.01F);
      poseStack.mulPose(new Matrix4f().scale(scale, scale, 0.001F));
      poseStack.last().normal().rotateX((float) (-Math.PI / 4));
      Minecraft.getInstance()
         .getItemRenderer()
         .renderStatic(icon(key), ItemDisplayContext.GUI, combinedLight, OverlayTexture.NO_OVERLAY, poseStack, buffers, level, 0);
      poseStack.popPose();
   }

   public Component getDisplayName(SoulKey key) {
      return key.getDisplayName();
   }
}
