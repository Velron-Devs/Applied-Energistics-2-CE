package appeng.block.occult;

import appeng.blockentity.occult.SpiritMachineBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;

public abstract class SpiritMachineBlock extends AbstractGridBlock {
   public static final BooleanProperty WORKING = BooleanProperty.create("working");

   protected SpiritMachineBlock(Properties properties) {
      super(properties);
      this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue(WORKING, false));
   }

   protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
      super.createBlockStateDefinition(builder);
      builder.add(new Property[]{WORKING});
   }

   @Override
   protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
      if (level.getBlockEntity(pos) instanceof SpiritMachineBlockEntity mill) {
         if (player.isShiftKeyDown() && mill.spirit() != null) {
            if (!level.isClientSide) {
               mill.releaseSpirit(player);
            }

            return InteractionResult.sidedSuccess(level.isClientSide);
         } else {
            if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
               serverPlayer.openMenu(mill, buf -> buf.writeBlockPos(pos));
            }

            return InteractionResult.sidedSuccess(level.isClientSide);
         }
      } else {
         return InteractionResult.PASS;
      }
   }
}
