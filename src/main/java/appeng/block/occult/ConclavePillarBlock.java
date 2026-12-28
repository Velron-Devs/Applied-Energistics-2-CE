package appeng.block.occult;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ConclavePillarBlock extends RotatedPillarBlock {
   public static final MapCodec<ConclavePillarBlock> CODEC = simpleCodec(ConclavePillarBlock::new);
   public static final EnumProperty<ConclavePillarBlock.Part> PART = EnumProperty.create("part", ConclavePillarBlock.Part.class);
   private static final VoxelShape SHAFT = Shapes.or(Block.box(3.0, 0.0, 4.0, 13.0, 16.0, 12.0), Block.box(4.0, 0.0, 3.0, 12.0, 16.0, 13.0));
   private static final VoxelShape PLINTH = Block.box(1.0, 0.0, 1.0, 15.0, 3.5, 15.0);
   private static final VoxelShape ABACUS = Block.box(1.0, 12.5, 1.0, 15.0, 16.0, 15.0);
   private static final VoxelShape SHAPE_SINGLE = Shapes.or(SHAFT, new VoxelShape[]{PLINTH, Block.box(1.0, 13.0, 1.0, 15.0, 16.0, 15.0)});
   private static final VoxelShape SHAPE_BOTTOM = Shapes.or(SHAFT, PLINTH);
   private static final VoxelShape SHAPE_TOP = Shapes.or(SHAFT, ABACUS);
   private static final VoxelShape SHAPE_X = Block.box(0.0, 3.0, 3.0, 16.0, 13.0, 13.0);
   private static final VoxelShape SHAPE_Z = Block.box(3.0, 3.0, 0.0, 13.0, 13.0, 16.0);

   public ConclavePillarBlock(Properties properties) {
      super(properties);
      this.registerDefaultState((BlockState)((BlockState)this.defaultBlockState().setValue(AXIS, Axis.Y)).setValue(PART, ConclavePillarBlock.Part.SINGLE));
   }

   public MapCodec<? extends RotatedPillarBlock> codec() {
      return CODEC;
   }

   protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
      super.createBlockStateDefinition(builder);
      builder.add(new Property[]{PART});
   }

   public static ConclavePillarBlock.Part partAt(LevelReader level, BlockPos pos, Axis axis, Block self) {
      if (axis != Axis.Y) {
         return ConclavePillarBlock.Part.MIDDLE;
      } else {
         boolean below = isUprightPillar(level.getBlockState(pos.below()), self);
         boolean above = isUprightPillar(level.getBlockState(pos.above()), self);
         if (below && above) {
            return ConclavePillarBlock.Part.MIDDLE;
         } else if (above) {
            return ConclavePillarBlock.Part.BOTTOM;
         } else {
            return below ? ConclavePillarBlock.Part.TOP : ConclavePillarBlock.Part.SINGLE;
         }
      }
   }

   private static boolean isUprightPillar(BlockState state, Block self) {
      return state.is(self) && state.getValue(AXIS) == Axis.Y;
   }

   public BlockState getStateForPlacement(BlockPlaceContext context) {
      BlockState state = super.getStateForPlacement(context);
      return state == null ? null : (BlockState)state.setValue(PART, partAt(context.getLevel(), context.getClickedPos(), (Axis)state.getValue(AXIS), this));
   }

   protected BlockState updateShape(
      BlockState state, Direction directionToNeighbour, BlockState neighbourState, LevelAccessor level, BlockPos pos, BlockPos neighbourPos
   ) {
      return (BlockState)state.setValue(PART, partAt(level, pos, (Axis)state.getValue(AXIS), this));
   }

   protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return switch ((Axis)state.getValue(AXIS)) {
         case X -> SHAPE_X;
         case Z -> SHAPE_Z;
         case Y -> {
            switch ((ConclavePillarBlock.Part)state.getValue(PART)) {
               case SINGLE:
                  yield SHAPE_SINGLE;
               case BOTTOM:
                  yield SHAPE_BOTTOM;
               case MIDDLE:
                  yield SHAFT;
               case TOP:
                  yield SHAPE_TOP;
               default:
                  throw new MatchException(null, null);
            }
         }
         default -> throw new MatchException(null, null);
      };
   }

   public enum Part implements StringRepresentable {
      SINGLE("single"),
      BOTTOM("bottom"),
      MIDDLE("middle"),
      TOP("top");

      private final String name;

      Part(String name) {
         this.name = name;
      }

      public String getSerializedName() {
         return this.name;
      }
   }
}
