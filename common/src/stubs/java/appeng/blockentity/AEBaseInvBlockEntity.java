package appeng.blockentity;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.InternalInventoryHost;

public abstract class AEBaseInvBlockEntity extends AEBaseBlockEntity implements InternalInventoryHost {
    public AEBaseInvBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
    }

    public abstract InternalInventory getInternalInventory();

    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
    }

    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
    }

    public void clearContent() {
    }

    public void saveChangedInventory(AppEngInternalInventory inv) {
    }

    protected InternalInventory getExposedInventoryForSide(Direction side) {
        throw new AssertionError();
    }
}
