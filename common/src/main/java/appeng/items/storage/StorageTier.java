package appeng.items.storage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

import appeng.api.ids.AEItemIds;
import appeng.core.AppEng;
import appeng.util.SaturatingMath;

public record StorageTier(int index, String namePrefix, long bytes, double idleDrain,
        Supplier<Item> componentSupplier) {

    public static final StorageTier SIZE_1K = new StorageTier(1, "1k", 1024, 0.5,
            () -> BuiltInRegistries.ITEM.get(AEItemIds.CELL_COMPONENT_1K));
    public static final StorageTier SIZE_4K = new StorageTier(2, "4k", 4096, 1.0,
            () -> BuiltInRegistries.ITEM.get(AEItemIds.CELL_COMPONENT_4K));
    public static final StorageTier SIZE_16K = new StorageTier(3, "16k", 16384, 1.5,
            () -> BuiltInRegistries.ITEM.get(AEItemIds.CELL_COMPONENT_16K));
    public static final StorageTier SIZE_64K = new StorageTier(4, "64k", 65536, 2.0,
            () -> BuiltInRegistries.ITEM.get(AEItemIds.CELL_COMPONENT_64K));
    public static final StorageTier SIZE_256K = new StorageTier(5, "256k", 262144, 2.5,
            () -> BuiltInRegistries.ITEM.get(AEItemIds.CELL_COMPONENT_256K));

    private record Size(String namePrefix, long kilobytes) {
    }

    /**
     * The tiers above 256k: 1M to 256Q, where M = 2^20, B = 2^30, T = 2^40 and Q = 2^60 bytes. The byte count of 16Q
     * and above does not fit into a long and is clamped to {@link Long#MAX_VALUE}.
     */
    public static final List<StorageTier> HIGH_TIERS = createHighTiers();

    private static List<StorageTier> createHighTiers() {
        var sizes = List.of(
                new Size("1M", 1L << 10),
                new Size("4M", 4L << 10),
                new Size("16M", 16L << 10),
                new Size("64M", 64L << 10),
                new Size("256M", 256L << 10),
                new Size("1B", 1L << 20),
                new Size("4B", 4L << 20),
                new Size("16B", 16L << 20),
                new Size("64B", 64L << 20),
                new Size("256B", 256L << 20),
                new Size("1T", 1L << 30),
                new Size("4T", 4L << 30),
                new Size("16T", 16L << 30),
                new Size("64T", 64L << 30),
                new Size("256T", 256L << 30),
                new Size("1Q", 1L << 50),
                new Size("4Q", 4L << 50),
                new Size("16Q", 16L << 50),
                new Size("64Q", 64L << 50),
                new Size("256Q", 256L << 50));
        var tiers = new ArrayList<StorageTier>();
        int index = SIZE_256K.index();
        for (var size : sizes) {
            index++;
            var componentId = AppEng.makeId("cell_component_" + size.namePrefix().toLowerCase(Locale.ROOT));
            tiers.add(new StorageTier(index, size.namePrefix(), SaturatingMath.multiply(size.kilobytes(), 1024),
                    0.5 * index, () -> BuiltInRegistries.ITEM.get(componentId)));
        }
        return List.copyOf(tiers);
    }

    /**
     * @return The part of this tiers name used in registry ids.
     */
    public String idSuffix() {
        return namePrefix.toLowerCase(Locale.ROOT);
    }

    /**
     * @return The letter of this tiers size: k, m, b, t or q.
     */
    public String unit() {
        var suffix = idSuffix();
        return suffix.substring(suffix.length() - 1);
    }

    public long kilobytes() {
        // Rounds up, so that clamped tiers stay clamped when converted back into bytes
        return bytes / 1024 + (bytes % 1024 != 0 ? 1 : 0);
    }
}
