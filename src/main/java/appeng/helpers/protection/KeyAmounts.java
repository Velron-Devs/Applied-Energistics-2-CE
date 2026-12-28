package appeng.helpers.protection;

import java.util.LinkedHashMap;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.core.definitions.AEItems;

/** Saves amounts beyond the limits of an item stack. */
public final class KeyAmounts {
    private KeyAmounts() {
    }

    public static ListTag save(Map<? extends AEKey, Long> amounts, HolderLookup.Provider registries) {
        var result = new ListTag();
        amounts.forEach((key, amount) -> {
            if (amount > 0) {
                var entry = new CompoundTag();
                entry.put("Key", key.toTagGeneric(registries));
                entry.putLong("Amount", amount);
                result.add(entry);
            }
        });
        return result;
    }

    /** Null means a key's owning mod is unavailable: the saved list must then be kept as it is. */
    @Nullable
    public static Map<AEKey, Long> load(ListTag list, HolderLookup.Provider registries) {
        var result = new LinkedHashMap<AEKey, Long>();
        for (Tag value : list) {
            var entry = (CompoundTag) value;
            var key = AEKey.fromTagGeneric(registries, entry.getCompound("Key"));
            long amount = entry.getLong("Amount");
            if (key == null || amount <= 0 || key instanceof AEItemKey item && item.is(AEItems.MISSING_CONTENT)) {
                return null;
            }
            result.merge(key, amount, Math::addExact);
        }
        return result;
    }
}
