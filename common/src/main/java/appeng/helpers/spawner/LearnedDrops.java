package appeng.helpers.spawner;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.saveddata.SavedData;

import appeng.core.worlddata.AESavedData;

/**
 * Drops that are not in the loot table of their mob (such as those that other mods add), which the probability card
 * learned from normal rolls. Only the item is kept: with its components, every enchanted sword would be a new drop.
 */
public final class LearnedDrops extends AESavedData {
    private static final String ID = "ae2_spawner_drops";

    private final Map<ResourceLocation, Map<Item, Integer>> drops = new HashMap<>();

    public static LearnedDrops get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(
                new SavedData.Factory<>(LearnedDrops::new, LearnedDrops::load, null), ID);
    }

    public Map<Item, Integer> of(ResourceLocation entityType) {
        return drops.getOrDefault(entityType, Map.of());
    }

    public void learn(ResourceLocation entityType, Item item, int count) {
        var known = drops.computeIfAbsent(entityType, id -> new HashMap<>());
        if (known.getOrDefault(item, 0) < count) {
            known.put(item, count);
            setDirty();
        }
    }

    private static LearnedDrops load(CompoundTag tag, HolderLookup.Provider registries) {
        var result = new LearnedDrops();
        for (var entityType : tag.getAllKeys()) {
            var items = tag.getCompound(entityType);
            var known = new HashMap<Item, Integer>();
            for (var id : items.getAllKeys()) {
                // Items of removed mods are dropped
                BuiltInRegistries.ITEM.getOptional(ResourceLocation.tryParse(id))
                        .ifPresent(item -> known.put(item, items.getInt(id)));
            }
            result.drops.put(ResourceLocation.parse(entityType), known);
        }
        return result;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        drops.forEach((entityType, known) -> {
            var items = new CompoundTag();
            known.forEach((item, count) -> items.putInt(BuiltInRegistries.ITEM.getKey(item).toString(), count));
            tag.put(entityType.toString(), items);
        });
        return tag;
    }
}
