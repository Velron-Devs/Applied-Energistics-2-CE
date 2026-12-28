package appeng.me.storage;

import java.util.Set;
import java.util.function.Consumer;

import net.neoforged.neoforge.items.IItemHandler;

import appeng.api.storage.MEStorage;

/**
 * A storage that can tell which external item handlers it reads from. Reading the storage contents is not enough for
 * that: a storage bus answers from a cache, without touching the block it faces.
 */
public interface ItemHandlerSource {
    /** Passes the item handlers behind this storage to {@code action}. Must run on the server thread. */
    void visitItemHandlers(Consumer<IItemHandler> action, Set<MEStorage> visited);

    /** Visits {@code storage} if it can reach item handlers and was not visited before. */
    static void visit(MEStorage storage, Consumer<IItemHandler> action, Set<MEStorage> visited) {
        if (storage instanceof ItemHandlerSource source && visited.add(storage)) {
            source.visitItemHandlers(action, visited);
        }
    }
}
