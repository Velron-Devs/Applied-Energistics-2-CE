package appeng.integration.modules.accessories;

import java.util.List;
import java.util.TreeMap;

import io.wispforest.accessories.api.AccessoriesCapability;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * Only use when Accessories is installed.
 */
final class AccessoriesSlots {
    private AccessoriesSlots() {
    }

    static void addTo(Player player, List<ItemStack> stacks) {
        var capability = AccessoriesCapability.get(player);
        if (capability == null) {
            return;
        }
        // Sorted: this map does not promise the same order on both sides
        for (var container : new TreeMap<>(capability.getContainers()).values()) {
            var accessories = container.getAccessories();
            for (int i = 0; i < accessories.getContainerSize(); i++) {
                stacks.add(accessories.getItem(i));
            }
        }
    }
}
