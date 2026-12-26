package appeng.platform.model;

import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * Asks for a block entity's model data to be read again, the same way on every loader.
 */
public final class ModelDataUpdates {
    private ModelDataUpdates() {
    }

    public static void request(BlockEntity blockEntity) {
        blockEntity.requestModelDataUpdate();
    }
}
