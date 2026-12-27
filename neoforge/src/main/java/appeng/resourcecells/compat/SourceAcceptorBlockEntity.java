package appeng.resourcecells.compat;

import com.hollingsworth.arsnouveau.api.source.ISourceCap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.util.AECableType;
import appeng.blockentity.grid.AENetworkedBlockEntity;

/**
 * The idea and texture are from Ars Énergistique (LGPL-3.0, 62832).
 */
public class SourceAcceptorBlockEntity extends AENetworkedBlockEntity {
    private final SourcePower power = new SourcePower(getMainNode());

    public SourceAcceptorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setIdlePowerUsage(0);
    }

    public ISourceCap getSourceCap() {
        return power;
    }

    @Override
    public AECableType getCableConnectionType(Direction dir) {
        return AECableType.COVERED;
    }
}
