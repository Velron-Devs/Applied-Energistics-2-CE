/*
 * Ported from AE2 Auto Pattern Upload (https://github.com/GaLicn/AE2-Auto-Pattern-Upload) by GaLi.
 * Licensed under the GNU Lesser General Public License v3.0 or later, see
 * META-INF/licenses/AE2AutoPatternUpload.txt.
 */

package appeng.client.gui.upload;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.loading.FMLPaths;

import appeng.core.AELog;

/**
 * Pinned providers and the mappings from recipe types to provider search terms, stored on the client.
 */
public final class UploadPreferences {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    private static Data data;

    private static final class Data {
        Set<String> pinned = new TreeSet<>();
        Map<String, String> recipeTypes = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    }

    private UploadPreferences() {
    }

    private static Path path() {
        return FMLPaths.CONFIGDIR.get().resolve("ae2").resolve("pattern_upload.json");
    }

    private static Data data() {
        if (data == null) {
            reload();
        }
        return data;
    }

    public static void reload() {
        var loaded = new Data();
        try {
            if (Files.exists(path())) {
                var file = GSON.fromJson(Files.readString(path()), Data.class);
                if (file != null && file.pinned != null) {
                    loaded.pinned.addAll(file.pinned);
                }
                if (file != null && file.recipeTypes != null) {
                    loaded.recipeTypes.putAll(file.recipeTypes);
                }
            }
        } catch (IOException | RuntimeException e) {
            AELog.warn(e, "Failed to read the pattern upload preferences");
        }
        data = loaded;
    }

    private static boolean save() {
        try {
            Files.createDirectories(path().getParent());
            Files.writeString(path(), GSON.toJson(data()));
            return true;
        } catch (IOException e) {
            AELog.warn(e, "Failed to save the pattern upload preferences");
            return false;
        }
    }

    public static boolean isPinned(String provider) {
        return data().pinned.contains(provider);
    }

    public static void togglePinned(String provider) {
        if (!data().pinned.remove(provider)) {
            data().pinned.add(provider);
        }
        save();
    }

    public static Map<String, String> mappings() {
        return data().recipeTypes;
    }

    public static boolean putMapping(String key, String value) {
        if (key.isBlank() || value.isBlank()) {
            return false;
        }
        data().recipeTypes.put(key.trim(), value.trim());
        return save();
    }

    public static boolean removeMapping(String key) {
        return data().recipeTypes.remove(key) != null && save();
    }

    /**
     * @return The search term mapped to the key, where "smelting" and "minecraft:smelting" are the same key.
     */
    @Nullable
    public static String findMapping(String key) {
        var direct = data().recipeTypes.get(key);
        if (direct != null) {
            return direct;
        }
        var id = ResourceLocation.tryParse(key);
        if (id == null) {
            return null;
        }
        for (var entry : data().recipeTypes.entrySet()) {
            if (Objects.equals(ResourceLocation.tryParse(entry.getKey()), id)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public static String resolveSearchTerm(String term) {
        var trimmed = term.trim();
        var mapped = trimmed.isEmpty() ? null : findMapping(trimmed);
        return mapped != null ? mapped : trimmed;
    }
}
