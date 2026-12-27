package appeng.parts.storage;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

import appeng.api.implementations.blockentities.IChestOrDrive;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNodeListener;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.api.storage.IStorageMounts;
import appeng.api.storage.IStorageProvider;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageCells;
import appeng.api.storage.cells.CellState;
import appeng.api.storage.cells.StorageCell;
import appeng.blockentity.inventory.AppEngCellInventory;
import appeng.core.AppEng;
import appeng.helpers.IPriorityHost;
import appeng.items.parts.PartModels;
import appeng.me.storage.DriveWatcher;
import appeng.menu.ISubMenu;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.CellDockMenu;
import appeng.menu.locator.MenuLocators;
import appeng.parts.AEBasePart;
import appeng.parts.PartModel;
import appeng.util.InteractionUtil;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.InternalInventoryHost;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Adds a single storage cell to the network, like a drive with one slot. Based on MEGA Cells (LGPL-3.0).
 */
public class CellDockPart extends AEBasePart
        implements InternalInventoryHost, IChestOrDrive, IStorageProvider, IPriorityHost {
    @PartModels
    public static final ResourceLocation MODEL_BASE = AppEng.makeId("part/cell_dock");
    private static final IPartModel MODEL = new PartModel(MODEL_BASE);

    private final AppEngCellInventory cellInventory = new AppEngCellInventory(this, 1);
    @Nullable
    private DriveWatcher cellWatcher;
    private boolean cached;
    private boolean wasOnline;
    private int priority;

    private Item clientCell = Items.AIR;
    private CellState clientCellState = CellState.ABSENT;
    private byte spin;

    public CellDockPart(IPartItem<?> partItem) {
        super(partItem);
        getMainNode()
                .setIdlePowerUsage(0.5)
                .setFlags(GridFlags.REQUIRE_CHANNEL)
                .addService(IStorageProvider.class, this);
        cellInventory.setFilter(new CellFilter());
    }

    @Override
    public void readFromNBT(CompoundTag data, HolderLookup.Provider registries) {
        super.readFromNBT(data, registries);
        cellInventory.setItemDirect(0, ItemStack.parseOptional(registries, data.getCompound("cell")));
        priority = data.getInt("priority");
        spin = data.getByte("spin");
    }

    @Override
    public void writeToNBT(CompoundTag data, HolderLookup.Provider registries) {
        super.writeToNBT(data, registries);
        cellInventory.persist();
        data.put("cell", getCell().saveOptional(registries));
        data.putInt("priority", priority);
        data.putByte("spin", spin);
    }

    @Override
    public boolean readFromStream(RegistryFriendlyByteBuf data) {
        var changed = super.readFromStream(data);
        var oldCell = clientCell;
        var oldState = clientCellState;
        var oldSpin = spin;
        clientCell = Item.byId(data.readVarInt());
        clientCellState = data.readEnum(CellState.class);
        spin = data.readByte();
        return changed || oldCell != clientCell || oldState != clientCellState || oldSpin != spin;
    }

    @Override
    public void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeVarInt(Item.getId(getCell().getItem()));
        data.writeEnum(getCellStatus(0));
        data.writeByte(spin);
    }

    @Override
    public void writeVisualStateToNBT(CompoundTag data) {
        super.writeVisualStateToNBT(data);
        data.putString("cellId", BuiltInRegistries.ITEM.getKey(getCellItem(0)).toString());
        data.putString("cellStatus", getCellStatus(0).name());
        data.putByte("spin", spin);
    }

    @Override
    public void readVisualStateFromNBT(CompoundTag data) {
        super.readVisualStateFromNBT(data);
        var id = ResourceLocation.tryParse(data.getString("cellId"));
        clientCell = id == null ? Items.AIR : BuiltInRegistries.ITEM.get(id);
        clientCellState = CellState.ABSENT;
        for (var state : CellState.values()) {
            if (state.name().equals(data.getString("cellStatus"))) {
                clientCellState = state;
            }
        }
        spin = data.getByte("spin");
    }

    @Override
    protected void onMainNodeStateChanged(IGridNodeListener.State reason) {
        super.onMainNodeStateChanged(reason);
        var online = getMainNode().isOnline();
        if (online != wasOnline) {
            wasOnline = online;
            IStorageProvider.requestUpdate(getMainNode());
            getHost().markForUpdate();
        }
    }

    @Override
    public boolean onUseWithoutItem(Player player, Vec3 pos) {
        if (!isClientSide()) {
            MenuOpener.open(CellDockMenu.TYPE, player, MenuLocators.forPart(this));
        }
        return true;
    }

    @Override
    public boolean onUseItemOn(ItemStack heldItem, Player player, InteractionHand hand, Vec3 pos) {
        if (InteractionUtil.canWrenchRotate(heldItem)) {
            if (!isClientSide()) {
                spin = (byte) ((spin + 1) % 4);
                getHost().markForSave();
                getHost().markForUpdate();
            }
            return true;
        }
        return super.onUseItemOn(heldItem, player, hand, pos);
    }

    @Override
    public void onPlacement(Player player) {
        super.onPlacement(player);
        if (getSide() == Direction.UP || getSide() == Direction.DOWN) {
            spin = (byte) (Mth.floor(player.getYRot() * 4F / 360F + 2.5D) & 3);
        }
    }

    @Override
    public void returnToMainMenu(Player player, ISubMenu subMenu) {
        MenuOpener.returnTo(CellDockMenu.TYPE, player, MenuLocators.forPart(this));
    }

    @Override
    public ItemStack getMainMenuIcon() {
        return new ItemStack(getPartItem().asItem());
    }

    @Override
    public void addAdditionalDrops(List<ItemStack> drops, boolean wrenched) {
        super.addAdditionalDrops(drops, wrenched);
        if (!getCell().isEmpty()) {
            drops.add(getCell());
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        cellInventory.clear();
    }

    public InternalInventory getCellSlot() {
        return cellInventory;
    }

    private ItemStack getCell() {
        return cellInventory.getStackInSlot(0);
    }

    public byte getSpin() {
        return spin;
    }

    @Override
    public int getCellCount() {
        return 1;
    }

    @Override
    public boolean isCellBlinking(int slot) {
        return false;
    }

    @Override
    public Item getCellItem(int slot) {
        return isClientSide() ? clientCell : getCell().getItem();
    }

    @Nullable
    @Override
    public MEStorage getCellInventory(int slot) {
        return slot == 0 ? cellWatcher : null;
    }

    @Nullable
    @Override
    public StorageCell getOriginalCellInventory(int slot) {
        return slot == 0 && cellWatcher != null ? cellWatcher.getCell() : null;
    }

    @Override
    public CellState getCellStatus(int slot) {
        if (isClientSide()) {
            return clientCellState;
        }
        return slot == 0 && cellWatcher != null ? cellWatcher.getStatus() : CellState.ABSENT;
    }

    @Override
    public void mountInventories(IStorageMounts storageMounts) {
        if (getMainNode().isOnline()) {
            updateCell();
            if (cellWatcher != null) {
                storageMounts.mount(cellWatcher, priority);
            }
        }
    }

    @Override
    public void saveChangedInventory(AppEngInternalInventory inv) {
        getHost().markForSave();
        getHost().markForUpdate();
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        cached = false;
        updateCell();
        IStorageProvider.requestUpdate(getMainNode());
    }

    private void updateCell() {
        if (cached) {
            return;
        }
        cellWatcher = null;
        cellInventory.setHandler(0, null);
        var power = 0.5;
        var cell = StorageCells.getCellInventory(getCell(), this::onCellContentChanged);
        if (cell != null) {
            cellWatcher = new DriveWatcher(cell, () -> getHost().markForUpdate());
            cellInventory.setHandler(0, cell);
            power += cell.getIdleDrain();
        }
        getMainNode().setIdlePowerUsage(power);
        cached = true;
    }

    private void onCellContentChanged() {
        getLevel().blockEntityChanged(getBlockEntity().getBlockPos());
    }

    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public void setPriority(int newValue) {
        priority = newValue;
        getHost().markForSave();
        IStorageProvider.requestUpdate(getMainNode());
    }

    @Override
    public void getBoxes(IPartCollisionHelper bch) {
        bch.addBox(3, 3, 12, 13, 13, 16);
        bch.addBox(5, 5, 11, 11, 11, 12);
    }

    @Override
    public IPartModel getStaticModels() {
        return MODEL;
    }

    /**
     * Drawn by appeng.client.render.CellDockPartRenderer, which this class can't refer to: it is also loaded on
     * servers.
     */
    @Override
    public boolean requireDynamicRender() {
        return true;
    }

    private static class CellFilter implements IAEItemFilter {
        @Override
        public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
            return StorageCells.isCellHandled(stack);
        }
    }
}
