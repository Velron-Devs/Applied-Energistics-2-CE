package appeng.client.render.occult;

import appeng.api.client.AEKeyRenderHandler;
import appeng.api.integrations.occultism.summoner.SummonRequestKey;
import appeng.core.definitions.occult.ModRegistry;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.joml.Matrix4f;

public final class SummonRequestKeyRenderHandler implements AEKeyRenderHandler<SummonRequestKey> {
   private static ItemStack icon(SummonRequestKey key) {
      return key.target().soul() ? MobIconRenderer.eggIcon(key.soulType()) : new ItemStack((ItemLike)ModRegistry.SUMMONER_ITEM.get());
   }

   public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, SummonRequestKey key) {
      if (key.target().soul()) {
         MobIconRenderer.draw(guiGraphics, key.soulType(), x, y);
      } else {
         guiGraphics.renderFakeItem(icon(key), x, y);
      }
   }

   public void drawOnBlockFace(PoseStack poseStack, MultiBufferSource buffers, SummonRequestKey key, float scale, int combinedLight, Level level) {
      poseStack.pushPose();
      poseStack.translate(0.0F, 0.0F, 0.01F);
      poseStack.mulPose(new Matrix4f().scale(scale, scale, 0.001F));
      poseStack.last().normal().rotateX((float) (-Math.PI / 4));
      Minecraft.getInstance()
         .getItemRenderer()
         .renderStatic(icon(key), ItemDisplayContext.GUI, combinedLight, OverlayTexture.NO_OVERLAY, poseStack, buffers, level, 0);
      poseStack.popPose();
   }

   public Component getDisplayName(SummonRequestKey key) {
      return key.getDisplayName();
   }
}
