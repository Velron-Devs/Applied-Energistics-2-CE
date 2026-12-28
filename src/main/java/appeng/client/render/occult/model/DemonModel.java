package appeng.client.render.occult.model;

import appeng.helpers.occult.Demon;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public abstract class DemonModel {
   public static final int CALL_PERIOD = 240;
   protected static final int CALL_TICKS = 30;
   protected final ModelPart root;
   private final Map<String, ModelPart> parts = new HashMap<>();
   private final List<ModelPart> chains = new ArrayList<>();
   private final List<ModelPart> eyes = new ArrayList<>();
   private final ModelPart runes;
   private final ResourceLocation texture;
   private final ResourceLocation glow;

   protected DemonModel(ModelPart baked, Demon demon) {
      for (String[] bone : JsonModelLoader.bones(demon.id())) {
         ModelPart part = bone[1] == null ? baked.getChild(bone[0]) : this.parts.get(bone[1]).getChild(bone[0]);
         this.parts.put(bone[0], part);
         if (bone[0].startsWith("chain_")) {
            this.chains.add(part);
         } else if (bone[0].startsWith("eyes_")) {
            this.eyes.add(part);
         }
      }

      this.root = this.part("root");
      this.runes = this.parts.get("runes");
      this.texture = ResourceLocation.fromNamespaceAndPath("ae2", "textures/entity/" + demon.id() + ".png");
      this.glow = ResourceLocation.fromNamespaceAndPath("ae2", "textures/entity/" + demon.id() + "_glow.png");
   }

   public static ModelLayerLocation layer(Demon demon) {
      return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("ae2", demon.id()), "main");
   }

   protected final ModelPart part(String name) {
      ModelPart part = this.parts.get(name);
      if (part == null) {
         throw new IllegalStateException("osso '" + name + "' não existe no modelo");
      } else {
         return part;
      }
   }

   protected abstract void animate(float var1, float var2);

   protected static float call(float time) {
      float since = time % 240.0F;
      return since < 30.0F ? Mth.sin((float) Math.PI * since / 30.0F) : 0.0F;
   }

   protected static float twitch(float time, int seed) {
      int period = 150 + seed * 37;
      float since = (time + seed * 71) % period;
      return since >= 5.0F ? 0.0F : ((int)((time + seed * 71) / period) % 2 == 0 ? 1 : -1) * 0.35F;
   }

   public final void render(PoseStack pose, MultiBufferSource buffers, int light, float time, float headYaw) {
      this.root.getAllParts().forEach(part -> {
         part.resetPose();
         part.xScale = part.yScale = part.zScale = 1.0F;
         part.visible = true;
      });
      this.animateCommon(time);
      this.animate(time, headYaw);
      this.root.render(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(this.texture)), light, OverlayTexture.NO_OVERLAY);
      this.root.render(pose, buffers.getBuffer(RenderType.eyes(this.glow)), 15728880, OverlayTexture.NO_OVERLAY);
   }

   private void animateCommon(float time) {
      for (int i = 0; i < this.chains.size(); i++) {
         ModelPart chain = this.chains.get(i);
         float phase = i * 1.37F;
         chain.xRot = chain.xRot + Mth.sin(time * 0.06F + phase) * 0.1F;
         chain.zRot = chain.zRot + Mth.sin(time * 0.045F + phase * 1.7F) * 0.14F;
      }

      for (int i = 0; i < this.eyes.size(); i++) {
         int period = 90 + i * 23;
         this.eyes.get(i).visible = (time + i * 41) % period >= 3.0F;
      }

      if (this.runes != null) {
         this.runes.yRot = time * 0.025F;
         this.runes.y = this.runes.y + Mth.sin(time * 0.05F) * 1.5F;
      }
   }
}
