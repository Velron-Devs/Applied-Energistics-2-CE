package appeng.blockentity.misc;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.util.IConfigurableObject;

/**
 * What the normal and the advanced inscribers have in common for their screen.
 */
public interface InscriberHost extends IUpgradeableObject, IConfigurableObject {
    @Nullable
    Level getLevel();

    BlockState getBlockState();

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
