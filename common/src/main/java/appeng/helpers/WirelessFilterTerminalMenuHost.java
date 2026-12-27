package appeng.helpers;

import java.util.function.BiConsumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.player.Player;

import appeng.api.networking.IGridNode;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.ISubMenu;
import appeng.menu.locator.ItemMenuHostLocator;

public class WirelessFilterTerminalMenuHost<T extends WirelessTerminalItem>
        extends WirelessTerminalMenuHost<T> implements INetworkTerminalHost {
    public WirelessFilterTerminalMenuHost(T item, Player player, ItemMenuHostLocator locator,
            BiConsumer<Player, ISubMenu> returnToMainMenu) {
        super(item, player, locator, returnToMainMenu);
    }

    @Nullable
    @Override
    public IGridNode getGridNode() {
        return getLinkStatus().connected() ? getActionableNode() : null;
    }
}
