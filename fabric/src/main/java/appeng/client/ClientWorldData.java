package appeng.client;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.storage.LevelResource;

import appeng.api.stacks.AEKey;
import appeng.client.gui.me.common.RecentKeys;

/**
 * Terminal preferences that are stored by the client separately for every world or server: manually pinned entries,
 * favorite machines and favorite entries.
 */
public final class ClientWorldData {
    private static final Logger LOG = LoggerFactory.getLogger(ClientWorldData.class);

    private static final int MAX_SEARCH_HISTORY = 20;

    private static final Set<AEKey> pins = new LinkedHashSet<>();
    private static final Set<String> favoriteMachines = new LinkedHashSet<>();
    private static final Set<AEKey> favorites = new LinkedHashSet<>();
    private static int favoritesRevision;
    // Most recent search first
    private static final List<String> searchHistory = new ArrayList<>();
    // Entries we failed to read (i.e. removed mods), which we keep so they're not lost
    private static final List<CompoundTag> unknownPins = new ArrayList<>();
    private static final List<CompoundTag> unknownFavorites = new ArrayList<>();

    @Nullable
    private static Path file;
    @Nullable
    private static HolderLookup.Provider registries;

    private ClientWorldData() {
    }

    public static void load(HolderLookup.Provider provider) {
        pins.clear();
        favoriteMachines.clear();
        favorites.clear();
        searchHistory.clear();
        RecentKeys.clear();
        unknownPins.clear();
        unknownFavorites.clear();

        registries = provider;
        file = FabricLoader.getInstance().getGameDir().resolve("ae2").resolve("client_data")
                .resolve(getWorldId() + ".nbt");
        if (!Files.exists(file)) {
            return;
        }

        CompoundTag root;
        try {
            root = NbtIo.read(file);
        } catch (IOException e) {
            LOG.error("Failed to read {}", file, e);
            file = null; // Do not overwrite a file we cannot read
            return;
        }
        if (root == null) {
            return;
        }

        for (var tag : root.getList("pins", Tag.TAG_COMPOUND)) {
            var key = AEKey.fromTagGeneric(provider, (CompoundTag) tag);
            if (key != null) {
                pins.add(key);
            } else {
                unknownPins.add((CompoundTag) tag);
            }
        }
        for (var tag : root.getList("searchHistory", Tag.TAG_STRING)) {
            searchHistory.add(tag.getAsString());
        }
        for (var tag : root.getList("favoriteMachines", Tag.TAG_STRING)) {
            favoriteMachines.add(tag.getAsString());
        }
        for (var tag : root.getList("favorites", Tag.TAG_COMPOUND)) {
            var key = AEKey.fromTagGeneric(provider, (CompoundTag) tag);
            if (key != null) {
                favorites.add(key);
            } else {
                unknownFavorites.add((CompoundTag) tag);
            }
        }
    }

    private static void save() {
        if (file == null || registries == null) {
            return;
        }

        var root = new CompoundTag();

        var pinList = new ListTag();
        for (var key : pins) {
            pinList.add(key.toTagGeneric(registries));
        }
        pinList.addAll(unknownPins);
        root.put("pins", pinList);

        var historyList = new ListTag();
        for (var search : searchHistory) {
            historyList.add(StringTag.valueOf(search));
        }
        root.put("searchHistory", historyList);

        var machineList = new ListTag();
        for (var machine : favoriteMachines) {
            machineList.add(StringTag.valueOf(machine));
        }
        root.put("favoriteMachines", machineList);

        var favoriteList = new ListTag();
        for (var key : favorites) {
            favoriteList.add(key.toTagGeneric(registries));
        }
        favoriteList.addAll(unknownFavorites);
        root.put("favorites", favoriteList);

        try {
            Files.createDirectories(file.getParent());
            NbtIo.write(root, file);
        } catch (IOException e) {
            LOG.error("Failed to write {}", file, e);
        }
    }

    private static String getWorldId() {
        var minecraft = Minecraft.getInstance();
        var server = minecraft.getSingleplayerServer();
        String id = "unknown";
        if (server != null) {
            var root = server.getWorldPath(LevelResource.ROOT).toAbsolutePath().normalize();
            id = "world_" + root.getFileName();
        } else if (minecraft.getCurrentServer() != null) {
            var data = minecraft.getCurrentServer();
            id = "server_" + (data.isRealm() ? data.name : data.ip);
        }
        return id.replaceAll("[^\\p{L}\\p{N}._ -]", "_");
    }

    public static Set<AEKey> getPins() {
        return Collections.unmodifiableSet(pins);
    }

    public static boolean isPinned(AEKey key) {
        return pins.contains(key);
    }

    public static void removePin(AEKey key) {
        if (pins.remove(key)) {
            save();
        }
    }

    public static void addPin(AEKey key) {
        if (pins.add(key)) {
            save();
        }
    }

    public static List<String> getSearchHistory() {
        return Collections.unmodifiableList(searchHistory);
    }

    public static void addSearch(String search) {
        search = search.trim();
        if (search.isEmpty() || !searchHistory.isEmpty() && searchHistory.get(0).equals(search)) {
            return;
        }
        searchHistory.remove(search);
        searchHistory.add(0, search);
        while (searchHistory.size() > MAX_SEARCH_HISTORY) {
            searchHistory.remove(searchHistory.size() - 1);
        }
        save();
    }

    public static void removeSearch(String search) {
        if (searchHistory.remove(search)) {
            save();
        }
    }

    public static boolean isFavoriteMachine(String machine) {
        return favoriteMachines.contains(machine);
    }

    public static void toggleFavoriteMachine(String machine) {
        if (!favoriteMachines.remove(machine)) {
            favoriteMachines.add(machine);
        }
        save();
    }

    /**
     * Changes whenever the list of favorite entries changes.
     */
    public static int getFavoritesRevision() {
        return favoritesRevision;
    }

    public static Set<AEKey> getFavorites() {
        return Collections.unmodifiableSet(favorites);
    }

    public static boolean isFavorite(AEKey key) {
        return favorites.contains(key);
    }

    public static void addFavorite(AEKey key) {
        if (favorites.add(key)) {
            favoritesRevision++;
            save();
        }
    }

    public static void removeFavorite(AEKey key) {
        if (favorites.remove(key)) {
            favoritesRevision++;
            save();
        }
    }
}
