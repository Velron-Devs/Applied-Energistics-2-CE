package appeng.hooks;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.player.Player;

/**
 * FABRIC: Who is taking the result out of a crafting grid, as NeoForge's CommonHooks#getCraftingPlayer. Recipes can ask
 * for it while they work out what remains in the grid.
 */
public final class CraftingPlayer {
    private static final ThreadLocal<Player> PLAYER = new ThreadLocal<>();

    private CraftingPlayer() {
    }

    @Nullable
    public static Player get() {
        return PLAYER.get();
    }

    public static void set(@Nullable Player player) {
        if (player == null) {
            PLAYER.remove();
        } else {
            PLAYER.set(player);
        }
    }
}
