package appeng.core.definitions;

import java.util.function.Supplier;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import appeng.api.stacks.AEKey;
import appeng.platform.registries.DeferredItem;

public class ItemDefinition<T extends Item> implements ItemLike, Supplier<T> {
    public ItemDefinition(String englishName, DeferredItem<T> item) {
    }

    public String getEnglishName() {
        throw new AssertionError();
    }

    public ResourceLocation id() {
        throw new AssertionError();
    }

    public ItemStack stack() {
        throw new AssertionError();
    }

    public ItemStack stack(int stackSize) {
        throw new AssertionError();
    }

    public final boolean is(ItemStack comparableStack) {
        throw new AssertionError();
    }

    public final boolean is(AEKey key) {
        throw new AssertionError();
    }

    public T get() {
        throw new AssertionError();
    }

    public T asItem() {
        throw new AssertionError();
    }
}
