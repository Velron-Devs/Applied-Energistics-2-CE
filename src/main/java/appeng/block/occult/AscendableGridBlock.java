package appeng.block.occult;

import appeng.helpers.occult.Ascension;
import appeng.helpers.occult.ChamberTier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.Property;

public abstract class AscendableGridBlock extends AbstractGridBlock {
   protected AscendableGridBlock(Properties properties) {
      super(properties);
      this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue(Ascension.PROPERTY, ChamberTier.FOLIOT));
   }

   protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
      super.createBlockStateDefinition(builder);
      builder.add(new Property[]{Ascension.PROPERTY});
   }
}
