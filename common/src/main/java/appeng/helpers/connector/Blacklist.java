package appeng.helpers.connector;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import appeng.core.AEConfig;
import appeng.core.AELog;

/**
 * Blocks the server admin excluded in the config ({@code connectorBlacklist}), on top of the
 * {@code ae2:inventory_connector_skip} tag. Entries: {@code minecraft:furnace} (block), {@code #c:barrels} (block tag),
 * {@code @sophisticatedstorage} (every block of a mod).
 */
public final class Blacklist {
    public static final Blacklist EMPTY = new Blacklist(Set.of(), List.of(), Set.of());

    private static List<String> parsedFrom = List.of();
    private static Blacklist current = EMPTY;

    private final Set<ResourceLocation> blocks;
    private final List<TagKey<Block>> tags;
    private final Set<String> mods;
    private final Map<Block, Boolean> cache = new IdentityHashMap<>();

    private Blacklist(Set<ResourceLocation> blocks, List<TagKey<Block>> tags, Set<String> mods) {
        this.blocks = blocks;
        this.tags = tags;
        this.mods = mods;
    }

    public static Blacklist parse(Iterable<? extends String> entries) {
        var blocks = new HashSet<ResourceLocation>();
        var tags = new ArrayList<TagKey<Block>>();
        var mods = new HashSet<String>();
        for (var raw : entries) {
            var entry = raw.trim();
            if (entry.isEmpty()) {
                continue;
            }
            if (entry.startsWith("@")) {
                mods.add(entry.substring(1));
                continue;
            }
            boolean tag = entry.startsWith("#");
            var id = ResourceLocation.tryParse(tag ? entry.substring(1) : entry);
            if (id == null) {
                AELog.warn("Ignoring invalid connectorBlacklist entry '%s'", entry);
            } else if (tag) {
                tags.add(TagKey.create(Registries.BLOCK, id));
            } else {
                blocks.add(id);
            }
        }
        return blocks.isEmpty() && tags.isEmpty() && mods.isEmpty() ? EMPTY : new Blacklist(blocks, tags, mods);
    }

    /** The blacklist in the config. */
    public static Blacklist get() {
        var entries = AEConfig.instance().getConnectorBlacklist();
        if (!entries.equals(parsedFrom)) {
            parsedFrom = entries;
            current = parse(entries);
        }
        return current;
    }

    /** Forgets what was looked up: tags may have changed. */
    public static void reload() {
        parsedFrom = List.of();
        current = EMPTY;
    }

    public boolean isEmpty() {
        return this == EMPTY;
    }

    public boolean contains(BlockState state) {
        if (this == EMPTY) {
            return false;
        }
        var block = state.getBlock();
        var cached = cache.get(block);
        if (cached == null) {
            var id = BuiltInRegistries.BLOCK.getKey(block);
            cached = blocks.contains(id) || mods.contains(id.getNamespace());
            for (int i = 0; !cached && i < tags.size(); i++) {
                cached = state.is(tags.get(i));
            }
            cache.put(block, cached);
        }
        return cached;
    }
}
