package appeng.helpers.occult;

import appeng.core.definitions.occult.ModRegistry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

public final class ConclaveAltar {
   private ConclaveAltar() {
   }

   @Nullable
   public static Component problem(Level level, BlockPos throne, ConclaveAltar.Size size) {
      Block stone = (Block)ModRegistry.CONCLAVE_STONE.get();
      Block pillar = (Block)ModRegistry.CONCLAVE_PILLAR.get();
      int r = size.radius();
      int missingFloor = 0;

      for (int dx = -r; dx <= r; dx++) {
         for (int dz = -r; dz <= r; dz++) {
            if (!level.getBlockState(throne.offset(dx, -1, dz)).is(stone)) {
               missingFloor++;
            }
         }
      }

      if (missingFloor > 0) {
         return Component.translatable("conclave.ae2.problem.floor", new Object[]{missingFloor, 2 * r + 1, 2 * r + 1});
      }

      int missingPillars = 0;

      for (BlockPos offset : size.pillarOffsets()) {
         BlockPos base = throne.offset(offset);
         boolean ok = true;

         for (int y = 0; y < size.pillarHeight(); y++) {
            ok &= level.getBlockState(base.above(y)).is(pillar);
         }

         ok &= level.getBlockState(base.above(size.pillarHeight())).is(BlockTags.CANDLES);
         if (!ok) {
            missingPillars++;
         }
      }

      return missingPillars > 0
         ? Component.translatable("conclave.ae2.problem.pillars", new Object[]{missingPillars, size.pillarOffsets().size(), size.pillarHeight()})
         : null;
   }

   public enum Size {
      LESSER(2, 2),
      GREATER(3, 3);

      private final int radius;
      private final int pillarHeight;

      Size(int radius, int pillarHeight) {
         this.radius = radius;
         this.pillarHeight = pillarHeight;
      }

      public int radius() {
         return this.radius;
      }

      public int pillarHeight() {
         return this.pillarHeight;
      }

      public static ConclaveAltar.Size of(Demon.Rank rank) {
         return rank.isKing() ? GREATER : LESSER;
      }

      public Component displayName() {
         return Component.translatable("conclave.ae2.altar." + this.name().toLowerCase());
      }

      public List<BlockPos> pillarOffsets() {
         List<BlockPos> offsets = new ArrayList<>();
         int r = this.radius;

         for (int dx : new int[]{-r, r}) {
            for (int dz : new int[]{-r, r}) {
               offsets.add(new BlockPos(dx, 0, dz));
            }
         }

         if (this == GREATER) {
            offsets.add(new BlockPos(0, 0, -r));
            offsets.add(new BlockPos(0, 0, r));
            offsets.add(new BlockPos(-r, 0, 0));
            offsets.add(new BlockPos(r, 0, 0));
         }

         return offsets;
      }
   }
}
