package appeng.blockentity.misc;

import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.api.inventories.InternalInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.util.IConfigurableObject;

/**
 * What the normal and the advanced inscribers have in common for their screen.
 */
public interface InscriberHost extends IUpgradeableObject, IConfigurableObject {
    /**
     * Its level and block state have to be asked here: a method of this interface with the same name as one of
     * Minecraft's is not implemented by it on Fabric, where Minecraft's have other names outside of development.
     */
    default BlockEntity asBlockEntity() {
        return (BlockEntity) this;
    }

    /**
     * Top press, bottom press, input, output.
     */
    InternalInventory getInternalInventory();

    int getProcessingTime();

    int getMaxProcessingTime();

    /**
     * Automation can't take out a locked press.
     */
    boolean isTopLocked();

    void setTopLocked(boolean locked);

    boolean isBottomLocked();

    void setBottomLocked(boolean locked);
}
