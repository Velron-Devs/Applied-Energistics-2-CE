package appeng.block.occult;

import appeng.blockentity.occult.AbstractGridBlockEntity;
import appeng.blockentity.occult.SpiritMillBlockEntity;
import appeng.core.definitions.occult.ModRegistry;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import org.jetbrains.annotations.Nullable;

public class SpiritMillBlock extends SpiritMachineBlock {
   public static final MapCodec<SpiritMillBlock> CODEC = simpleCodec(SpiritMillBlock::new);

   public SpiritMillBlock(Properties properties) {
      super(properties);
   }

   protected MapCodec<? extends BaseEntityBlock> codec() {
      return CODEC;
   }

   @Override
   protected BlockEntityType<? extends AbstractGridBlockEntity> hostType() {
      return (BlockEntityType<? extends AbstractGridBlockEntity>)ModRegistry.SPIRIT_MILL_BE.get();
   }

   @Nullable
   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new SpiritMillBlockEntity(pos, state);
   }
}
