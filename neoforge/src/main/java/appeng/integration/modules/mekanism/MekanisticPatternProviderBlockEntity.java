package appeng.integration.modules.mekanism;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.helpers.patternprovider.MekanisticPatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogic;

public class MekanisticPatternProviderBlockEntity extends PatternProviderBlockEntity {
    public MekanisticPatternProviderBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos,
            BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    @Override
    protected PatternProviderLogic createLogic() {
        return new MekanisticPatternProviderLogic(getMainNode(), this);
    }
}
