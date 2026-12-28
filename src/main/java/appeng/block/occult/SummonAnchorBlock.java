package appeng.block.occult;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class SummonAnchorBlock extends Block {
   public static final MapCodec<SummonAnchorBlock> CODEC = simpleCodec(SummonAnchorBlock::new);

   public SummonAnchorBlock(Properties properties) {
      super(properties);
   }

   protected MapCodec<? extends Block> codec() {
      return CODEC;
   }
}
