package appeng.resourcecells;

import java.util.function.Function;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Direction;
import net.neoforged.neoforge.capabilities.BlockCapability;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.me.storage.ExternalStorageFacade;
import appeng.parts.automation.ForgeExternalStorageStrategy;
import appeng.parts.automation.HandlerStrategy;
import appeng.parts.automation.StackWorldBehaviors;
import appeng.parts.automation.StorageExportStrategy;
import appeng.parts.automation.StorageImportStrategy;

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
        StackWorldBehaviors.registerImportStrategy(type,
                (level, pos, side) -> new StorageImportStrategy<>(capability, strategy, level, pos, side));
        StackWorldBehaviors.registerExportStrategy(type,
                (level, pos, side) -> new StorageExportStrategy<>(capability, strategy, level, pos, side));
        StackWorldBehaviors.registerExternalStorageStrategy(type,
                (level, pos, side) -> new ForgeExternalStorageStrategy<>(capability, strategy, level, pos, side));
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
