package appeng.mixins.mekanismoccultism;

import java.util.function.Supplier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import net.minecraft.core.component.DataComponentType;

import appeng.integration.modules.mekanism.occultism.AttachedData;

/**
 * See {@link AttachedData}.
 */
@Mixin(targets = "net.minecraft.world.level.block.entity.BlockEntity$DataComponentInput", priority = 500)
public interface ComponentInputMixin {
    @Shadow
    <T> T get(DataComponentType<T> type);

    @Shadow
    <T> T getOrDefault(DataComponentType<? extends T> type, T defaultValue);

    default <T> T get(Supplier<? extends DataComponentType<T>> type) {
        return get(type.get());
    }

    default <T> T getOrDefault(Supplier<? extends DataComponentType<T>> type, T defaultValue) {
        return getOrDefault(type.get(), defaultValue);
    }
}
