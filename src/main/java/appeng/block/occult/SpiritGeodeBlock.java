package appeng.block.occult;

import appeng.core.definitions.occult.ModRegistry;
import com.klikli_dev.occultism.registry.OccultismBlocks;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BuddingAmethystBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.Nullable;

public class SpiritGeodeBlock extends Block {
   public static final MapCodec<SpiritGeodeBlock> CODEC = simpleCodec(SpiritGeodeBlock::new);
   public static final double FIRE_RADIUS = 3.0;
   public static final int GROWTH_CHANCE = 5;
   private static final Direction[] DIRECTIONS = Direction.values();

   public SpiritGeodeBlock(Properties properties) {
      super(properties);
   }

   protected MapCodec<? extends Block> codec() {
      return CODEC;
   }

   protected boolean isRandomlyTicking(BlockState state) {
      return true;
   }

   protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
      if (random.nextInt(5) == 0 && fed(level, pos)) {
         grow(level, pos, DIRECTIONS[random.nextInt(DIRECTIONS.length)]);
      }
   }

   public static boolean fed(Level level, BlockPos pos) {
      int r = (int)Math.ceil(3.0);

      for (BlockPos at : BlockPos.betweenClosed(pos.offset(-r, -2, -r), pos.offset(r, 2, r))) {
         BlockState state = level.getBlockState(at);
         if ((state.is((Block)OccultismBlocks.SPIRIT_FIRE.get()) || state.is((Block)OccultismBlocks.SPIRIT_CAMPFIRE.get())) && at.distSqr(pos) <= 9.0) {
            return true;
         }
      }

      return false;
   }

   public static boolean grow(ServerLevel level, BlockPos pos, Direction side) {
      BlockPos at = pos.relative(side);
      BlockState there = level.getBlockState(at);
      Block next = null;
      if (BuddingAmethystBlock.canClusterGrowAtState(there)) {
         next = (Block)ModRegistry.SMALL_SPIRIT_QUARTZ_BUD.get();
      } else if (there.getBlock() instanceof AmethystClusterBlock && there.getValue(AmethystClusterBlock.FACING) == side) {
         next = nextStage(there.getBlock());
      }

      if (next == null) {
         return false;
      }

      level.setBlockAndUpdate(
         at,
         (BlockState)((BlockState)next.defaultBlockState().setValue(AmethystClusterBlock.FACING, side))
            .setValue(AmethystClusterBlock.WATERLOGGED, there.getFluidState().is(Fluids.WATER))
      );
      level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, at.getX() + 0.5, at.getY() + 0.5, at.getZ() + 0.5, 3, 0.2, 0.2, 0.2, 0.01);
      return true;
   }

   @Nullable
   private static Block nextStage(Block block) {
      if (block == ModRegistry.SMALL_SPIRIT_QUARTZ_BUD.get()) {
         return (Block)ModRegistry.MEDIUM_SPIRIT_QUARTZ_BUD.get();
      } else if (block == ModRegistry.MEDIUM_SPIRIT_QUARTZ_BUD.get()) {
         return (Block)ModRegistry.LARGE_SPIRIT_QUARTZ_BUD.get();
      } else {
         return block == ModRegistry.LARGE_SPIRIT_QUARTZ_BUD.get() ? (Block)ModRegistry.SPIRIT_QUARTZ_CLUSTER.get() : null;
      }
   }

   public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
      if (random.nextInt(8) == 0) {
         Direction side = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
         level.addParticle(
            ParticleTypes.SOUL,
            pos.getX() + 0.5 + side.getStepX() * 0.55,
            pos.getY() + 0.5 + side.getStepY() * 0.55,
            pos.getZ() + 0.5 + side.getStepZ() * 0.55,
            0.0,
            0.01,
            0.0
         );
      }
   }
}
