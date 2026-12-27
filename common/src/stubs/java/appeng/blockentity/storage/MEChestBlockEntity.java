package appeng.blockentity.storage;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.implementations.blockentities.IColorableBlockEntity;
import appeng.api.implementations.blockentities.IMEChest;
import appeng.api.inventories.InternalInventory;
import appeng.api.storage.ILinkStatus;
import appeng.api.storage.IStorageMounts;
import appeng.api.storage.IStorageProvider;
import appeng.api.storage.ITerminalHost;
import appeng.api.storage.MEStorage;
import appeng.api.storage.cells.CellState;
import appeng.api.storage.cells.StorageCell;
import appeng.api.util.AEColor;
import appeng.api.util.IConfigManager;
import appeng.api.util.KeyTypeSelection;
import appeng.api.util.KeyTypeSelectionHost;
import appeng.blockentity.ServerTickingBlockEntity;
import appeng.blockentity.grid.AENetworkedPoweredBlockEntity;
import appeng.helpers.IPriorityHost;
import appeng.menu.ISubMenu;

public class MEChestBlockEntity extends AENetworkedPoweredBlockEntity implements IMEChest, ITerminalHost, IPriorityHost,
        IColorableBlockEntity, ServerTickingBlockEntity, IStorageProvider, KeyTypeSelectionHost {
    public MEChestBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public int getCellCount() {
        throw new AssertionError();
    }

    public ILinkStatus getLinkStatus() {
        throw new AssertionError();
    }

    public CellState getCellStatus(int slot) {
        throw new AssertionError();
    }

    @Nullable
    public Item getCellItem(int slot) {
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

    public void serverTick() {
    }

    public MEStorage getInventory() {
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

    public IConfigManager getConfigManager() {
        throw new AssertionError();
    }

    public KeyTypeSelection getKeyTypeSelection() {
        throw new AssertionError();
    }

    public boolean openGui(Player p) {
        throw new AssertionError();
    }

    public AEColor getColor() {
        throw new AssertionError();
    }

    public boolean recolourBlock(Direction side, AEColor newPaintedColor, Player who) {
        throw new AssertionError();
    }

    public void openCellInventoryMenu(Player player) {
    }

    public ItemStack getMainMenuIcon() {
        throw new AssertionError();
    }

    public void returnToMainMenu(Player player, ISubMenu subMenu) {
    }
}
