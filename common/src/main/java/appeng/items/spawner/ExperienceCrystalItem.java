package appeng.items.spawner;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Gives as much experience as a bottle o' enchanting. Sneaking uses up the whole stack.
 */
public class ExperienceCrystalItem extends Item {
    public ExperienceCrystalItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            var count = player.isShiftKeyDown() ? stack.getCount() : 1;
            var experience = 3 + level.random.nextInt(5) + level.random.nextInt(5);
            player.giveExperiencePoints((int) Math.min(Integer.MAX_VALUE, (long) experience * count));
            stack.consume(count, player);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
