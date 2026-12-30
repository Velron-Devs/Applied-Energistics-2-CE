package appeng.items.agriculture;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Edible, and clears all effects like a milk bucket.
 */
public class MilkProteinItem extends Item {
    public MilkProteinItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide()) {
            entity.removeAllEffects();
        }
        return super.finishUsingItem(stack, level, entity);
    }
}
