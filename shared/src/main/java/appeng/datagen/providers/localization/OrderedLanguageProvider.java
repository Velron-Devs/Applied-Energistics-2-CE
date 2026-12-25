package appeng.datagen.providers.localization;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

import com.google.common.hash.Hashing;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.Util;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

/**
 * Writes a language file with its entries in the order of a {@link LanguageOrder}, whatever the order they were added
 * in, so that the files of all languages can be compared line by line. NeoForge's LanguageProvider and
 * {@link DataProvider#saveStable} sort the keys alphabetically instead.
 * <p>
 * Leave out what is not translated: the game falls back to English by itself.
 */
public abstract class OrderedLanguageProvider implements DataProvider {
    private static final Logger LOG = LoggerFactory.getLogger(OrderedLanguageProvider.class);
    private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();

    private final PackOutput output;
    private final String modId;
    private final String locale;
    private final LanguageOrder order;
    private final Map<String, String> entries = new HashMap<>();

    protected OrderedLanguageProvider(PackOutput output, String modId, String locale, LanguageOrder order) {
        this.output = output;
        this.modId = modId;
        this.locale = locale;
        this.order = order;
    }

    protected abstract void addTranslations();

    public void add(String key, String text) {
        Objects.requireNonNull(text, key);
        var previous = entries.putIfAbsent(key, text);
        if (previous != null) {
            throw new IllegalStateException(
                    "Localization key " + key + " is already translated to: " + previous + " (" + locale + ")");
        }
    }

    /**
     * Changes an entry that was already added, for the variants of a language that share most of their texts.
     */
    protected final void replace(String key, String text) {
        if (entries.replace(key, text) == null) {
            throw new IllegalStateException("There is no localization key " + key + " to replace (" + locale + ")");
        }
    }

    @Override
    public final CompletableFuture<?> run(CachedOutput cache) {
        addTranslations();

        var path = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK).resolve(modId).resolve("lang")
                .resolve(locale + ".json");
        var json = toJson().getBytes(StandardCharsets.UTF_8);
        return CompletableFuture.runAsync(() -> {
            try {
                cache.writeIfNeeded(path, json, Hashing.sha256().hashBytes(json));
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }, Util.backgroundExecutor());
    }

    private String toJson() {
        var json = new StringBuilder("{");
        for (var section : order.sections()) {
            var commented = false;
            for (var group : section.groups()) {
                var present = group.stream().filter(entries::containsKey).toList();
                if (present.isEmpty()) {
                    continue;
                }
                startGroup(json);
                if (!commented) {
                    append(json, "_comment." + section.id(), section.title());
                    commented = true;
                }
                present.forEach(key -> append(json, key, entries.get(key)));
            }
        }

        // Keys nobody has given a place yet, such as those of a new feature
        List<String> unordered = entries.keySet().stream().filter(key -> !order.contains(key)).sorted().toList();
        if (!unordered.isEmpty()) {
            LOG.warn("{}: these keys have no place in the language order: {}", locale, unordered);
            startGroup(json);
            append(json, "_comment.unordered", "Not in the language order yet");
            unordered.forEach(key -> append(json, key, entries.get(key)));
        }
        return json.append("\n}\n").toString();
    }

    private static void startGroup(StringBuilder json) {
        if (json.length() > 1) {
            json.append(",\n");
        }
    }

    private static void append(StringBuilder json, String key, String text) {
        var last = json.charAt(json.length() - 1);
        json.append(last == '{' || last == '\n' ? "\n" : ",\n");
        json.append("  ").append(GSON.toJson(key)).append(": ").append(GSON.toJson(text));
    }

    @Override
    public String getName() {
        return "Localization (" + modId + " " + locale + ")";
    }
}
