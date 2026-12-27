package appeng.integration.modules.accessories;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * FABRIC: What the Curios inventory is on NeoForge: the slots that Curios Fabric, Trinkets and Accessories add to the
 * player. All of these mods are optional.
 */
public final class WornItems {
    private static final boolean CURIOS = isReallyLoaded("curiosfabric");
    private static final boolean TRINKETS = isReallyLoaded("trinkets");
    private static final boolean ACCESSORIES = isReallyLoaded("accessories");

    private WornItems() {
    }

    /**
     * The compatibility layers of these mods pose as one of the others, for the same slots. Counting both would find
     * each item twice.
     */
    private static boolean isReallyLoaded(String modId) {
        return FabricLoader.getInstance().getModContainer(modId)
                .filter(mod -> mod.getMetadata().getId().equals(modId)).isPresent();
    }

    /**
     * @return The content of every slot, with the empty ones, in an order that is the same on the client and on the
     *         server: the position in this list identifies a slot. Changes to the stacks change what is worn.
     */
    public static List<ItemStack> get(Player player) {
        if (!CURIOS && !TRINKETS && !ACCESSORIES) {
            return List.of();
        }
        var stacks = new ArrayList<ItemStack>();
        if (CURIOS) {
            CuriosSlots.addTo(player, stacks);
        }
        if (TRINKETS) {
            TrinketsSlots.addTo(player, stacks);
        }
        if (ACCESSORIES) {
            AccessoriesSlots.addTo(player, stacks);
        }
        return stacks;
    }
}
