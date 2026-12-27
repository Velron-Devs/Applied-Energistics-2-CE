package appeng.resourcecells;

import java.util.function.Function;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.lookup.v1.block.BlockApiCache;
import net.fabricmc.fabric.api.lookup.v1.block.BlockApiLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;

import appeng.api.behaviors.ExternalStorageStrategy;
import appeng.api.behaviors.StackExportStrategy;
import appeng.api.behaviors.StackImportStrategy;
import appeng.api.behaviors.StackTransferContext;
import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageHelper;
import appeng.core.AELog;
import appeng.core.localization.GuiText;
import appeng.parts.automation.StackWorldBehaviors;
import appeng.util.Platform;

/**
 * FABRIC: Connects blocks that hold a single resource to the import, export and storage bus.
 */
final class ResourcePortStrategy<A> implements StackImportStrategy, StackExportStrategy, ExternalStorageStrategy {
    private final SimpleKey key;
    private final BlockApiCache<A, Direction> apiCache;
    private final Function<A, ResourcePort> portFactory;
    private final Direction fromSide;

    private ResourcePortStrategy(ResourceType resource, BlockApiLookup<A, Direction> lookup,
            Function<A, ResourcePort> portFactory, ServerLevel level, BlockPos fromPos, Direction fromSide) {
        this.key = resource.key();
        this.apiCache = BlockApiCache.create(lookup, level, fromPos);
        this.portFactory = portFactory;
        this.fromSide = fromSide;
    }

    static <A> void register(ResourceType resource, BlockApiLookup<A, Direction> lookup,
            Function<A, ResourcePort> portFactory, boolean externalStorage) {
        var type = resource.keyType();
        StackWorldBehaviors.registerImportStrategy(type,
                (level, pos, side) -> new ResourcePortStrategy<>(resource, lookup, portFactory, level, pos, side));
        StackWorldBehaviors.registerExportStrategy(type,
                (level, pos, side) -> new ResourcePortStrategy<>(resource, lookup, portFactory, level, pos, side));
        if (externalStorage) {
            StackWorldBehaviors.registerExternalStorageStrategy(type,
                    (level, pos, side) -> new ResourcePortStrategy<>(resource, lookup, portFactory, level, pos, side));
        }
    }

    @Nullable
    private ResourcePort findPort() {
        var api = apiCache.find(fromSide);
        return api == null ? null : portFactory.apply(api);
    }

    private static long insert(ResourcePort port, long amount, Actionable mode) {
        try (var tx = Platform.openOrJoinTx()) {
            var inserted = port.insert(amount, tx);
            if (inserted > 0 && mode == Actionable.MODULATE) {
                tx.commit();
            }
            return inserted;
        }
    }

    private static long extract(ResourcePort port, long amount, Actionable mode) {
        try (var tx = Platform.openOrJoinTx()) {
            var extracted = port.extract(amount, tx);
            if (extracted > 0 && mode == Actionable.MODULATE) {
                tx.commit();
            }
            return extracted;
        }
    }

    /**
     * Import bus.
     */
    @Override
    public boolean transfer(StackTransferContext context) {
        if (!context.isKeyTypeEnabled(key.getType()) || context.isInFilter(key) == context.isInverted()) {
            return false;
        }
        var port = findPort();
        if (port == null) {
            return false;
        }

        var network = context.getInternalStorage().getInventory();
        long amount = context.getOperationsRemaining() * (long) key.getType().getAmountPerOperation();
        amount = network.insert(key, amount, Actionable.SIMULATE, context.getActionSource());
        if (amount <= 0) {
            return false;
        }
        var extracted = extract(port, amount, Actionable.MODULATE);
        if (extracted <= 0) {
            return false;
        }

        var inserted = network.insert(key, extracted, Actionable.MODULATE, context.getActionSource());
        if (inserted < extracted) {
            // Be nice and try to give the overflow back
            var leftover = extracted - inserted - insert(port, extracted - inserted, Actionable.MODULATE);
            if (leftover > 0) {
                AELog.warn("Extracted %dx%s from adjacent storage and voided it because network refused insert",
                        leftover, key);
            }
        }
        context.reduceOperationsRemaining(Math.max(1, inserted / key.getType().getAmountPerOperation()));
        // Whatever is left of the operations can be used for the other types of resources
        return false;
    }

    /**
     * Export bus.
     */
    @Override
    public long transfer(StackTransferContext context, AEKey what, long amount) {
        var port = what == key ? findPort() : null;
        if (port == null) {
            return 0;
        }

        var network = context.getInternalStorage().getInventory();
        var available = StorageHelper.poweredExtraction(context.getEnergySource(), network, what, amount,
                context.getActionSource(), Actionable.SIMULATE);
        var accepted = available <= 0 ? 0 : insert(port, available, Actionable.SIMULATE);
        if (accepted <= 0) {
            return 0;
        }

        var extracted = StorageHelper.poweredExtraction(context.getEnergySource(), network, what, accepted,
                context.getActionSource(), Actionable.MODULATE);
        var inserted = extracted <= 0 ? 0 : insert(port, extracted, Actionable.MODULATE);
        if (inserted < extracted) {
            // Be nice and try to give the overflow back
            var leftover = extracted - inserted;
            leftover -= network.insert(what, leftover, Actionable.MODULATE, context.getActionSource());
            if (leftover > 0) {
                AELog.warn("Storage export: adjacent block unexpectedly refused insert, voided %dx%s", leftover, what);
            }
        }
        return inserted;
    }

    @Override
    public long push(AEKey what, long amount, Actionable mode) {
        var port = what == key ? findPort() : null;
        return port == null ? 0 : insert(port, amount, mode);
    }

    /**
     * Storage bus.
     */
    @Nullable
    @Override
    public MEStorage createWrapper(boolean extractableOnly, Runnable injectOrExtractCallback) {
        return findPort() == null ? null : new Wrapper(extractableOnly, injectOrExtractCallback);
    }

    private class Wrapper implements MEStorage {
        private final boolean extractableOnly;
        private final Runnable changed;

        Wrapper(boolean extractableOnly, Runnable changed) {
            this.extractableOnly = extractableOnly;
            this.changed = changed;
        }

        @Override
        public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
            var inserted = push(what, amount, mode);
            if (inserted > 0 && mode == Actionable.MODULATE) {
                changed.run();
            }
            return inserted;
        }

        @Override
        public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
            var port = what == key ? findPort() : null;
            var extracted = port == null ? 0 : ResourcePortStrategy.extract(port, amount, mode);
            if (extracted > 0 && mode == Actionable.MODULATE) {
                changed.run();
            }
            return extracted;
        }

        @Override
        public void getAvailableStacks(KeyCounter out) {
            var port = findPort();
            if (port != null && port.getAmount() > 0 && (!extractableOnly || port.supportsExtraction())) {
                out.add(key, port.getAmount());
            }
        }

        @Override
        public Component getDescription() {
            return GuiText.ExternalStorage.text(key.getType().getDescription());
        }
    }
}
