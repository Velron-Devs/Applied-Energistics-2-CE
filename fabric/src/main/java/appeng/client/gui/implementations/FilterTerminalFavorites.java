package appeng.client.gui.implementations;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;

/**
 * Client-side persistence of the devices marked as favorite in the filter terminal, per world or server.
 */
final class FilterTerminalFavorites {

    private static final Logger LOG = LoggerFactory.getLogger(FilterTerminalFavorites.class);

    @Nullable
    private static Set<String> favorites;

    private FilterTerminalFavorites() {
    }

    static boolean isFavorite(String location) {
        return load().contains(key(location));
    }

    static void toggle(String location) {
        var entries = load();
        var key = key(location);
        if (!entries.remove(key)) {
            entries.add(key);
        }

        try {
            Files.write(file(), entries, StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOG.error("Failed to save filter terminal favorites", e);
        }
    }

    private static String key(String location) {
        var minecraft = Minecraft.getInstance();
        var world = "";
        if (minecraft.getSingleplayerServer() != null) {
            world = minecraft.getSingleplayerServer().getWorldData().getLevelName();
        } else if (minecraft.getCurrentServer() != null) {
            world = minecraft.getCurrentServer().ip;
        }
        return world + "|" + location;
    }

    private static Set<String> load() {
        if (favorites == null) {
            favorites = new HashSet<>();
            try {
                if (Files.exists(file())) {
                    favorites.addAll(Files.readAllLines(file(), StandardCharsets.UTF_8));
                }
            } catch (IOException e) {
                LOG.error("Failed to load filter terminal favorites", e);
            }
        }
        return favorites;
    }

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("ae2-filter-terminal-favorites.txt");
    }
}
