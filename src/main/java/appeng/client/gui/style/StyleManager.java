/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.client.gui.style;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;

import appeng.core.AppEng;

/**
 * Manages AE2 GUI styles found in resource packs.
 * <p>
 * <b>Layering:</b> If several resource packs provide the same style document, the one with the highest priority wins,
 * but widgets, images, slots, tooltips and palette colors it does not define are taken from the documents below it (and
 * ultimately from AE2's own document).
 * <p>
 * <b>Additions:</b> Any resource pack or mod may add elements to an existing document without replacing it by providing
 * <code>assets/&lt;namespace&gt;/screens/additions/&lt;path&gt;.json</code>, where <code>&lt;path&gt;</code> is the path
 * of the AE2 document below <code>screens/</code>. Only the object-valued properties listed in
 * {@link #MERGED_PROPERTIES} are read from addition files.
 */
public final class StyleManager {

    private static final Logger LOG = LoggerFactory.getLogger(StyleManager.class);

    private static final String SCREENS_PREFIX = "screens/";
    private static final String ADDITIONS_PREFIX = "screens/additions/";

    private static final String[] MERGED_PROPERTIES = { "slots", "text", "palette", "darkPalette", "images",
            "terminalStyle", "widgets", "tooltips" };

    /**
     * Properties which fall back to lower resource packs on a per-key basis. Text is deliberately not included, since a
     * resource pack might want to remove labels.
     */
    private static final String[] FALLBACK_PROPERTIES = { "slots", "palette", "darkPalette", "images", "widgets",
            "tooltips" };

    private static final Map<String, ScreenStyle> styleCache = new HashMap<>();
    public static final String PROP_INCLUDES = "includes";

    private static ResourceManager resourceManager;

    private static String getBasePath(String path) {
        int lastSep = path.lastIndexOf('/');
        if (lastSep == -1) {
            return "";
        } else {
            return path.substring(0, lastSep + 1);
        }
    }

    public static ScreenStyle loadStyleDoc(String path) {
        ScreenStyle style;

        try {
            style = loadStyleDocInternal(path);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Failed to find Screen JSON file: " + path + ": " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Failed to read Screen JSON file: " + path, e);
        }

