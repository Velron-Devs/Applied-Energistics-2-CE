package appeng.platform.registries;

import java.util.function.Function;
import java.util.function.Supplier;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class DeferredRegister<T> {
    protected DeferredRegister(ResourceKey<? extends Registry<T>> registryKey, String namespace) {
    }

    public static <T> DeferredRegister<T> create(ResourceKey<? extends Registry<T>> registryKey, String namespace) {
        throw new AssertionError();
    }

    /** Lets worlds and items saved with the old id load as the new one. */
    public void addAlias(ResourceLocation from, ResourceLocation to) {
        throw new AssertionError();
    }

    public static Blocks createBlocks(String namespace) {
        throw new AssertionError();
    }

    public static Items createItems(String namespace) {
        throw new AssertionError();
    }

    public <I extends T> DeferredHolder<T, I> register(String name, Supplier<? extends I> sup) {
        throw new AssertionError();
    }

    public static class Blocks extends DeferredRegister<Block> {
        protected Blocks(String namespace) {
            super(Registries.BLOCK, namespace);
        }

        public <B extends Block> DeferredBlock<B> register(String name, Supplier<? extends B> sup) {
            throw new AssertionError();
        }

    }

    public static class Items extends DeferredRegister<Item> {
        protected Items(String namespace) {
            super(Registries.ITEM, namespace);
        }

        public <I extends Item> DeferredItem<I> register(String name, Supplier<? extends I> sup) {
            throw new AssertionError();
        }

        public <I extends Item> DeferredItem<I> registerItem(String name, Function<Item.Properties, ? extends I> func) {
            throw new AssertionError();
        }

    }
}
