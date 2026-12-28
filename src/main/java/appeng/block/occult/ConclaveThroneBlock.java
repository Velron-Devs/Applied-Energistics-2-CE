package appeng.block.occult;

import appeng.blockentity.occult.AbstractGridBlockEntity;
import appeng.blockentity.occult.ConclaveThroneBlockEntity;
import appeng.core.definitions.occult.ModRegistry;
import appeng.items.occult.SigilItem;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class ConclaveThroneBlock extends AbstractGridBlock {
   public static final MapCodec<ConclaveThroneBlock> CODEC = simpleCodec(ConclaveThroneBlock::new);
   private static final VoxelShape SHAPE = Shapes.or(
      box(0.0, 0.0, 0.0, 16.0, 4.0, 16.0), new VoxelShape[]{box(2.0, 4.0, 2.0, 14.0, 12.0, 14.0), box(0.0, 12.0, 0.0, 16.0, 14.0, 16.0)}
   );

   public ConclaveThroneBlock(Properties properties) {
      super(properties);
   }

   protected MapCodec<? extends BaseEntityBlock> codec() {
      return CODEC;
   }

   @Override
   protected BlockEntityType<? extends AbstractGridBlockEntity> hostType() {
      return (BlockEntityType<? extends AbstractGridBlockEntity>)ModRegistry.CONCLAVE_THRONE_BE.get();
   }

   @Nullable
   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new ConclaveThroneBlockEntity(pos, state);
   }

   protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return SHAPE;
   }

   @Override
   protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
      if (player.isShiftKeyDown()) {
         return super.useWithoutItem(state, level, pos, player, hit);
      }

      if (!level.isClientSide && player instanceof ServerPlayer serverPlayer && level.getBlockEntity(pos) instanceof ConclaveThroneBlockEntity throne) {
         serverPlayer.openMenu(throne, buf -> buf.writeBlockPos(pos));
      }

      return InteractionResult.sidedSuccess(level.isClientSide);
   }

   protected ItemInteractionResult useItemOn(
      ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit
   ) {
      if (stack.getItem() instanceof SigilItem && level.getBlockEntity(pos) instanceof ConclaveThroneBlockEntity throne) {
         if (!level.isClientSide) {
            ItemStack source = player.getAbilities().instabuild ? stack.copy() : stack;
            if (!throne.insertSigil(source)) {
               return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            }

            level.playSound(null, pos, SoundEvents.END_PORTAL_FRAME_FILL, SoundSource.BLOCKS, 1.0F, 0.7F);
         }

         return ItemInteractionResult.sidedSuccess(level.isClientSide);
      } else {
         return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
      }
   }
}
