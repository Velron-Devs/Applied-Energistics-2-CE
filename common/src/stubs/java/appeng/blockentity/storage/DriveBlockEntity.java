package appeng.blockentity.storage;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.implementations.blockentities.IChestOrDrive;
import appeng.api.inventories.InternalInventory;
import appeng.api.storage.IStorageMounts;
import appeng.api.storage.IStorageProvider;
import appeng.api.storage.MEStorage;
import appeng.api.storage.cells.CellState;
import appeng.api.storage.cells.StorageCell;
import appeng.blockentity.grid.AENetworkedInvBlockEntity;
import appeng.helpers.IPriorityHost;
import appeng.menu.ISubMenu;

public class DriveBlockEntity extends AENetworkedInvBlockEntity
        implements IChestOrDrive, IPriorityHost, IStorageProvider {
    public DriveBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public int getCellCount() {
        throw new AssertionError();
    }

    @Nullable
    public Item getCellItem(int slot) {
        throw new AssertionError();
    }

    public CellState getCellStatus(int slot) {
        throw new AssertionError();
    }

    @Nullable
    public MEStorage getCellInventory(int slot) {
        throw new AssertionError();
    }

    @Nullable
    public StorageCell getOriginalCellInventory(int slot) {
        throw new AssertionError();
    }

    public boolean isPowered() {
        throw new AssertionError();
    }

    public boolean isCellBlinking(int slot) {
        throw new AssertionError();
    }

    public InternalInventory getInternalInventory() {
        throw new AssertionError();
    }

    public void mountInventories(IStorageMounts storageMounts) {
    }

    public int getPriority() {
        throw new AssertionError();
    }

    public void setPriority(int newValue) {
    }

    public void openMenu(Player player) {
    }

    public void returnToMainMenu(Player player, ISubMenu subMenu) {
    }

    public ItemStack getMainMenuIcon() {
        throw new AssertionError();
    }
}
