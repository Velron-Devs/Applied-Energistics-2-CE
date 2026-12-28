package appeng.client.render.occult;

import appeng.blockentity.occult.ConclaveThroneBlockEntity;
import appeng.client.render.occult.model.BelialModel;
import appeng.client.render.occult.model.BuneModel;
import appeng.client.render.occult.model.DemonModel;
import appeng.client.render.occult.model.GlasyaLabolasModel;
import appeng.client.render.occult.model.MarbasModel;
import appeng.client.render.occult.model.PaimonModel;
import appeng.client.render.occult.model.ZaganModel;
import appeng.helpers.occult.Demon;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.EnumMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ConclaveThroneRenderer implements BlockEntityRenderer<ConclaveThroneBlockEntity> {
   private static final float TURN_TICKS = 800.0F;
   private static final float HEAD_LIMIT = 1.2217305F;
   private final Map<Demon, DemonModel> models = new EnumMap<>(Demon.class);
   private static final Map<Demon, Float> SCALES = Map.of(
      Demon.PAIMON, 0.75F, Demon.BELIAL, 1.0F, Demon.BUNE, 0.85F, Demon.GLASYA_LABOLAS, 1.0F, Demon.MARBAS, 0.9F, Demon.ZAGAN, 0.9F
   );
   private final Map<ConclaveThroneBlockEntity, Float> headYaw = new WeakHashMap<>();

   public ConclaveThroneRenderer(Context context) {
      this.models.put(Demon.PAIMON, new PaimonModel(context.bakeLayer(DemonModel.layer(Demon.PAIMON))));
      this.models.put(Demon.BELIAL, new BelialModel(context.bakeLayer(DemonModel.layer(Demon.BELIAL))));
      this.models.put(Demon.BUNE, new BuneModel(context.bakeLayer(DemonModel.layer(Demon.BUNE))));
      this.models.put(Demon.GLASYA_LABOLAS, new GlasyaLabolasModel(context.bakeLayer(DemonModel.layer(Demon.GLASYA_LABOLAS))));
      this.models.put(Demon.MARBAS, new MarbasModel(context.bakeLayer(DemonModel.layer(Demon.MARBAS))));
      this.models.put(Demon.ZAGAN, new ZaganModel(context.bakeLayer(DemonModel.layer(Demon.ZAGAN))));
   }

   public void render(ConclaveThroneBlockEntity throne, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
      if (throne.getLevel() != null) {
         float time = (float)throne.getLevel().getGameTime() + partialTick;
         Demon shown = throne.pact() != null ? throne.pact() : throne.preview();
         DemonModel model = shown == null ? null : this.models.get(shown);
         if (model != null) {
            this.renderDemon(throne, model, SCALES.get(shown), pose, buffers, light, time);
         } else {
            ItemStack sigil = throne.sigil();
            if (!sigil.isEmpty()) {
               pose.pushPose();
               if (throne.pact() != null) {
                  pose.translate(0.5, 1.9 + Math.sin(time / 12.0F) * 0.1, 0.5);
                  pose.mulPose(Axis.YP.rotationDegrees(time * 2.0F));
                  pose.scale(1.4F, 1.4F, 1.4F);
                  light = 15728880;
               } else {
                  pose.translate(0.5, 0.9, 0.5);
                  pose.mulPose(Axis.XP.rotationDegrees(90.0F));
                  pose.scale(0.6F, 0.6F, 0.6F);
               }

               Minecraft.getInstance()
                  .getItemRenderer()
                  .renderStatic(sigil, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY, pose, buffers, throne.getLevel(), 0);
               pose.popPose();
            }
         }
      }
   }

   private void renderDemon(ConclaveThroneBlockEntity throne, DemonModel model, float scale, PoseStack pose, MultiBufferSource buffers, int light, float time) {
      Vec3 center = throne.getBlockPos().getCenter();
      float body = time / 800.0F * (float) (Math.PI * 2);
      float wanted = 0.0F;
      Player player = throne.getLevel().getNearestPlayer(center.x, center.y, center.z, 32.0, false);
      if (player != null) {
         float target = (float)Mth.atan2(-(player.getX() - center.x), -(player.getZ() - center.z));
         float delta = Mth.wrapDegrees((target - body) * (180.0F / (float)Math.PI)) * (float) (Math.PI / 180.0);
         wanted = Math.abs(delta) <= 1.2217305F ? delta : 0.0F;
      }

      float head = this.headYaw.getOrDefault(throne, wanted);
      head += (wanted - head) * 0.1F;
      this.headYaw.put(throne, head);
      pose.pushPose();
      pose.translate(0.5, 0.875, 0.5);
      pose.mulPose(Axis.YP.rotation(body));
      pose.scale(scale, scale, scale);
      pose.scale(-1.0F, -1.0F, 1.0F);
      pose.translate(0.0, -1.501, 0.0);
      model.render(pose, buffers, light, time, -head);
      pose.popPose();
   }

   public AABB getRenderBoundingBox(ConclaveThroneBlockEntity throne) {
      return new AABB(throne.getBlockPos()).inflate(2.0, 0.0, 2.0).expandTowards(0.0, 3.0, 0.0);
   }

   public int getViewDistance() {
      return 96;
   }
}
