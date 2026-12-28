package appeng.block.occult;

import appeng.blockentity.occult.AbstractGridBlockEntity;
import appeng.blockentity.occult.LampWardenBlockEntity;
import appeng.core.definitions.occult.ModRegistry;
import appeng.helpers.occult.ChamberTier;
import com.mojang.serialization.MapCodec;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class LampWardenBlock extends AscendableGridBlock {
   public static final MapCodec<LampWardenBlock> CODEC = simpleCodec(LampWardenBlock::new);

   public LampWardenBlock(Properties properties) {
      super(properties);
   }

   protected MapCodec<? extends BaseEntityBlock> codec() {
      return CODEC;
   }

   @Override
   protected BlockEntityType<? extends AbstractGridBlockEntity> hostType() {
      return (BlockEntityType<? extends AbstractGridBlockEntity>)ModRegistry.LAMP_WARDEN_BE.get();
   }

   @Nullable
   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new LampWardenBlockEntity(pos, state);
   }

   @Override
   protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
      if (player.isShiftKeyDown() && level.getBlockEntity(pos) instanceof LampWardenBlockEntity warden) {
         if (!level.isClientSide) {
            if (warden.ascension().ordinal() < ChamberTier.DJINNI.ordinal()) {
               player.displayClientMessage(Component.translatable("message.ae2.warden.best_needs_djinni").withStyle(ChatFormatting.RED), true);
            } else {
               warden.cycleMode();
               player.displayClientMessage(warden.mode().displayName(), true);
            }
         }

         return InteractionResult.sidedSuccess(level.isClientSide);
      } else {
         return super.useWithoutItem(state, level, pos, player, hit);
      }
   }
}
