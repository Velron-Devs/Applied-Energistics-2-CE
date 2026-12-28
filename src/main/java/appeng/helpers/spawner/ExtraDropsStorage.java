package appeng.helpers.spawner;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.LevelResource;

import appeng.api.stacks.AEItemKey;
import appeng.core.AELog;

/**
 * Drops that the probability card learned from normal rolls, saved per mob in
 * {@code <world>/ae2/spawner_extra_drops}.
 */
public final class ExtraDropsStorage {
    private static final Map<ResourceLocation, Map<AEItemKey, Long>> CACHE = new HashMap<>();

    private ExtraDropsStorage() {
    }

    public static void clearCache() {
        CACHE.clear();
    }

    private static Path getFile(ServerLevel level, ResourceLocation entityId) {
        return level.getServer().getWorldPath(LevelResource.ROOT)
                .resolve("ae2")
                .resolve("spawner_extra_drops")
                .resolve(entityId.getNamespace() + "__" + entityId.getPath().replace('/', '_') + ".json");
    }

    public static Map<AEItemKey, Long> load(ServerLevel level, ResourceLocation entityId) {
        return CACHE.computeIfAbsent(entityId, id -> read(getFile(level, id)));
    }

    private static Map<AEItemKey, Long> read(Path file) {
        var result = new HashMap<AEItemKey, Long>();
        if (!Files.exists(file)) {
            return result;
        }
        try {
            var json = JsonParser.parseString(Files.readString(file)).getAsJsonObject();
            for (var entry : json.entrySet()) {
                // Items of removed mods are dropped
                BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse(entry.getKey()))
                        .ifPresent(item -> result.put(AEItemKey.of(item), entry.getValue().getAsLong()));
            }
        } catch (IOException | RuntimeException e) {
            AELog.warn(e, "Failed to read " + file);
        }
        return result;
    }

    public static void save(ServerLevel level, ResourceLocation entityId, Map<AEItemKey, Long> drops) {
        var file = getFile(level, entityId);
        var json = new JsonObject();
        drops.forEach((key, count) -> json.addProperty(key.getId().toString(), count));
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, json.toString());
        } catch (IOException e) {
            AELog.warn(e, "Failed to write " + file);
        }
    }
}
