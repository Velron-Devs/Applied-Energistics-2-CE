package appeng.platform.registries;

import java.util.function.Function;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

public class DeferredItem<T extends Item> extends DeferredHolder<Item, T> implements ItemLike {
    protected DeferredItem(ResourceKey<Item> key, Function<ResourceLocation, ? extends Item> factory) {
        super(key, factory);
    }

    public Item asItem() {
        throw new AssertionError();
    }

}
