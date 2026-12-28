package appeng.block.occult;

import appeng.blockentity.occult.AbstractGridBlockEntity;
import appeng.blockentity.occult.SoulEmitterBlockEntity;
import appeng.core.definitions.occult.ModRegistry;
import appeng.menu.occult.SoulReliquaryMenu;
import com.mojang.serialization.MapCodec;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class SoulEmitterBlock extends AbstractGridBlock {
   public static final MapCodec<SoulEmitterBlock> CODEC = simpleCodec(SoulEmitterBlock::new);
   public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

   public SoulEmitterBlock(Properties properties) {
      super(properties);
      this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue(POWERED, false));
   }

   protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
      builder.add(new Property[]{POWERED});
   }

   protected MapCodec<? extends BaseEntityBlock> codec() {
      return CODEC;
   }

   @Override
   protected BlockEntityType<? extends AbstractGridBlockEntity> hostType() {
      return (BlockEntityType<? extends AbstractGridBlockEntity>)ModRegistry.SOUL_EMITTER_BE.get();
   }

   @Nullable
   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new SoulEmitterBlockEntity(pos, state);
   }

   protected boolean isSignalSource(BlockState state) {
      return true;
   }

   protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
      return state.getValue(POWERED) ? 15 : 0;
   }

   protected int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
      return this.getSignal(state, level, pos, direction);
   }

   protected ItemInteractionResult useItemOn(
      ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit
   ) {
      Optional<EntityType<?>> entity = SoulReliquaryMenu.entityOf(stack);
      if (!entity.isEmpty() && level.getBlockEntity(pos) instanceof SoulEmitterBlockEntity emitter) {
         if (!level.isClientSide) {
            emitter.setMob(entity.get());
            player.displayClientMessage(Component.translatable("message.ae2.emitter.watching", new Object[]{entity.get().getDescription()}), true);
         }

         return ItemInteractionResult.sidedSuccess(level.isClientSide);
      } else {
         return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
      }
   }
}
