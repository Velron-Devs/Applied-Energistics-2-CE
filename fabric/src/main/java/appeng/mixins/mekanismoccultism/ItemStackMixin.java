package appeng.mixins.mekanismoccultism;

import java.util.function.BiFunction;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import com.klikli_dev.occultism.fabric.common.UnrepairableItem;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

import mekanism.neoshim.neoforge.common.extensions.IItemExtension;

import appeng.integration.modules.mekanism.occultism.AttachedData;

/**
 * See {@link AttachedData}. Mekanism asks the item, as NeoForge does. Occultism only has its own exception.
 */
@Mixin(value = ItemStack.class, priority = 500)
public abstract class ItemStackMixin {
    @Unique
    private ItemStack ae2$self() {
        return (ItemStack) (Object) this;
    }

    @Unique
    private IItemExtension ae2$item() {
        return (IItemExtension) ae2$self().getItem();
    }

    public <T> T get(Supplier<? extends DataComponentType<? extends T>> type) {
        return ae2$self().get(type.get());
    }

    public <T> T getOrDefault(Supplier<? extends DataComponentType<? extends T>> type, T defaultValue) {
        return ae2$self().getOrDefault(type.get(), defaultValue);
    }

    public boolean has(Supplier<? extends DataComponentType<?>> type) {
        return ae2$self().has(type.get());
    }

    public <T> T set(Supplier<? extends DataComponentType<? super T>> type, T value) {
        return ae2$self().set(type.get(), value);
    }

    public <T> T remove(Supplier<? extends DataComponentType<? extends T>> type) {
        return ae2$self().remove(type.get());
    }

    public <T> T update(Supplier<? extends DataComponentType<T>> type, T value, UnaryOperator<T> updater) {
        return ae2$self().update(type.get(), value, updater);
    }

    public <T, U> T update(Supplier<? extends DataComponentType<T>> type, T value, U context,
            BiFunction<T, U, T> updater) {
        return ae2$self().update(type.get(), value, context, updater);
    }

    public boolean isComponentsPatchEmpty() {
        return ae2$self().getComponentsPatch().isEmpty();
    }

    public boolean isRepairable() {
        return ae2$self().isDamageableItem() && !(ae2$self().getItem() instanceof UnrepairableItem)
                && ae2$item().isRepairable(ae2$self());
    }

    public boolean isBookEnchantable(ItemStack book) {
        return ae2$item().isBookEnchantable(ae2$self(), book);
    }

    public boolean supportsEnchantment(Holder<Enchantment> enchantment) {
        return ae2$item().supportsEnchantment(ae2$self(), enchantment);
    }
}
