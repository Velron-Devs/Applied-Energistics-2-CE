package appeng.integration.modules.accessories;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * FABRIC: What the Curios inventory is on NeoForge: the slots that Trinkets and Accessories add to the player. Both
 * mods are optional.
 */
public final class WornItems {
    private static final boolean ACCESSORIES = FabricLoader.getInstance().isModLoaded("accessories");
    /**
     * The compatibility layer of Accessories poses as Trinkets, for the same slots. Counting both would find each item
     * twice.
     */
    private static final boolean TRINKETS = FabricLoader.getInstance().getModContainer("trinkets")
            .filter(mod -> mod.getMetadata().getId().equals("trinkets")).isPresent();

    private WornItems() {
    }

    /**
     * @return The content of every slot, with the empty ones, in an order that is the same on the client and on the
     *         server: the position in this list identifies a slot. Changes to the stacks change what is worn.
     */
    public static List<ItemStack> get(Player player) {
        if (!TRINKETS && !ACCESSORIES) {
            return List.of();
        }
        var stacks = new ArrayList<ItemStack>();
        if (TRINKETS) {
            TrinketsSlots.addTo(player, stacks);
        }
        if (ACCESSORIES) {
            AccessoriesSlots.addTo(player, stacks);
        }
        return stacks;
    }
}
