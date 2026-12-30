package appeng.integration.modules.sophisticated;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import appeng.api.config.Actionable;
import appeng.api.ids.AEComponents;
import appeng.api.implementations.blockentities.IWirelessAccessPoint;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageHelper;
import appeng.blockentity.networking.WirelessAccessPointBlockEntity;
import appeng.util.Platform;

/**
 * Access of a linked upgrade to its network. Only resolved on the server, and only if the network is powered and one of
 * its wireless access points covers the position of the user.
 */
public record RemoteNetwork(IGrid grid, IWirelessAccessPoint accessPoint, IActionSource source) {

    @Nullable
    public static RemoteNetwork find(ItemStack upgrade, Level level, Vec3 position, @Nullable Player player) {
        var target = upgrade.get(AEComponents.WIRELESS_LINK_TARGET);
        if (target == null || !(level instanceof ServerLevel serverLevel)) {
            return null;
        }
        var linkedLevel = serverLevel.getServer().getLevel(target.dimension());
        if (linkedLevel == null) {
            return null;
        }
        var blockEntity = Platform.getTickingBlockEntity(linkedLevel, target.pos());
        IGrid grid = null;
        if (blockEntity instanceof IWirelessAccessPoint accessPoint) {
            grid = accessPoint.getGrid();
        } else if (blockEntity != null) {
            var host = GridHelper.getNodeHost(linkedLevel, target.pos());
            for (var side : Direction.values()) {
                var node = host != null ? host.getGridNode(side) : null;
                if (node != null) {
                    grid = node.getGrid();
                    break;
                }
            }
        }
        if (grid == null || !grid.getEnergyService().isNetworkPowered()) {
            return null;
        }

        for (var wap : grid.getMachines(WirelessAccessPointBlockEntity.class)) {
            if (wap.isActive() && wap.covers(level, position)) {
                var source = player != null ? IActionSource.ofPlayer(player, wap) : IActionSource.ofMachine(wap);
                return new RemoteNetwork(grid, wap, source);
            }
        }
        return null;
    }

    public MEStorage storage() {
        return grid.getStorageService().getInventory();
    }

    public long insert(AEKey what, long amount, Actionable mode) {
        return StorageHelper.poweredInsert(grid.getEnergyService(), storage(), what, amount, source, mode);
    }

    public long extract(AEKey what, long amount, Actionable mode) {
        return StorageHelper.poweredExtraction(grid.getEnergyService(), storage(), what, amount, source, mode);
    }

    /**
     * @return What did not fit into the network.
     */
    public ItemStack insert(ItemStack stack, boolean simulate) {
        if (stack.isEmpty()) {
            return stack;
        }
        long inserted = insert(AEItemKey.of(stack), stack.getCount(),
                simulate ? Actionable.SIMULATE : Actionable.MODULATE);
        return inserted >= stack.getCount() ? ItemStack.EMPTY : stack.copyWithCount(stack.getCount() - (int) inserted);
    }

    /**
     * Extracts at most one stack of the given item.
     */
    public ItemStack extract(ItemStack wanted, int amount) {
        var key = AEItemKey.of(wanted);
        if (key == null || amount <= 0) {
            return ItemStack.EMPTY;
        }
        long extracted = extract(key, Math.min(amount, wanted.getMaxStackSize()), Actionable.MODULATE);
        return extracted <= 0 ? ItemStack.EMPTY : key.toStack((int) extracted);
    }
}
