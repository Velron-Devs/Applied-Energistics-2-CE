package appeng.integration.modules.sophisticated;

import java.util.function.BooleanSupplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.Settings;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.ViewItems;
import appeng.api.implementations.menuobjects.ItemMenuHost;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionHost;
import appeng.api.storage.ILinkStatus;
import appeng.api.storage.ITerminalHost;
import appeng.api.storage.MEStorage;
import appeng.api.storage.SupplierStorage;
import appeng.api.util.IConfigManager;
import appeng.core.localization.PlayerMessages;
import appeng.me.storage.NullInventory;
import appeng.menu.ISubMenu;
import appeng.parts.reporting.CraftingTerminalPart;
import appeng.wireless.WirelessInventories;

/**
 * Host of the normal terminal screens of AE2 for the remote terminal and crafting upgrades.
 */
public class RemoteTerminalHost extends ItemMenuHost<Item> implements ITerminalHost, IActionHost, ISegmentedInventory {
    /** Only set on the server. */
    @Nullable
    private final RemoteUpgradeWrapper wrapper;
    private final BooleanSupplier stillOpen;
    private final InternalInventory craftingGrid;
    @Nullable
    private RemoteNetwork network;
    private ItemStack savedState;

    RemoteTerminalHost(Player player, RemoteTerminalLocator locator) {
        super(locator.upgrade().getItem(), player, locator);
        this.wrapper = locator.wrapper();
        this.stillOpen = locator.stillOpen();
        this.craftingGrid = WirelessInventories.create(this::getItemStack,
                net.minecraft.core.component.DataComponents.CONTAINER, 9, 64, isClientSide());
        this.savedState = locator.upgrade().copy();
        updateNetwork();
    }

    private void updateNetwork() {
        network = wrapper != null && getPlayer() instanceof ServerPlayer player
                ? wrapper.network(player.level(), player.position(), player)
                : null;
    }

    @Override
    public boolean isValid() {
        return super.isValid() && (wrapper == null || stillOpen.getAsBoolean());
    }

    @Override
    public void tick() {
        updateNetwork();
        if (wrapper != null && !ItemStack.isSameItemSameComponents(savedState, getItemStack())) {
            savedState = getItemStack().copy();
            wrapper.saveUpgrade();
        }
    }

    @Override
    public MEStorage getInventory() {
        return new SupplierStorage(() -> network != null ? network.storage() : NullInventory.of());
    }

    @Override
    public ILinkStatus getLinkStatus() {
        return network != null ? ILinkStatus.ofConnected()
                : ILinkStatus.ofDisconnected(PlayerMessages.OutOfRange.text());
    }

    @Nullable
    @Override
    public IGridNode getActionableNode() {
        return network != null ? network.accessPoint().getActionableNode() : null;
    }

    @Override
    public IConfigManager getConfigManager() {
        return IConfigManager.builder(this::getItemStack)
                .registerSetting(Settings.SORT_BY, SortOrder.NAME)
                .registerSetting(Settings.VIEW_MODE, ViewItems.ALL)
                .registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING)
                .build();
    }

    @Nullable
    @Override
    public InternalInventory getSubInventory(ResourceLocation id) {
        return CraftingTerminalPart.INV_CRAFTING.equals(id) ? craftingGrid : null;
    }

    @Override
    public void returnToMainMenu(Player player, ISubMenu subMenu) {
        if (player instanceof ServerPlayer serverPlayer && getLocator() instanceof RemoteTerminalLocator locator
                && locator.wrapper() != null && locator.stillOpen().getAsBoolean()
                && RemoteMenus.open(serverPlayer, locator.wrapper(), locator.stillOpen())) {
            return;
        }
        player.closeContainer();
    }

    @Override
    public ItemStack getMainMenuIcon() {
        return getItemStack();
    }
}
