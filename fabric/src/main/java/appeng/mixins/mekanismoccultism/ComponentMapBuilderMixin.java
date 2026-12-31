package appeng.mixins.mekanismoccultism;

import java.util.function.Supplier;

import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;

import appeng.integration.modules.mekanism.occultism.AttachedData;

/**
 * See {@link AttachedData}.
 */
@Mixin(value = DataComponentMap.Builder.class, priority = 500)
public abstract class ComponentMapBuilderMixin {
    public <T> DataComponentMap.Builder set(Supplier<? extends DataComponentType<T>> type, T value) {
        return ((DataComponentMap.Builder) (Object) this).set(type.get(), value);
    }
}
