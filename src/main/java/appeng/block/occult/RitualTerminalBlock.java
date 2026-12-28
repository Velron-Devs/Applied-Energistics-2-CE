package appeng.block.occult;

import appeng.blockentity.occult.AbstractGridBlockEntity;
import appeng.blockentity.occult.RitualTerminalBlockEntity;
import appeng.core.definitions.occult.ModRegistry;
import com.mojang.serialization.MapCodec;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class RitualTerminalBlock extends AbstractGridBlock {
   public static final MapCodec<RitualTerminalBlock> CODEC = simpleCodec(RitualTerminalBlock::new);
   public static final DirectionProperty FACING = BlockStateProperties.FACING;
   private static final Map<Direction, VoxelShape> SHAPES = new EnumMap<>(Direction.class);

   private static VoxelShape box(Direction facing, double from, double to, double nearBack, double farBack) {
      double near = facing.getAxisDirection() == AxisDirection.POSITIVE ? nearBack : 16.0 - farBack;
      double far = facing.getAxisDirection() == AxisDirection.POSITIVE ? farBack : 16.0 - nearBack;

      return switch (facing.getAxis()) {
         case X -> Block.box(near, from, from, far, to, to);
         case Y -> Block.box(from, near, from, to, far, to);
         case Z -> Block.box(from, from, near, to, to, far);
         default -> throw new MatchException(null, null);
      };
   }

   public RitualTerminalBlock(Properties properties) {
      super(properties);
      this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue(FACING, Direction.NORTH));
   }

   protected MapCodec<? extends BaseEntityBlock> codec() {
      return CODEC;
   }

   protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
      builder.add(new Property[]{FACING});
   }

   public BlockState getStateForPlacement(BlockPlaceContext context) {
      return (BlockState)this.defaultBlockState().setValue(FACING, context.getClickedFace());
   }

   protected BlockState rotate(BlockState state, Rotation rotation) {
      return (BlockState)state.setValue(FACING, rotation.rotate((Direction)state.getValue(FACING)));
   }

   protected BlockState mirror(BlockState state, Mirror mirror) {
      return state.rotate(mirror.getRotation((Direction)state.getValue(FACING)));
   }

   protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return SHAPES.get(state.getValue(FACING));
   }

   protected boolean useShapeForLightOcclusion(BlockState state) {
      return true;
   }

   @Override
   protected BlockEntityType<? extends AbstractGridBlockEntity> hostType() {
      return (BlockEntityType<? extends AbstractGridBlockEntity>)ModRegistry.RITUAL_TERMINAL_BE.get();
   }

   @Nullable
   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new RitualTerminalBlockEntity(pos, state);
   }

   @Override
   protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
      if (player.isShiftKeyDown()) {
         return super.useWithoutItem(state, level, pos, player, hit);
      }

      if (!level.isClientSide && player instanceof ServerPlayer serverPlayer && level.getBlockEntity(pos) instanceof RitualTerminalBlockEntity terminal) {
         serverPlayer.openMenu(terminal, buf -> buf.writeBlockPos(pos));
      }

      return InteractionResult.sidedSuccess(level.isClientSide);
   }

   static {
      for (Direction facing : Direction.values()) {
         SHAPES.put(facing, Shapes.or(box(facing, 2.0, 14.0, 1.0, 3.0), box(facing, 4.0, 12.0, 0.0, 1.0)));
      }
   }
}
