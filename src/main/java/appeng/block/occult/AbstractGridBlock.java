package appeng.block.occult;

import appeng.blockentity.occult.AbstractGridBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractGridBlock extends BaseEntityBlock {
   protected AbstractGridBlock(Properties properties) {
      super(properties);
   }

   protected abstract BlockEntityType<? extends AbstractGridBlockEntity> hostType();

   protected RenderShape getRenderShape(BlockState state) {
      return RenderShape.MODEL;
   }

   @Nullable
   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
      return level.isClientSide ? null : createTickerHelper(type, this.hostType(), (l, p, s, be) -> be.serverTick());
   }

   public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(level, pos, state, placer, stack);
      if (placer instanceof Player player && level.getBlockEntity(pos) instanceof AbstractGridBlockEntity be) {
         be.setOwner(player);
      }
   }

   protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
      if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer && level.getBlockEntity(pos) instanceof AbstractGridBlockEntity be) {
         serverPlayer.openMenu(be.statusMenu(), buf -> buf.writeBlockPos(pos));
      }

      return InteractionResult.sidedSuccess(level.isClientSide);
   }

   protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
      if (!state.is(newState.getBlock()) && level.getBlockEntity(pos) instanceof AbstractGridBlockEntity be) {
         if (!level.isClientSide) {
            be.flushReturnBuffer();
         }

         be.getDropsOnRemoval().forEach(stack -> Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), stack));
      }

      super.onRemove(state, level, pos, newState, movedByPiston);
   }
}
