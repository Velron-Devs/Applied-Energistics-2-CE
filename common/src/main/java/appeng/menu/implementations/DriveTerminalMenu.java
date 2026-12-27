package appeng.menu.implementations;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGrid;
import appeng.api.storage.ILinkStatus;
import appeng.api.storage.StorageCells;
import appeng.api.storage.cells.CellState;
import appeng.blockentity.storage.DriveBlockEntity;
import appeng.core.network.clientbound.DriveTerminalPacket;
import appeng.core.network.clientbound.SetLinkStatusPacket;
import appeng.helpers.INetworkTerminalHost;
import appeng.helpers.InventoryAction;
import appeng.me.cells.BasicCellInventory;
import appeng.menu.AEBaseMenu;
import appeng.menu.guisync.LinkStatusAwareMenu;
import appeng.parts.reporting.DriveTerminalPart;

/**
 * Lists all drives on the grid and allows their storage cells to be taken out, inserted and swapped.
 *
 * @see appeng.client.gui.implementations.DriveTerminalScreen
 */
public class DriveTerminalMenu extends AEBaseMenu implements LinkStatusAwareMenu {

    public static final MenuType<DriveTerminalMenu> TYPE = MenuTypeBuilder
            .create(DriveTerminalMenu::new, DriveTerminalPart.class)
            .build("driveterminal");

    // 0 is used by inventory actions that target normal slots
    private static long nextDriveId = 1;

    private final INetworkTerminalHost host;
    private ILinkStatus linkStatus = ILinkStatus.ofDisconnected();
    private final Map<DriveBlockEntity, Tracker> trackers = new IdentityHashMap<>();
    private final Map<Long, Tracker> byId = new LinkedHashMap<>();
    private boolean initialUpdateSent;

    public DriveTerminalMenu(int id, Inventory ip, DriveTerminalPart host) {
        this(TYPE, id, ip, host, true);
    }

    protected DriveTerminalMenu(MenuType<?> menuType, int id, Inventory ip, INetworkTerminalHost host,
            boolean bindInventory) {
        super(menuType, id, ip, host);
        this.host = host;
        if (bindInventory) {
            this.createPlayerInventorySlots(ip);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isClientSide()) {
            return;
        }

        super.broadcastChanges();
        updateLinkStatus();

        var drives = findDrives(getGrid());

        boolean fullUpdate = !initialUpdateSent || drives.size() != trackers.size()
                || !drives.stream().allMatch(trackers::containsKey);
        if (fullUpdate) {
            initialUpdateSent = true;
            trackers.clear();
            byId.clear();
            sendPacketToClient(new DriveTerminalPacket(true, List.of()));
            for (var drive : drives) {
                var tracker = new Tracker(drive, nextDriveId++);
                trackers.put(drive, tracker);
                byId.put(tracker.id, tracker);
            }
        }

        // Drives are sent individually to keep the packets small
        for (var tracker : byId.values()) {
            var current = tracker.snapshot();
            if (!current.equals(tracker.sent)) {
                tracker.sent = current;
                sendPacketToClient(new DriveTerminalPacket(false, List.of(current)));
            }
        }
    }

    public ILinkStatus getLinkStatus() {
        return linkStatus;
    }

    private void updateLinkStatus() {
        var current = host.getLinkStatus();
        if (!Objects.equals(linkStatus, current)) {
            linkStatus = current;
            sendPacketToClient(new SetLinkStatusPacket(current));
        }
    }

    @Override
    public void setLinkStatus(ILinkStatus linkStatus) {
        this.linkStatus = linkStatus;
    }

    @Nullable
    private IGrid getGrid() {
        var node = host.getGridNode();
        if (node != null && node.isActive()) {
            return node.getGrid();
        }
        return null;
    }

    private static List<DriveBlockEntity> findDrives(@Nullable IGrid grid) {
        var result = new ArrayList<DriveBlockEntity>();
        if (grid == null) {
            return result;
        }

        for (var machineClass : grid.getMachineClasses()) {
            if (DriveBlockEntity.class.isAssignableFrom(machineClass)) {
                result.addAll(grid.getMachines(machineClass.asSubclass(DriveBlockEntity.class)));
            }
        }
        return result;
    }

    /**
     * The drive might have been removed or disconnected since the client has been told about it.
     */
    private boolean isStillValid(DriveBlockEntity drive) {
        var grid = getGrid();
        return grid != null && !drive.isRemoved() && drive.getMainNode().getGrid() == grid;
    }

