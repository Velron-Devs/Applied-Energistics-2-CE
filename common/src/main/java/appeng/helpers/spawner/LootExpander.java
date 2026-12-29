package appeng.helpers.spawner;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.CompositeEntryBase;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import appeng.api.stacks.AEItemKey;

/**
 * Lists everything a loot table can drop, ignoring conditions, with the highest count of each item.
 */
public final class LootExpander {
    /** Reloading the data packs makes new loot tables, so an entry never gets old. */
    private static final Map<LootTable, Map<AEItemKey, Long>> CACHE = new WeakHashMap<>();

    private final ServerLevel level;
    private final LootContext context;
    private final Set<LootTable> visited = new HashSet<>();
    private final Map<AEItemKey, Long> result = new HashMap<>();

    private LootExpander(ServerLevel level, LootParams params) {
        this.level = level;
        this.context = new LootContext.Builder(params).create(Optional.empty());
    }

    public static Map<AEItemKey, Long> expand(ServerLevel level, LootTable table, LootParams params) {
        var cached = CACHE.get(table);
        if (cached == null) {
            var expander = new LootExpander(level, params);
            expander.expandTable(table);
            cached = expander.result;
            CACHE.put(table, cached);
        }
        return cached;
    }

    private void expandTable(LootTable table) {
        // Tables may contain each other
        if (visited.add(table)) {
            for (var pool : table.pools) {
                for (var entry : pool.entries) {
                    expandEntry(entry);
                }
            }
        }
    }

    private void expandEntry(LootPoolEntryContainer entry) {
        if (entry instanceof LootItem item) {
            add(item, item.item.value());
        } else if (entry instanceof TagEntry tag) {
            for (var holder : BuiltInRegistries.ITEM.getTagOrEmpty(tag.tag)) {
                add(tag, holder.value());
            }
        } else if (entry instanceof NestedLootTable nested) {
            expandTable(nested.contents.map(
                    key -> level.getServer().reloadableRegistries().getLootTable(key),
                    inline -> inline));
        } else if (entry instanceof CompositeEntryBase composite) {
            composite.children.forEach(this::expandEntry);
        } else if (!(entry instanceof EmptyLootItem)) {
            // Entry types of other mods are rolled normally
            entry.expand(context, pooled -> pooled.createItemStack(
                    stack -> add(AEItemKey.of(stack), stack.getCount()), context));
        }
    }

    private void add(LootPoolSingletonContainer entry, Item item) {
        // The functions also give the item its components, such as the effect of a tipped arrow
        var stack = new ItemStack(item);
        long count = 1;
        for (var function : entry.functions) {
            stack = function.apply(stack, context);
            if (function instanceof SetItemCountFunction setCount) {
                count = maxOf(setCount.value);
            }
            // A roll of the count may be 0
            stack.setCount(1);
        }
        add(AEItemKey.of(stack), count);
    }

    private void add(AEItemKey key, long count) {
        if (key != null) {
            result.merge(key, count, Math::max);
        }
    }

    private static long maxOf(NumberProvider provider) {
        if (provider instanceof ConstantValue constant) {
            return Math.max(1, (long) constant.value());
        }
        if (provider instanceof UniformGenerator uniform) {
            return maxOf(uniform.max());
        }
        return 1;
    }
}