        // We only require the final style-document to be fully valid,
        // includes are allowed to be partially valid.
        style.validate();
        return style;
    }

    private static JsonObject loadMergedJsonTree(String path, Set<String> loadedFiles, Set<String> resourcePacks)
            throws IOException {
        Preconditions.checkArgument(path.startsWith("/"), "Path needs to start with slash");

        // The resource manager doesn't like relative paths like that, so we resolve them here
        if (path.contains("..")) {
            path = URI.create(path).normalize().toString();
        }

        if (!loadedFiles.add(path)) {
            throw new IllegalStateException("Recursive style includes: " + loadedFiles);
        }

        if (resourceManager == null) {
            throw new IllegalStateException("ResourceManager was not set. Was initialize called?");
        }

        String basePath = getBasePath(path);

        var resourceId = AppEng.makeId(path.substring(1));
        // Ordered from lowest to highest priority
        var stack = resourceManager.getResourceStack(resourceId);
        if (stack.isEmpty()) {
            throw new FileNotFoundException(resourceId.toString());
        }

        List<JsonObject> packLayers = new ArrayList<>(stack.size());
        for (var resource : stack) {
            resourcePacks.add(resource.sourcePackId());
            JsonObject packDocument;
            try (var reader = resource.openAsReader()) {
                packDocument = ScreenStyle.GSON.fromJson(reader, JsonObject.class);
            }
            packLayers.add(resolveIncludes(packDocument, basePath, loadedFiles, resourcePacks));
        }

        var document = applyFallbacks(packLayers);
        document = applyAdditions(resourceId.getPath(), document, resourcePacks);

        // Only guard against recursion, the same file may be included from several places
        loadedFiles.remove(path);

        return document;
    }

    private static JsonObject resolveIncludes(JsonObject document, String basePath, Set<String> loadedFiles,
            Set<String> resourcePacks) throws IOException {
        // Resolve the includes present in the document
        if (document.has(PROP_INCLUDES)) {
            String[] includes = ScreenStyle.GSON.fromJson(document.get(PROP_INCLUDES), String[].class);

            List<JsonObject> layers = new ArrayList<>();
            for (String include : includes) {
                layers.add(loadMergedJsonTree(basePath + include, loadedFiles, resourcePacks));
            }
            layers.add(document);
            document = combineLayers(layers);
        }

        return document;

    }

    /**
     * Takes the highest priority document and fills in anything it is missing from the lower priority documents.
     */
    private static JsonObject applyFallbacks(List<JsonObject> layers) {
        var top = layers.get(layers.size() - 1);
        if (layers.size() == 1) {
            return top;
        }

        var result = new JsonObject();
        for (var entry : top.entrySet()) {
            result.add(entry.getKey(), entry.getValue());
        }

        for (var property : FALLBACK_PROPERTIES) {
            mergeObjectKeys(property, layers, result);
        }

        boolean hasBackground = top.has("background") || top.has("generatedBackground");
        for (int i = layers.size() - 2; i >= 0; i--) {
            var layer = layers.get(i);
            if (!result.has("terminalStyle") && layer.has("terminalStyle")) {
                result.add("terminalStyle", layer.get("terminalStyle"));
            }
            if (!result.has("helpTopic") && layer.has("helpTopic")) {
                result.add("helpTopic", layer.get("helpTopic"));
            }
            if (!hasBackground && (layer.has("background") || layer.has("generatedBackground"))) {
                hasBackground = true;
                if (layer.has("background")) {
                    result.add("background", layer.get("background"));
                }
                if (layer.has("generatedBackground")) {
                    result.add("generatedBackground", layer.get("generatedBackground"));
                }
            }
        }

        return result;
    }

    /**
     * Merges the addition files of all namespaces and resource packs for the given style document into it. Broken
     * additions are logged and skipped.
     */
    private static JsonObject applyAdditions(String path, JsonObject document, Set<String> resourcePacks) {
        if (!path.startsWith(SCREENS_PREFIX)) {
            return document;
        }
        var additionPath = ADDITIONS_PREFIX + path.substring(SCREENS_PREFIX.length());

        List<JsonObject> layers = new ArrayList<>();
        layers.add(document);

        for (var namespace : new TreeSet<>(resourceManager.getNamespaces())) {
            var additionId = ResourceLocation.fromNamespaceAndPath(namespace, additionPath);
            for (var resource : resourceManager.getResourceStack(additionId)) {
                try (var reader = resource.openAsReader()) {
                    var addition = ScreenStyle.GSON.fromJson(reader, JsonObject.class);
                    var filtered = new JsonObject();
                    for (var property : MERGED_PROPERTIES) {
                        var value = addition.get(property);
                        if (value != null) {
                            if (!value.isJsonObject()) {
                                throw new JsonParseException("Expected " + property + " to be an object");
                            }
                            filtered.add(property, value);
                        }
                    }
                    // Make sure the addition can be deserialized on its own, to not break the entire screen
                    ScreenStyle.GSON.fromJson(filtered, ScreenStyle.class);
                    layers.add(filtered);
                    resourcePacks.add(resource.sourcePackId());
                } catch (Exception e) {
                    LOG.error("Failed to load screen addition {} from pack {}", additionId, resource.sourcePackId(),
                            e);
                }
            }
        }

        if (layers.size() == 1) {
            return document;
        }

        var result = new JsonObject();
        for (var entry : document.entrySet()) {
            result.add(entry.getKey(), entry.getValue());
        }
        for (var property : MERGED_PROPERTIES) {
            mergeObjectKeys(property, layers, result);
        }
        return result;
    }

    // Builds a new JSON document from layered documents
    private static JsonObject combineLayers(List<JsonObject> layers) {
        JsonObject result = new JsonObject();

        // Start by copying over all properties layer-by-layer while overwriting properties set by
        // previous layers.
        for (JsonObject layer : layers) {
            for (Map.Entry<String, JsonElement> entry : layer.entrySet()) {
                result.add(entry.getKey(), entry.getValue());
            }
        }

        // Merge the following keys by merging their properties
        for (var property : MERGED_PROPERTIES) {
            mergeObjectKeys(property, layers, result);
        }

        return result;
    }

    /**
     * Merges a single object property across multiple layers by merging the object keys. Higher layers win when there
     * is a conflict.
     */
    private static void mergeObjectKeys(String propertyName, List<JsonObject> layers, JsonObject target)
            throws JsonParseException {
        JsonObject mergedObject = null;
        for (JsonObject layer : layers) {
            JsonElement layerEl = layer.get(propertyName);
            if (layerEl != null) {
                if (!layerEl.isJsonObject()) {
                    throw new JsonParseException("Expected " + propertyName + " to be an object, but was: " + layerEl);
                }
                JsonObject layerObj = layerEl.getAsJsonObject();

                if (mergedObject == null) {
                    mergedObject = new JsonObject();
                }
                for (Map.Entry<String, JsonElement> entry : layerObj.entrySet()) {
                    mergedObject.add(entry.getKey(), entry.getValue());
                }
            }
        }

        if (mergedObject != null) {
            target.add(propertyName, mergedObject);
        }
    }

    private static ScreenStyle loadStyleDocInternal(String path) throws IOException {

        ScreenStyle style = styleCache.get(path);
        if (style != null) {
            return style;
        }

        Set<String> resourcePacks = new HashSet<>();
        try {
            JsonObject document = loadMergedJsonTree(path, new HashSet<>(), resourcePacks);

            style = ScreenStyle.GSON.fromJson(document, ScreenStyle.class);

            style.validate();
        } catch (IOException e) {
            throw e;
        } catch (Exception e) {
            throw new JsonParseException("Failed to load style from " + path + " (packs: " + resourcePacks + ")", e);
        }

        styleCache.put(path, style);
        return style;
    }

    public static void initialize(ResourceManager resourceManager) {
        if (resourceManager instanceof ReloadableResourceManager) {
            ((ReloadableResourceManager) resourceManager).registerReloadListener(new ReloadListener());
        }
        setResourceManager(resourceManager);
    }

    private static void setResourceManager(ResourceManager resourceManager) {
        StyleManager.resourceManager = resourceManager;
        StyleManager.styleCache.clear();
        Theme.clearCaches();
    }

    private static class ReloadListener implements ResourceManagerReloadListener {
        @Override
        public void onResourceManagerReload(ResourceManager p_10758_) {
            setResourceManager(resourceManager);
        }
    }

}