    /**
     * Handles clicks on the cell slot of a drive.
     */
    @Override
    public void doAction(ServerPlayer player, InventoryAction action, int slot, long id) {
        if (id == 0) {
            super.doAction(player, action, slot, id);
            return;
        }

        var tracker = byId.get(id);
        if (tracker == null || !isStillValid(tracker.drive)) {
            return;
        }

        var cells = tracker.drive.getInternalInventory();
        if (slot < 0 || slot >= cells.size()) {
            return;
        }

        if (action == InventoryAction.SHIFT_CLICK) {
            if (player.getInventory().getFreeSlot() != -1) {
                var taken = cells.extractItem(slot, 1, false);
                if (!taken.isEmpty() && !player.getInventory().add(taken)) {
                    cells.setItemDirect(slot, taken);
                }
            }
        } else if (action == InventoryAction.PICKUP_OR_SET_DOWN) {
            swapWithCarried(cells, slot);
        }
    }

    private void swapWithCarried(InternalInventory cells, int slot) {
        var carried = getCarried();
        var present = !cells.getStackInSlot(slot).isEmpty();

        if (carried.isEmpty()) {
            if (present) {
                setCarried(cells.extractItem(slot, 1, false));
            }
        } else if (StorageCells.isCellHandled(carried)) {
            if (!present) {
                if (cells.insertItem(slot, carried.copyWithCount(1), false).isEmpty()) {
                    carried.shrink(1);
                }
            } else if (carried.getCount() == 1) {
                var taken = cells.extractItem(slot, 1, false);
                if (cells.insertItem(slot, carried.copy(), false).isEmpty()) {
                    setCarried(taken);
                } else {
                    cells.setItemDirect(slot, taken);
                }
            }
        }
    }

    /**
     * Shift-clicking a cell in the player inventory puts it into the first free drive slot.
     */
    @Override
    protected int transferStackToMenu(ItemStack input) {
        if (!StorageCells.isCellHandled(input)) {
            return 0;
        }

        for (var tracker : byId.values()) {
            if (!isStillValid(tracker.drive)) {
                continue;
            }
            var cells = tracker.drive.getInternalInventory();
            for (int i = 0; i < cells.size(); i++) {
                if (cells.getStackInSlot(i).isEmpty()
                        && cells.insertItem(i, input.copyWithCount(1), false).isEmpty()) {
                    return 1;
                }
            }
        }
        return 0;
    }

    private static class Tracker {
        private final DriveBlockEntity drive;
        private final long id;
        private DriveTerminalPacket.Drive sent;

        Tracker(DriveBlockEntity drive, long id) {
            this.drive = drive;
            this.id = id;
        }

        DriveTerminalPacket.Drive snapshot() {
            var inventory = drive.getInternalInventory();
            var cells = new ArrayList<DriveTerminalPacket.Cell>(drive.getCellCount());
            for (int i = 0; i < drive.getCellCount(); i++) {
                var stack = inventory.getStackInSlot(i);
                if (stack.isEmpty()) {
                    cells.add(null);
                    continue;
                }

                long usedBytes = 0;
                long totalBytes = 0;
                long usedTypes = 0;
                long totalTypes = 0;
                var cell = drive.getOriginalCellInventory(i);
                if (cell instanceof BasicCellInventory basic) {
                    usedBytes = basic.getUsedBytes();
                    totalBytes = basic.getTotalBytes();
                    if (basic.hasTypeLimit()) {
                        usedTypes = basic.getStoredItemTypes();
                        totalTypes = basic.getTotalItemTypes();
                    }
                }
                var state = cell != null ? cell.getStatus() : CellState.ABSENT;

                cells.add(new DriveTerminalPacket.Cell(stack.getItem(), stack.getHoverName(), state, usedBytes,
                        totalBytes, usedTypes, totalTypes));
            }

            var name = drive.getCustomName() != null ? drive.getCustomName()
                    : Component.translatable(drive.getBlockState().getBlock().getDescriptionId());
            var position = drive.getBlockPos().toShortString() + " (" + drive.getLevel().dimension().location() + ")";

            return new DriveTerminalPacket.Drive(id, name, position, drive.getMainNode().isOnline(),
                    drive.getPriority(), cells);
        }
    }
}
