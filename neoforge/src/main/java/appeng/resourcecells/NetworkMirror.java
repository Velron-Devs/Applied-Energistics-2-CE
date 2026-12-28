package appeng.resourcecells;

import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import appeng.api.networking.IGrid;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.me.storage.DelegatingMEInventory;

/**
 * A block entity that shows a resource of its network as if it was inside of it.
 */
public interface NetworkMirror {
    @Nullable
    IGrid getMirroredGrid();

    /**
     * Storage buses remember what they see. In the same network that would count everything twice, so there they see
     * nothing. In another network they work like on an interface.
     */
    static MEStorage hideFromOwnNetwork(MEStorage storage, NetworkMirror mirror,
            Supplier<@Nullable IGrid> busGrid) {
        return new DelegatingMEInventory(storage) {
            @Override
            public void getAvailableStacks(KeyCounter out) {
                var grid = busGrid.get();
                if (grid == null || grid != mirror.getMirroredGrid()) {
                    super.getAvailableStacks(out);
                }
            }

            @Override
            public KeyCounter getAvailableStacks() {
                var result = new KeyCounter();
                getAvailableStacks(result);
                return result;
            }
        };
    }
}
