package appeng.blockentity.misc;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.api.util.IConfigManager;
import appeng.api.util.IConfigurableObject;
import appeng.blockentity.AEBaseInvBlockEntity;

public class CondenserBlockEntity extends AEBaseInvBlockEntity implements IConfigurableObject {
    public static final int BYTE_MULTIPLIER = 8;

    public CondenserBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public CondenserSelection getSelection() {
        throw new AssertionError();
    }

    public double getStorage() {
        throw new AssertionError();
    }

    public void addPower(double rawPower) {
    }

    boolean canAddOutput() {
        throw new AssertionError();
    }

    InternalInventory getOutputSlot() {
        throw new AssertionError();
    }

    public double getRequiredPower() {
        throw new AssertionError();
    }

    public InternalInventory getInternalInventory() {
        throw new AssertionError();
    }

    public IConfigManager getConfigManager() {
        throw new AssertionError();
    }

    public double getStoredPower() {
        throw new AssertionError();
    }

}
