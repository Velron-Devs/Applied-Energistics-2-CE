package appeng.api.behaviors;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.GenericStack;

class FluidContainerItemStrategy implements ContainerItemStrategy<AEFluidKey, Object> {
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        throw new AssertionError();
    }

    @Override
    public Object findCarriedContext(Player player, AbstractContainerMenu menu) {
        throw new AssertionError();
    }

    @Override
    public long extract(Object context, AEFluidKey what, long amount, Actionable mode) {
        throw new AssertionError();
    }

    @Override
    public long insert(Object context, AEFluidKey what, long amount, Actionable mode) {
        throw new AssertionError();
    }

    @Override
    public void playFillSound(Player player, AEFluidKey what) {
        throw new AssertionError();
    }

    @Override
    public void playEmptySound(Player player, AEFluidKey what) {
        throw new AssertionError();
    }

    @Override
    public GenericStack getExtractableContent(Object context) {
        throw new AssertionError();
    }
}
