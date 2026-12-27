package appeng.resourcecells;

import java.util.function.Function;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Direction;
import net.neoforged.neoforge.capabilities.BlockCapability;

import appeng.api.behaviors.StackExportStrategy;
import appeng.api.behaviors.StackTransferContext;
import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.me.storage.ExternalStorageFacade;
import appeng.parts.automation.ForgeExternalStorageStrategy;
import appeng.parts.automation.HandlerStrategy;
import appeng.parts.automation.StackWorldBehaviors;
import appeng.parts.automation.StorageExportStrategy;
import appeng.parts.automation.StorageImportStrategy;
import appeng.resourcecells.compat.ManaSourceBridge;

/**
 * Connects a block capability to the import, export and storage bus for a single resource.
 */
public final class SingleResourceStrategy<C> extends HandlerStrategy<C, Long> {
    private final Function<C, SingleResourceFacade> facadeFactory;

    private SingleResourceStrategy(ResourceType resource, Function<C, SingleResourceFacade> facadeFactory) {
        super(resource.keyType());
        this.facadeFactory = facadeFactory;
    }

    public static <C> void register(ResourceType resource, BlockCapability<C, Direction> capability,
            Function<C, SingleResourceFacade> facadeFactory) {
        var strategy = new SingleResourceStrategy<>(resource, facadeFactory);
        var type = resource.keyType();
        StackWorldBehaviors.registerImportStrategy(type, (level, pos, side) -> {
            var bus = new StorageImportStrategy<>(capability, strategy, level, pos, side);
            return context -> !ManaSourceBridge.isConverted(resource, level, pos) && bus.transfer(context);
        });
        StackWorldBehaviors.registerExportStrategy(type, (level, pos, side) -> {
            var bus = new StorageExportStrategy<>(capability, strategy, level, pos, side);
            return new StackExportStrategy() {
                @Override
                public long transfer(StackTransferContext context, AEKey what, long maxAmount) {
                    return ManaSourceBridge.isConverted(resource, level, pos) ? 0
                            : bus.transfer(context, what, maxAmount);
                }

                @Override
                public long push(AEKey what, long maxAmount, Actionable mode) {
                    return ManaSourceBridge.isConverted(resource, level, pos) ? 0 : bus.push(what, maxAmount, mode);
                }
            };
        });
        StackWorldBehaviors.registerExternalStorageStrategy(type, (level, pos, side) -> {
            var bus = new ForgeExternalStorageStrategy<>(capability, strategy, level, pos, side);
            return (extractableOnly, onChange) -> ManaSourceBridge.isConverted(resource, level, pos) ? null
                    : bus.createWrapper(extractableOnly, onChange);
        });
    }

    @Override
    public ExternalStorageFacade getFacade(C handler) {
        return facadeFactory.apply(handler);
    }

    @Nullable
    @Override
    public Long getStack(AEKey what, long amount) {
        return isSupported(what) ? amount : null;
    }

    @Override
    public long insert(C handler, AEKey what, long amount, Actionable mode) {
        return facadeFactory.apply(handler).insert(what, amount, mode, null);
    }
}
