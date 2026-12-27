package appeng.util;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;

import appeng.api.stacks.GenericStack;

public final class GenericContainerHelper {
    @Nullable
    public static GenericStack getContainedFluidStack(ItemStack stack) {
        throw new AssertionError();
    }
}
