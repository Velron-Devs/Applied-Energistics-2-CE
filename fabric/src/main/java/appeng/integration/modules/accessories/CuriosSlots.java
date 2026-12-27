package appeng.integration.modules.accessories;

import java.util.List;
import java.util.TreeMap;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import dev.arakiel.curiosfabric.api.CuriosApi;

/**
 * Only use when Curios Fabric is installed.
 */
final class CuriosSlots {
    private CuriosSlots() {
    }

    static void addTo(Player player, List<ItemStack> stacks) {
        CuriosApi.getCuriosInventory(player).ifPresent(inventory -> {
            // Sorted: this map does not promise the same order on both sides
            for (var handler : new TreeMap<>(inventory.getCurios()).values()) {
                var slots = handler.getStacks();
                for (int i = 0; i < slots.getSlots(); i++) {
                    stacks.add(slots.getStackInSlot(i));
                }
            }
        });
    }
}
