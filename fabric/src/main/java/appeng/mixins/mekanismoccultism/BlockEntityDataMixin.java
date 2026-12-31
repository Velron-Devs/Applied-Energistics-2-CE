package appeng.mixins.mekanismoccultism;

import java.util.function.Supplier;

import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.integration.modules.mekanism.occultism.AttachedData;

/**
 * See {@link AttachedData}.
 */
@Mixin(value = BlockEntity.class, priority = 500)
public abstract class BlockEntityDataMixin {
    public Object getData(Supplier<?> type) {
        return AttachedData.get(this, type.get());
    }

    public boolean hasData(Supplier<?> type) {
        return AttachedData.has(this, type.get());
    }

    public Object setData(Supplier<?> type, Object value) {
        return AttachedData.set(this, type.get(), value);
    }
}
