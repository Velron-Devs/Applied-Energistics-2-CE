package appeng.platform.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

/**
 * Lets shared code name NeoForge's class of the same name. Items and blocks use NeoForge's own subclasses, which this
 * class inherits as {@code DeferredRegister.Items} and {@code DeferredRegister.Blocks}.
 */
public class DeferredRegister<T> extends net.neoforged.neoforge.registries.DeferredRegister<T> {
    protected DeferredRegister(ResourceKey<? extends Registry<T>> registryKey, String namespace) {
        super(registryKey, namespace);
    }

    public static <T> DeferredRegister<T> create(ResourceKey<? extends Registry<T>> key, String namespace) {
        return new DeferredRegister<>(key, namespace);
    }

    public static <T> DeferredRegister<T> create(Registry<T> registry, String namespace) {
        return new DeferredRegister<>(registry.key(), namespace);
    }
}
