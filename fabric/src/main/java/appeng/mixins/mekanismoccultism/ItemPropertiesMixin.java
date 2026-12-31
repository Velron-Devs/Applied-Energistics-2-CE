package appeng.mixins.mekanismoccultism;

import java.util.function.Supplier;

import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.Item;

import appeng.integration.modules.mekanism.occultism.AttachedData;

/**
 * See {@link AttachedData}.
 */
@Mixin(value = Item.Properties.class, priority = 500)
public abstract class ItemPropertiesMixin {
    public <T> Item.Properties component(Supplier<? extends DataComponentType<T>> type, T value) {
        return ((Item.Properties) (Object) this).component(type.get(), value);
    }
}
