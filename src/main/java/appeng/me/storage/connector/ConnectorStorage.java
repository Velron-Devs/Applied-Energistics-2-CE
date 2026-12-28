package appeng.me.storage.connector;

import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;

import com.google.common.primitives.Ints;

import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.items.IItemHandler;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.me.storage.ItemHandlerSource;

/**
 * The {@link MEStorage} a connector mounts into its grid. Listing items is a copy of the cached totals (O(item types),
 * not O(slots)); only inventories marked dirty are re-read first.
 */
public final class ConnectorStorage implements MEStorage, ItemHandlerSource {
    private final InventorySet inventories;
    private final Supplier<Component> description;
    /** Set while working, so a block that leads back into the network cannot recurse into this storage. */
    private boolean busy;

    public ConnectorStorage(InventorySet inventories, Supplier<Component> description) {
        this.inventories = inventories;
        this.description = description;
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (busy || !(what instanceof AEItemKey itemKey)) {
            return 0;
        }
        busy = true;
        try {
            inventories.flush();
            int want = Ints.saturatedCast(amount);
            boolean simulate = mode == Actionable.SIMULATE;
            long inserted = 0;
            // Top up existing stacks first, then fill empty slots, so items don't get scattered.
            for (var intoEmpty : new boolean[] { false, true }) {
                for (var inv : inventories.list()) {
                    if (inserted >= want) {
                        break;
                    }
                    inserted += inv.insert(itemKey, (int) (want - inserted), simulate, intoEmpty);
                }
            }
            inventories.markContentChecked();
            return inserted;
        } finally {
            busy = false;
        }
    }

    @Override
    public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (busy || !(what instanceof AEItemKey itemKey)) {
            return 0;
        }
        busy = true;
        try {
            inventories.flush();
            if (inventories.totals().get(itemKey) <= 0) {
                return 0;
            }
            int want = Ints.saturatedCast(amount);
            boolean simulate = mode == Actionable.SIMULATE;
            long extracted = 0;
            for (var inv : inventories.list()) {
                if (extracted >= want) {
                    break;
                }
                extracted += inv.extract(itemKey, (int) (want - extracted), simulate);
            }
            inventories.markContentChecked();
            return extracted;
        } finally {
            busy = false;
        }
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        if (busy) {
            return;
        }
        busy = true;
        try {
            inventories.flush();
            out.addAll(inventories.totals());
        } finally {
            busy = false;
        }
    }

    @Override
    public void visitItemHandlers(Consumer<IItemHandler> action, Set<MEStorage> visited) {
        for (var inv : inventories.list()) {
            var handler = inv.handler();
            if (handler != null) {
                action.accept(handler);
            }
        }
    }

    @Override
    public Component getDescription() {
        return description.get();
    }
}
