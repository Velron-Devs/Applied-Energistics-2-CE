package appeng.helpers.machines;

import net.minecraft.world.item.ItemStack;

import appeng.core.definitions.AEItems;

public final class UpgradeCards {
    private UpgradeCards() {
    }

    public static boolean accepts(ItemStack stack) {
        return stack.is(AEItems.SPEED_CARD.asItem());
    }
}
