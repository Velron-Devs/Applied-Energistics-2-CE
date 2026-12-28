package appeng.client.render.occult;

import appeng.blockentity.occult.SoulReliquaryBlockEntity;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.world.phys.AABB;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent.LoggingOut;
import net.neoforged.neoforge.client.event.ClientTickEvent.Post;
import org.joml.Vector3f;

public final class AltarRangeView {
   private static final DustParticleOptions DUST = new DustParticleOptions(new Vector3f(0.21568628F, 0.7764706F, 0.8156863F), 1.2F);
   private static final int PERIOD = 10;
   private static final Set<BlockPos> SHOWN = new HashSet<>();
   private static ClientLevel shownIn;

   private AltarRangeView() {
   }

   public static boolean isShown(BlockPos pos) {
      return SHOWN.contains(pos) && shownIn == Minecraft.getInstance().level;
   }

   public static boolean toggle(BlockPos pos) {
      ClientLevel level = Minecraft.getInstance().level;
      if (shownIn != level) {
         SHOWN.clear();
         shownIn = level;
      }

      if (!SHOWN.remove(pos)) {
         SHOWN.add(pos.immutable());
         return true;
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public static void onClientTick(Post event) {
      ClientLevel level = Minecraft.getInstance().level;
      if (!SHOWN.isEmpty() && level != null) {
         if (level != shownIn) {
            SHOWN.clear();
         } else if (level.getGameTime() % 10L == 0L) {
            SHOWN.removeIf(posx -> !(level.getBlockEntity(posx) instanceof SoulReliquaryBlockEntity));

            for (BlockPos pos : SHOWN) {
               if (level.getBlockEntity(pos) instanceof SoulReliquaryBlockEntity altar) {
                  drawEdges(level, altar.harvestArea());
               }
            }
         }
      }
   }

   @SubscribeEvent
   public static void onLoggingOut(LoggingOut event) {
      SHOWN.clear();
      shownIn = null;
   }

   private static void drawEdges(ClientLevel level, AABB box) {
      double[] xs = new double[]{box.minX, box.maxX};
      double[] ys = new double[]{box.minY, box.maxY};
      double[] zs = new double[]{box.minZ, box.maxZ};

      for (double y : ys) {
         for (double z : zs) {
            line(level, box.minX, y, z, box.maxX, y, z);
         }
      }

      for (double x : xs) {
         for (double z : zs) {
            line(level, x, box.minY, z, x, box.maxY, z);
         }
      }

      for (double x : xs) {
         for (double y : ys) {
            line(level, x, y, box.minZ, x, y, box.maxZ);
         }
      }
   }

   private static void line(ClientLevel level, double x0, double y0, double z0, double x1, double y1, double z1) {
      double length = Math.max(Math.abs(x1 - x0), Math.max(Math.abs(y1 - y0), Math.abs(z1 - z0)));
      int steps = Math.max(1, (int)Math.round(length));

      for (int i = 0; i <= steps; i++) {
         double t = (double)i / steps;
         level.addParticle(DUST, true, x0 + (x1 - x0) * t, y0 + (y1 - y0) * t, z0 + (z1 - z0) * t, 0.0, 0.0, 0.0);
      }
   }
}
