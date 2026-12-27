package appeng.platform.registries;

import java.util.function.Function;
import java.util.function.Supplier;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

public class DeferredHolder<R, T extends R> implements Supplier<T> {
    protected DeferredHolder(ResourceKey<R> key, Function<ResourceLocation, ? extends R> factory) {
    }

    public T get() {
        throw new AssertionError();
    }

}
