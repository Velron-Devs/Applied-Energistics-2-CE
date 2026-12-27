package appeng.blockentity.storage;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.LidBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.blockentity.AEBaseInvBlockEntity;
import appeng.blockentity.ClientTickingBlockEntity;

public class SkyChestBlockEntity extends AEBaseInvBlockEntity implements ClientTickingBlockEntity, LidBlockEntity {
    public SkyChestBlockEntity(BlockEntityType<? extends SkyChestBlockEntity> type, BlockPos pos,
            BlockState blockState) {
        super(type, pos, blockState);
    }

    public InternalInventory getInternalInventory() {
        throw new AssertionError();
    }

    public void startOpen(Player player) {
    }

    public void stopOpen(Player player) {
    }

    public void clientTick() {
    }

    public float getOpenNess(float partialTicks) {
        throw new AssertionError();
    }

    public void recheckOpen() {
    }

}
