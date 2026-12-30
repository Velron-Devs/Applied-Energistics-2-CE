package appeng.integration.modules.draconicevolution;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.helpers.patternprovider.FusionPatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogic;

public class DraconicPatternProviderBlockEntity extends PatternProviderBlockEntity {
    public DraconicPatternProviderBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    @Override
    protected PatternProviderLogic createLogic() {
        return new FusionPatternProviderLogic(getMainNode(), this);
    }
}
