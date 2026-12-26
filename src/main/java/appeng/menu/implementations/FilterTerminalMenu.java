package appeng.menu.implementations;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.jetbrains.annotations.Nullable;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;

import appeng.api.behaviors.ContainerItemStrategies;
import appeng.api.networking.IGrid;
import appeng.api.storage.ILinkStatus;
import appeng.core.network.clientbound.SetLinkStatusPacket;
import appeng.helpers.INetworkTerminalHost;
import appeng.menu.guisync.LinkStatusAwareMenu;
import appeng.api.stacks.GenericStack;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.core.definitions.AEItems;
import appeng.core.network.clientbound.FilterTerminalPacket;
import appeng.helpers.IConfigInvHost;
import appeng.helpers.InventoryAction;
import appeng.menu.AEBaseMenu;
import appeng.parts.AEBasePart;
import appeng.parts.automation.FormationPlanePart;
import appeng.parts.automation.IOBusPart;
import appeng.parts.reporting.FilterTerminalPart;
import appeng.parts.storagebus.StorageBusPart;

/**
 * Lists the filters of all storage buses, import/export buses and formation planes on the grid.
 *
 * @see appeng.client.gui.implementations.FilterTerminalScreen
 */
public class FilterTerminalMenu extends AEBaseMenu implements LinkStatusAwareMenu {

    public static final MenuType<FilterTerminalMenu> TYPE = MenuTypeBuilder
            .create(FilterTerminalMenu::new, FilterTerminalPart.class)
            .build("filterterminal");

    private static final List<Class<? extends AEBasePart>> DEVICE_CLASSES = List.of(
            StorageBusPart.class, IOBusPart.class, FormationPlanePart.class);

    // 0 is used by inventory actions that target normal slots
    private static long nextDeviceId = 1;

    private final INetworkTerminalHost host;
    private ILinkStatus linkStatus = ILinkStatus.ofDisconnected();
    private final Map<AEBasePart, Tracker> trackers = new IdentityHashMap<>();
    private final Long2ObjectOpenHashMap<Tracker> byId = new Long2ObjectOpenHashMap<>();
    private boolean initialUpdateSent;

    public FilterTerminalMenu(int id, Inventory ip, FilterTerminalPart host) {
        this(TYPE, id, ip, host, true);
    }

    protected FilterTerminalMenu(MenuType<?> menuType, int id, Inventory ip, INetworkTerminalHost host,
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

        var devices = findDevices(getGrid());

        boolean fullUpdate = !initialUpdateSent || devices.size() != trackers.size()
                || !devices.stream().allMatch(trackers::containsKey);
        if (fullUpdate) {
            initialUpdateSent = true;
            trackers.clear();
            byId.clear();
            sendPacketToClient(new FilterTerminalPacket(true, List.of()));
            for (var part : devices) {
                var tracker = new Tracker(part, nextDeviceId++);
                trackers.put(part, tracker);
                byId.put(tracker.id, tracker);
            }
        }

        // Devices are sent individually to keep the packets small
        for (var tracker : trackers.values()) {
            var current = tracker.snapshot();
            if (!current.equals(tracker.sent)) {
                tracker.sent = current;
                sendPacketToClient(new FilterTerminalPacket(false, List.of(current)));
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

    private static List<AEBasePart> findDevices(@Nullable IGrid grid) {
        var result = new ArrayList<AEBasePart>();
        if (grid == null) {
            return result;
        }

        for (var machineClass : grid.getMachineClasses()) {
            if (DEVICE_CLASSES.stream().anyMatch(c -> c.isAssignableFrom(machineClass))) {
                result.addAll(grid.getActiveMachines(machineClass.asSubclass(AEBasePart.class)));
            }
        }
        return result;
    }

    /**
     * Handles clicks on the filter slot of a device.
     */
    @Override
    public void doAction(ServerPlayer player, InventoryAction action, int slot, long id) {
        var tracker = byId.get(id);
        if (tracker == null || getGrid() == null) {
            // Either a click on a player slot or the device has just been removed
            if (id == 0) {
                super.doAction(player, action, slot, id);
            }
            return;
        }

        var config = ((IConfigInvHost) tracker.part).getConfig();
        if (slot < 0 || slot >= tracker.usableSlots()) {
            return;
        }

        var carried = getCarried();
        if (action == InventoryAction.SHIFT_CLICK) {
            config.setStack(slot, null);
        } else if (action == InventoryAction.PICKUP_OR_SET_DOWN
                || action == InventoryAction.SPLIT_OR_PLACE_SINGLE) {
            if (carried.isEmpty()) {
                config.setStack(slot, null);
                return;
            }

            GenericStack filter = null;
            // Right-clicking with a filled container sets the filter to its content
            if (action == InventoryAction.SPLIT_OR_PLACE_SINGLE) {
                var emptying = ContainerItemStrategies.getEmptyingAction(carried);
                if (emptying != null && config.isAllowedIn(slot, emptying.what())) {
                    filter = new GenericStack(emptying.what(), 1);
                }
            }
            if (filter == null) {
                filter = config.createMenuWrapper().convertToSuitableStack(carried);
            }
            if (filter != null && config.isAllowedIn(slot, filter.what())) {
                config.setStack(slot, filter);
            }
        }
    }

    private static class Tracker {
        private final AEBasePart part;
        private final long id;
        private FilterTerminalPacket.Device sent;

        Tracker(AEBasePart part, long id) {
            this.part = part;
            this.id = id;
        }

        int usableSlots() {
            var cards = part instanceof IUpgradeableObject upgradeable
                    ? upgradeable.getUpgrades().getInstalledUpgrades(AEItems.CAPACITY_CARD)
                    : 0;
            return Math.min(18 + cards * 9, ((IConfigInvHost) part).getConfig().size());
        }

        FilterTerminalPacket.Device snapshot() {
            var config = ((IConfigInvHost) part).getConfig();
            var size = usableSlots();
            var filters = new ArrayList<GenericStack>(size);
            for (int i = 0; i < size; i++) {
                filters.add(config.getStack(i));
            }

            var level = part.getLevel();
            var pos = part.getBlockEntity().getBlockPos();
            var side = part.getSide();
            var target = level.getBlockState(pos.relative(side)).getBlock().asItem();
            var location = level.dimension().location() + "," + pos.asLong() + "," + side.getName();

            return new FilterTerminalPacket.Device(id, location, part.getName(), part.getPartItem().asItem(), target,
                    filters);
        }
    }
}
