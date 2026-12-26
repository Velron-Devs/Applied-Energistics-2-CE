package appeng.integration.modules.sophisticated;

import java.util.function.Consumer;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import net.neoforged.neoforge.items.ItemHandlerHelper;

import net.p3pp3rf1y.sophisticatedcore.api.IStorageWrapper;
import net.p3pp3rf1y.sophisticatedcore.upgrades.IPickupResponseUpgrade;

/**
 * Sends matching items the player picks up to the network or the backpack, whichever has priority.
 */
public class RemotePickupWrapper extends RemoteUpgradeWrapper implements IPickupResponseUpgrade {
    public RemotePickupWrapper(IStorageWrapper storageWrapper, ItemStack upgrade,
            Consumer<ItemStack> upgradeSaveHandler) {
        super(storageWrapper, upgrade, upgradeSaveHandler);
    }

    @Override
    public ItemStack pickup(Level level, ItemStack stack, boolean simulate) {
        if (level.isClientSide() || !isEnabled() || !(holder instanceof Player player) || player.isSpectator()
                || !getFilterLogic().matchesFilter(stack)) {
            return stack;
        }
        var network = network(level, player.position(), player);
        if (network == null) {
            return stack;
        }
        var rest = stack.copy();
        if (preferStorage()) {
            rest = ItemHandlerHelper.insertItem(storage().getInventoryForUpgradeProcessing(), rest, simulate);
            return network.insert(rest, simulate);
        }
        rest = network.insert(rest, simulate);
        return ItemHandlerHelper.insertItem(storage().getInventoryForUpgradeProcessing(), rest, simulate);
    }
}
