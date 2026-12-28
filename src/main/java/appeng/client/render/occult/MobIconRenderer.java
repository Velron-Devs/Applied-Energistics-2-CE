package appeng.client.render.occult;

import appeng.core.definitions.occult.OccultModule;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.CatVariant;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class MobIconRenderer {
   private static final float FIT = 14.0F;
   private static final float TILT = (float)Math.toRadians(20.0);
   private static final long SPIN_PERIOD_MS = 6000L;
   private static final Vector3f LIGHT_LEFT = new Vector3f(0.4F, -0.3F, 1.0F).normalize();
   private static final Vector3f LIGHT_RIGHT = new Vector3f(-0.4F, -0.3F, 1.0F).normalize();
   private static final Map<EntityType<?>, LivingEntity> ENTITIES = new HashMap<>();
   private static final Map<EntityType<?>, MobIconRenderer.Fit> FITS = new HashMap<>();
   private static final Set<EntityType<?>> FALLBACK = new HashSet<>();
   private static Level cachedLevel;

   private MobIconRenderer() {
   }

   public static ItemStack eggIcon(EntityType<?> type) {
      SpawnEggItem egg = SpawnEggItem.byId(type);
      return new ItemStack((ItemLike)(egg != null ? egg : Items.SOUL_LANTERN));
   }

   public static void draw(GuiGraphics graphics, EntityType<?> type, int x, int y) {
      draw(graphics, type, x, y, 16);
   }

   public static void draw(GuiGraphics graphics, EntityType<?> type, int x, int y, int size) {
      LivingEntity entity = entity(type);
      if (entity == null || !drawEntity(graphics, entity, x, y, size)) {
         graphics.pose().pushPose();
         graphics.pose().translate(x, y, 0.0F);
         graphics.pose().scale(size / 16.0F, size / 16.0F, 1.0F);
         graphics.renderItem(eggIcon(type), 0, 0);
         graphics.pose().popPose();
      }
   }

   private static LivingEntity entity(EntityType<?> type) {
      Level level = Minecraft.getInstance().level;
      if (level != null && !FALLBACK.contains(type)) {
         if (level != cachedLevel) {
            ENTITIES.clear();
            FITS.clear();
            cachedLevel = level;
         }

         LivingEntity cached = ENTITIES.get(type);
         if (cached != null) {
            return cached;
         }

         try {
            if (type.create(level) instanceof LivingEntity living) {
               living.setYRot(180.0F);
               living.setXRot(0.0F);
               living.yBodyRot = living.yBodyRotO = 180.0F;
               living.yHeadRot = living.yHeadRotO = 180.0F;
               if (living instanceof Cat cat) {
                  cat.setVariant(BuiltInRegistries.CAT_VARIANT.getHolderOrThrow(CatVariant.TABBY));
               }

               ENTITIES.put(type, living);
               return living;
            } else {
               FALLBACK.add(type);
               return null;
            }
         } catch (RuntimeException e) {
            OccultModule.LOGGER.warn("Não foi possível criar {} para o ícone de alma; usando o ovo", EntityType.getKey(type), e);
            FALLBACK.add(type);
            return null;
         }
      } else {
         return null;
      }
   }

   private static MobIconRenderer.Fit fit(LivingEntity entity) {
      return FITS.computeIfAbsent(entity.getType(), type -> measure(entity));
   }

   private static MobIconRenderer.Fit measure(LivingEntity entity) {
      MobIconRenderer.Bounds bounds = new MobIconRenderer.Bounds();
      EntityRenderDispatcher dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();

      try {
         dispatcher.overrideCameraOrientation(new Quaternionf().rotateX(TILT).conjugate());
         dispatcher.setRenderShadow(false);
         dispatcher.render(entity, 0.0, 0.0, 0.0, 0.0F, 1.0F, new PoseStack(), renderType -> bounds, 15728880);
      } catch (RuntimeException e) {
         OccultModule.LOGGER.debug("Não foi possível medir {}; usando a caixa de colisão", EntityType.getKey(entity.getType()), e);
      } finally {
         dispatcher.setRenderShadow(true);
      }

      float height;
      float diameter;
      float bottom;
      if (bounds.empty()) {
         height = entity.getBbHeight();
         diameter = entity.getBbWidth() * (float)Math.sqrt(2.0);
         bottom = 0.0F;
      } else {
         height = bounds.maxY - bounds.minY;
         diameter = 2.0F * (float)Math.sqrt(bounds.maxRadiusSq);
         bottom = bounds.minY;
      }

      float onScreen = height * (float)Math.cos(TILT) + diameter * (float)Math.sin(TILT);
      return new MobIconRenderer.Fit(Math.max(0.1F, Math.max(diameter, onScreen)), bottom + height / 2.0F);
   }

   private static boolean drawEntity(GuiGraphics graphics, LivingEntity entity, int x, int y, int size) {
      MobIconRenderer.Fit fit = fit(entity);
      float scale = 14.0F * size / 16.0F / fit.size();
      float spin = (float)(Util.getMillis() % 6000L) / 6000.0F * (float) (Math.PI * 2);
      Quaternionf rotation = new Quaternionf().rotateZ((float) Math.PI).rotateX(TILT).rotateY(spin);
      Quaternionf camera = new Quaternionf().rotateX(TILT).conjugate();
      EntityRenderDispatcher dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
      graphics.pose().pushPose();

      try {
         graphics.pose().translate(x + size / 2.0F, y + size / 2.0F, 50.0F);
         graphics.pose().mulPose(new Matrix4f().scaling(scale, scale, -scale));
         graphics.pose().mulPose(rotation);
         graphics.pose().translate(0.0F, -fit.centerY(), 0.0F);
         RenderSystem.setShaderLights(new Vector3f(LIGHT_LEFT), new Vector3f(LIGHT_RIGHT));
         dispatcher.overrideCameraOrientation(camera);
         dispatcher.setRenderShadow(false);
         RenderSystem.runAsFancy(() -> dispatcher.render(entity, 0.0, 0.0, 0.0, 0.0F, 1.0F, graphics.pose(), graphics.bufferSource(), 15728880));
         graphics.flush();
         return true;
      } catch (RuntimeException e) {
         OccultModule.LOGGER.warn("Erro ao desenhar {} no ícone de alma; usando o ovo", EntityType.getKey(entity.getType()), e);
         FALLBACK.add(entity.getType());
         ENTITIES.remove(entity.getType());
         return false;
      } finally {
         dispatcher.setRenderShadow(true);
         graphics.pose().popPose();
         Lighting.setupFor3DItems();
      }
   }

   private static final class Bounds implements VertexConsumer {
      float minY = Float.MAX_VALUE;
      float maxY = -Float.MAX_VALUE;
      float maxRadiusSq;

      boolean empty() {
         return this.minY > this.maxY;
      }

      public VertexConsumer addVertex(float x, float y, float z) {
         this.minY = Math.min(this.minY, y);
         this.maxY = Math.max(this.maxY, y);
         this.maxRadiusSq = Math.max(this.maxRadiusSq, x * x + z * z);
         return this;
      }

      public VertexConsumer setColor(int red, int green, int blue, int alpha) {
         return this;
      }

      public VertexConsumer setUv(float u, float v) {
         return this;
      }

      public VertexConsumer setUv1(int u, int v) {
         return this;
      }

      public VertexConsumer setUv2(int u, int v) {
         return this;
      }

      public VertexConsumer setNormal(float x, float y, float z) {
         return this;
      }
   }

   private record Fit(float size, float centerY) {
   }
}
