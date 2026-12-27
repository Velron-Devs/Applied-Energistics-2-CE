package appeng.hooks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.LevelReader;

/**
 * NeoForge has these methods in every item. Fabric's version of this interface recreates them.
 */
public interface AEToolItem {
    default InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        throw new AssertionError();
    }

    default boolean doesSneakBypassUse(ItemStack stack, LevelReader level, BlockPos pos, Player player) {
        throw new AssertionError();
    }
}
