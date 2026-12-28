package appeng.blockentity.tiers;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.block.tiers.TieredCondenserBlock;
import appeng.blockentity.misc.CondenserBlockEntity;

public class TieredCondenserBlockEntity extends CondenserBlockEntity {
    public TieredCondenserBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void addPower(double rawPower) {
        if (rawPower <= 0) {
            super.addPower(rawPower);
            return;
        }
        double remaining = rawPower * ((TieredCondenserBlock) getBlockState().getBlock()).tier().multiplier();
        // Fed in chunks, so that what does not fit into the component at once is turned into output and not lost
        while (remaining > 0) {
            double room = getStorage() - getStoredPower();
            if (room <= 0) {
                super.addPower(0);
                room = getStorage() - getStoredPower();
                if (room <= 0) {
                    break;
                }
            }
            double step = Math.min(remaining, room);
            super.addPower(step);
            remaining -= step;
        }
    }
}
