package appeng.playtest;

import com.klikli_dev.modonomicon.bookstate.BookUnlockStateManager;
import com.klikli_dev.modonomicon.client.gui.BookGuiManager;
import com.klikli_dev.modonomicon.client.gui.book.BookAddress;
import com.klikli_dev.modonomicon.data.BookDataManager;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

/**
 * Our category of Occultism's Dictionary of Spirits.
 */
final class BookPlaytest {
    private static final ResourceLocation BOOK = id("dictionary_of_spirits");

    private BookPlaytest() {
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath("occultism", path);
    }

    static void unlockAll(ServerPlayer player) {
        var states = BookUnlockStateManager.get();
        // Each pass unlocks what comes after the entries of the last one
        for (var pass = 0; pass < 20; pass++) {
            for (var entry : BookDataManager.get().getBook(BOOK).getEntries().values()) {
                states.readFor(player, entry);
            }
            states.updateAndSyncFor(player);
        }
    }

    static void openCategory() {
        BookGuiManager.get().openBook(BookAddress.ignoreSaved(BOOK, id("ae2"), null, 0));
    }

    static void openEntry(String entry, int page) {
        BookGuiManager.get().openBook(BookAddress.ignoreSaved(BOOK, id("ae2"), id("ae2/" + entry), page));
    }
}
