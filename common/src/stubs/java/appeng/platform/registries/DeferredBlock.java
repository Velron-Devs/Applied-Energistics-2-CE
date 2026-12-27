package appeng.platform.registries;

import java.util.function.Function;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

public class DeferredBlock<T extends Block> extends DeferredHolder<Block, T> implements ItemLike {
    protected DeferredBlock(ResourceKey<Block> key, Function<ResourceLocation, ? extends Block> factory) {
        super(key, factory);
    }

    public Item asItem() {
        throw new AssertionError();
    }
}
