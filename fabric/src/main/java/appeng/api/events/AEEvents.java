package appeng.api.events;

import java.util.List;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;

/**
 * FABRIC: What AE2 tells other mods through NeoForge's own events there. Neither Fabric nor Minecraft has an event for
 * these, so mods register here to hear about them.
 */
public final class AEEvents {
    /**
     * A player, or the fake player of a machine, crafted an item with AE2. NeoForge: PlayerEvent.ItemCraftedEvent.
     */
    public static final Event<ItemCrafted> ITEM_CRAFTED = EventFactory.createArrayBacked(ItemCrafted.class,
            listeners -> (player, crafted, grid) -> {
                for (var listener : listeners) {
                    listener.onItemCrafted(player, crafted, grid);
                }
            });

    /**
     * A player's tool broke while using it in one of AE2's screens. NeoForge: PlayerDestroyItemEvent.
     */
    public static final Event<ToolBroken> TOOL_BROKEN = EventFactory.createArrayBacked(ToolBroken.class,
            listeners -> (player, before) -> {
                for (var listener : listeners) {
                    listener.onToolBroken(player, before);
                }
            });

    /**
     * Tiny TNT is about to hurt entities. NeoForge: ExplosionEvent.Detonate.
     */
    public static final Event<TinyTntDetonate> TINY_TNT_DETONATE = EventFactory.createArrayBacked(
            TinyTntDetonate.class,
            listeners -> (level, explosion, entities) -> {
                for (var listener : listeners) {
                    listener.onDetonate(level, explosion, entities);
                }
            });

    private AEEvents() {
    }

    @FunctionalInterface
    public interface ItemCrafted {
        /**
         * @param grid What it was crafted from.
         */
        void onItemCrafted(Player player, ItemStack crafted, Container grid);
    }

    @FunctionalInterface
    public interface ToolBroken {
        /**
         * @param before A copy of the tool from before it broke.
         */
        void onToolBroken(Player player, ItemStack before);
    }

    @FunctionalInterface
    public interface TinyTntDetonate {
        /**
         * @param entities The entities that will be hurt. Remove one to protect it.
         */
        void onDetonate(Level level, Explosion explosion, List<Entity> entities);
    }
}
