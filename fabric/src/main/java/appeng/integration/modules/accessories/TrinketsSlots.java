package appeng.integration.modules.accessories;

import java.util.List;
import java.util.TreeMap;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import dev.emi.trinkets.api.TrinketsApi;

/**
 * Only use when Trinkets is installed.
 */
final class TrinketsSlots {
    private TrinketsSlots() {
    }

    static void addTo(Player player, List<ItemStack> stacks) {
        TrinketsApi.getTrinketComponent(player).ifPresent(component -> {
            // Sorted: these maps do not promise the same order on both sides
            for (var group : new TreeMap<>(component.getInventory()).values()) {
                for (var slot : new TreeMap<>(group).values()) {
                    for (int i = 0; i < slot.getContainerSize(); i++) {
                        stacks.add(slot.getItem(i));
                    }
                }
            }
        });
    }
}
