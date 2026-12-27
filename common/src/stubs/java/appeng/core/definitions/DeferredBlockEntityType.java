package appeng.core.definitions;

import java.util.function.Supplier;

import javax.annotation.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import appeng.platform.registries.DeferredHolder;

public final class DeferredBlockEntityType<T extends BlockEntity> implements Supplier<BlockEntityType<T>> {
    public DeferredBlockEntityType(Class<T> blockEntityClass,
            DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> holder) {
    }

    public Class<T> getBlockEntityClass() {
        throw new AssertionError();
    }

    public BlockEntityType<T> get() {
        throw new AssertionError();
    }

    @Nullable
    public T getBlockEntity(BlockGetter level, BlockPos pos) {
        throw new AssertionError();
    }
}
