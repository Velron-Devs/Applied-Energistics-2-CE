package appeng.client.render.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.RitualChamberBlockEntity;
import appeng.helpers.occult.ChamberTier;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.List;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.phys.AABB;

public class RitualChamberRenderer implements BlockEntityRenderer<RitualChamberBlockEntity> {
   private final ItemRenderer items;

   public RitualChamberRenderer(Context context) {
      this.items = context.getItemRenderer();
   }

   public void render(RitualChamberBlockEntity chamber, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
      float progress = chamber.evolutionProgress(partialTick);
      if (!(progress < 0.0F) && chamber.getLevel() != null) {
         float time = (float)chamber.getLevel().getGameTime() + partialTick;
         List<ItemStack> icons = chamber.evolutionIcons();
         float radius = 1.35F * (1.0F - progress) + 0.15F;
         float spin = time * (3.0F + 25.0F * progress * progress);

         for (int i = 0; i < icons.size(); i++) {
            float angle = (float)Math.toRadians(spin + i * 360.0F / icons.size());
            pose.pushPose();
            pose.translate(0.5 + Math.cos(angle) * radius, 1.25 + 0.35 * progress + Math.sin(time / 6.0F + i) * 0.08, 0.5 + Math.sin(angle) * radius);
            float scale = 0.45F * (1.0F - 0.7F * progress);
            pose.scale(scale, scale, scale);
            pose.mulPose(Axis.YP.rotationDegrees(time * 4.0F + i * 30));
            this.items.renderStatic(icons.get(i), ItemDisplayContext.FIXED, 15728880, OverlayTexture.NO_OVERLAY, pose, buffers, chamber.getLevel(), i);
            pose.popPose();
         }

         ChamberTier target = chamber.evolutionTarget();
         if (target != null) {
            ItemStack block = new ItemStack((ItemLike)ModRegistry.RITUAL_CHAMBER_ITEMS.get(target).get());
            pose.pushPose();
            pose.translate(0.5, 1.55 + Math.sin(time / 8.0F) * 0.05, 0.5);
            float scale = 0.15F + 0.55F * progress;
            pose.scale(scale, scale, scale);
            pose.mulPose(Axis.YP.rotationDegrees(time * (6.0F + 18.0F * progress)));
            pose.mulPose(Axis.XP.rotationDegrees(15.0F));
            this.items.renderStatic(block, ItemDisplayContext.FIXED, 15728880, OverlayTexture.NO_OVERLAY, pose, buffers, chamber.getLevel(), 99);
            pose.popPose();
         }
      }
   }

   public boolean shouldRenderOffScreen(RitualChamberBlockEntity chamber) {
      return true;
   }

   public AABB getRenderBoundingBox(RitualChamberBlockEntity chamber) {
      return chamber.renderBounds();
   }
}
