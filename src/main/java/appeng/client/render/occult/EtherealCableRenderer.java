package appeng.client.render.occult;

import appeng.blockentity.occult.EtherealCableBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.joml.Quaternionf;

public class EtherealCableRenderer implements BlockEntityRenderer<EtherealCableBlockEntity> {
   public static final ModelResourceLocation CENTER = model("block/ethereal_cable_center");
   public static final ModelResourceLocation ARM = model("block/ethereal_cable_arm");
   public static final ModelResourceLocation CONNECTION = model("block/ethereal_cable_connection");
   public static final ModelResourceLocation DENSE_CENTER = model("block/ethereal_cable_dense_center");
   public static final ModelResourceLocation DENSE_ARM = model("block/ethereal_cable_dense_arm");
   public static final ModelResourceLocation DENSE_CONNECTION = model("block/ethereal_cable_dense_connection");
   private static final float ALPHA = 0.6F;
   private static final float[][] TINT = new float[][]{{1.0F, 0.45F, 0.45F}, {0.85F, 0.8F, 1.0F}, {1.0F, 0.75F, 0.35F}};
   private static final RandomSource RANDOM = RandomSource.create(42L);

   public EtherealCableRenderer(Context context) {
   }

   private static ModelResourceLocation model(String path) {
      return ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath("ae2", path));
   }

   public boolean shouldRender(EtherealCableBlockEntity cable, Vec3 cameraPos) {
      return ThirdEyeState.active() && BlockEntityRenderer.super.shouldRender(cable, cameraPos);
   }

   public int getViewDistance() {
      return 32;
   }

   public void render(EtherealCableBlockEntity cable, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
      VertexConsumer consumer = buffers.getBuffer(RenderType.entityTranslucentCull(TextureAtlas.LOCATION_BLOCKS));
      ModelManager models = Minecraft.getInstance().getModelManager();
      boolean dense = cable.isDense();
      float[] tint = TINT[cable.status().ordinal()];
      draw(pose, consumer, models.getModel(dense ? DENSE_CENTER : CENTER), Direction.NORTH, tint);
      int cables = cable.cableMask();
      int devices = cable.deviceMask();

      for (Direction side : Direction.values()) {
         int bit = 1 << side.ordinal();
         if ((cables & bit) != 0) {
            draw(pose, consumer, models.getModel(dense ? DENSE_ARM : ARM), side, tint);
         } else if ((devices & bit) != 0) {
            draw(pose, consumer, models.getModel(dense ? DENSE_CONNECTION : CONNECTION), side, tint);
         }
      }
   }

   private static void draw(PoseStack pose, VertexConsumer consumer, BakedModel model, Direction side, float[] tint) {
      pose.pushPose();
      pose.translate(0.5, 0.5, 0.5);
      pose.mulPose(rotation(side));
      pose.translate(-0.5, -0.5, -0.5);

      for (Direction face : new Direction[]{null, Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}) {
         for (BakedQuad quad : model.getQuads(null, face, RANDOM, ModelData.EMPTY, null)) {
            consumer.putBulkData(pose.last(), quad, tint[0], tint[1], tint[2], 0.6F, 15728880, OverlayTexture.NO_OVERLAY);
         }
      }

      pose.popPose();
   }

   private static Quaternionf rotation(Direction side) {
      return switch (side) {
         case NORTH -> new Quaternionf();
         case SOUTH -> Axis.YP.rotationDegrees(180.0F);
         case EAST -> Axis.YP.rotationDegrees(-90.0F);
         case WEST -> Axis.YP.rotationDegrees(90.0F);
         case UP -> Axis.XP.rotationDegrees(90.0F);
         case DOWN -> Axis.XP.rotationDegrees(-90.0F);
         default -> throw new MatchException(null, null);
      };
   }
}
