package appeng.integration.modules.sophisticated;

import net.minecraft.world.entity.player.Inventory;

import appeng.api.storage.ITerminalHost;
import appeng.menu.me.items.CraftingTermMenu;

/**
 * Has its own class so that recipe viewers can register a recipe transfer handler for it.
 */
public class RemoteCraftingTermMenu extends CraftingTermMenu {
    public RemoteCraftingTermMenu(int id, Inventory inventory, ITerminalHost host) {
        super(RemoteMenus.CRAFTING.get(), id, inventory, host, true);
    }
}
