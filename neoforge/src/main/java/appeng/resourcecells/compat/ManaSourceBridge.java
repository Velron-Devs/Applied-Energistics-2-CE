package appeng.resourcecells.compat;

import com.hollingsworth.arsnouveau.api.source.AbstractSourceMachine;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

import velrondevs.botania.api.mana.ManaPool;

import appeng.resourcecells.ResourceType;

/**
 * Botania Revived lets the source machines of Ars Nouveau pass as mana pools, and its mana pools as source machines. To
 * a network such a block would hold the same thing twice, and a bus would turn one into the other.
 */
public final class ManaSourceBridge {
    private ManaSourceBridge() {
    }

    /**
     * @return True if the block only offers this resource by converting its own.
     */
    public static boolean isConverted(ResourceType resource, Level level, BlockPos pos) {
        if (resource != ResourceType.SOURCE && resource != ResourceType.MANA
                || !ResourceType.SOURCE.isModLoaded() || !ResourceType.MANA.isModLoaded() || !level.isLoaded(pos)) {
            return false;
        }
        var blockEntity = level.getBlockEntity(pos);
        return resource == ResourceType.SOURCE ? blockEntity instanceof ManaPool
                : blockEntity instanceof AbstractSourceMachine;
    }
}
