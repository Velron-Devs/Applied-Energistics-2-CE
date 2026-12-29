package appeng.items.spawner;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Gives one experience level. Sneaking uses up the whole stack. It cannot be placed.
 */
public class ExperienceCrystalBlockItem extends Item {
    public ExperienceCrystalBlockItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            var count = player.isShiftKeyDown() ? stack.getCount() : 1;
            player.giveExperienceLevels(count);
            stack.consume(count, player);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
