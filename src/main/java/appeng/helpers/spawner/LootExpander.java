package appeng.helpers.spawner;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.mojang.datafixers.util.Either;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.CompositeEntryBase;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import appeng.api.stacks.AEItemKey;

/**
 * Lists everything a loot table can drop, ignoring conditions, with the highest count of each item.
 */
public final class LootExpander {
    /** Loot tables only change on reload, which clears this. */
    private static final Map<LootTable, Map<AEItemKey, Long>> CACHE = new HashMap<>();

    private LootExpander() {
    }

    public static void clearCache() {
        CACHE.clear();
    }

    public static Map<AEItemKey, Long> expand(ServerLevel level, LootTable table, LootParams params) {
        var cached = CACHE.get(table);
        if (cached == null) {
            cached = new HashMap<>();
            var context = new LootContext.Builder(params).create(Optional.empty());
            expandTable(level, table, params, context, cached);
            cached.remove(null);
            CACHE.put(table, cached);
        }
        return cached;
    }

    private static void expandTable(ServerLevel level, LootTable table, LootParams params, LootContext context,
            Map<AEItemKey, Long> result) {
        try {
            List<LootPool> pools = read(LootTable.class, "pools", table);
            for (var pool : pools) {
                List<LootPoolEntryContainer> entries = read(LootPool.class, "entries", pool);
                for (var entry : entries) {
                    expandEntry(level, entry, params, context, result);
                }
            }
        } catch (ReflectiveOperationException e) {
            for (var i = 0; i < 100; i++) {
                for (var drop : table.getRandomItems(params)) {
                    result.merge(AEItemKey.of(drop), (long) drop.getCount(), Math::max);
                }
            }
        }
    }

    private static void expandEntry(ServerLevel level, LootPoolEntryContainer entry, LootParams params,
            LootContext context, Map<AEItemKey, Long> result) {
        try {
            if (entry instanceof LootItem item) {
                Holder<Item> holder = read(LootItem.class, "item", item);
                result.merge(AEItemKey.of(holder.value()), maxCount(item), Math::max);
            } else if (entry instanceof TagEntry tagEntry) {
                TagKey<Item> tag = read(TagEntry.class, "tag", tagEntry);
                var count = maxCount(tagEntry);
                for (var holder : BuiltInRegistries.ITEM.getTagOrEmpty(tag)) {
                    result.merge(AEItemKey.of(holder.value()), count, Math::max);
                }
            } else if (entry instanceof NestedLootTable nested) {
                Either<ResourceKey<LootTable>, LootTable> contents = read(NestedLootTable.class, "contents", nested);
                var table = contents.map(
                        key -> level.getServer().reloadableRegistries().getLootTable(key),
                        inline -> inline);
                if (table != LootTable.EMPTY) {
                    expandTable(level, table, params, context, result);
                }
            } else if (entry instanceof CompositeEntryBase composite) {
                List<LootPoolEntryContainer> children = read(CompositeEntryBase.class, "children", composite);
                for (var child : children) {
                    expandEntry(level, child, params, context, result);
                }
            } else if (!(entry instanceof EmptyLootItem)) {
                roll(entry, context, result);
            }
        } catch (ReflectiveOperationException e) {
            roll(entry, context, result);
        }
    }

    /** Entry types of other mods are rolled normally. */
    private static void roll(LootPoolEntryContainer entry, LootContext context, Map<AEItemKey, Long> result) {
        entry.expand(context, poolEntry -> poolEntry.createItemStack(stack -> {
            var key = AEItemKey.of(stack);
            if (key != null) {
                result.merge(key, (long) stack.getCount(), Math::max);
            }
        }, context));
    }

    private static long maxCount(LootPoolSingletonContainer container) throws ReflectiveOperationException {
        List<LootItemFunction> functions = read(LootPoolSingletonContainer.class, "functions", container);
        for (var function : functions) {
            if (function instanceof SetItemCountFunction) {
                return maxOf(read(SetItemCountFunction.class, "value", function));
            }
        }
        return 1;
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

    @SuppressWarnings("unchecked")
    private static <T> T read(Class<?> owner, String name, Object instance) throws ReflectiveOperationException {
        var field = owner.getDeclaredField(name);
        field.setAccessible(true);
        return (T) field.get(instance);
    }
}
