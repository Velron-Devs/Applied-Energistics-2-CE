package appeng.client.render.occult;

import appeng.block.occult.SpiritMachineBlock;
import appeng.blockentity.occult.SpiritMachineBlockEntity;
import appeng.api.integrations.occultism.spirit.CapturedSpirit;
import com.klikli_dev.occultism.common.entity.spirit.SpiritEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.slf4j.Logger;

public class SpiritMachineRenderer<T extends SpiritMachineBlockEntity> implements BlockEntityRenderer<T> {
   private static final float FIT = 0.7F;
   private static final Logger LOGGER = LogUtils.getLogger();
   private final Map<T, SpiritMachineRenderer.Dummy> dummies = new WeakHashMap<>();
   private final Set<CapturedSpirit> broken = new HashSet<>();

   public SpiritMachineRenderer(Context context) {
   }

   public void render(T mill, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
      CapturedSpirit spirit = mill.spirit();
      Level level = mill.getLevel();
      if (spirit != null && level != null && !this.broken.contains(spirit)) {
         try {
            this.draw(mill, spirit, level, partialTick, pose, buffers);
         } catch (RuntimeException | LinkageError error) {
            this.broken.add(spirit);
            this.dummies.remove(mill);
            LOGGER.error("Máquina de espíritos: não deu para desenhar o espírito {}", spirit.type(), error);
         }
      }
   }

   private void draw(T mill, CapturedSpirit spirit, Level level, float partialTick, PoseStack pose, MultiBufferSource buffers) {
      SpiritMachineRenderer.Dummy dummy = this.dummies.get(mill);
      if (dummy == null || !dummy.spirit().equals(spirit)) {
         EntityType<?> type = spirit.entityType();
         Entity created = type.create(level);
         if (created == null) {
            return;
         }

         if (created instanceof SpiritEntity spiritEntity) {
            spiritEntity.getEntityData().set(SpiritEntity.SKIN, spirit.skin());
            if (!spirit.job().isEmpty()) {
               spiritEntity.setJobID(spirit.job());
            }
         }

         dummy = new SpiritMachineRenderer.Dummy(spirit, created);
         this.dummies.put(mill, dummy);
      }

      Entity entity = dummy.entity();
      boolean working = (Boolean)mill.getBlockState().getValue(SpiritMachineBlock.WORKING);
      float time = (float)level.getGameTime() + partialTick;
      float yaw = time * (working ? 4.0F : 1.2F);
      entity.tickCount = (int)level.getGameTime();
      entity.setPos(mill.getBlockPos().getX() + 0.5, mill.getBlockPos().getY() + 0.2, mill.getBlockPos().getZ() + 0.5);
      entity.setYRot(yaw);
      entity.yRotO = yaw;
      if (entity instanceof LivingEntity living) {
         living.yBodyRot = yaw;
         living.yBodyRotO = yaw;
         living.yHeadRot = yaw;
         living.yHeadRotO = yaw;
      }

      EntityType<?> type = entity.getType();
      float scale = Math.min(1.0F, 0.7F / Math.max(type.getHeight(), type.getWidth()));
      pose.pushPose();
      pose.translate(0.5, 0.1875 + (working ? Math.sin(time / 3.0F) * 0.015 : Math.sin(time / 12.0F) * 0.03), 0.5);
      pose.scale(scale, scale, scale);
      EntityRenderDispatcher dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
      dispatcher.setRenderShadow(false);
      dispatcher.render(entity, 0.0, 0.0, 0.0, yaw, partialTick, pose, buffers, 15728880);
      dispatcher.setRenderShadow(true);
      pose.popPose();
   }

   private record Dummy(CapturedSpirit spirit, Entity entity) {
   }
}
