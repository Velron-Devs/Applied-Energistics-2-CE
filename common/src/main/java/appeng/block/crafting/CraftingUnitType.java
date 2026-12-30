package appeng.block.crafting;

import net.minecraft.world.item.Item;

import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.util.SaturatingMath;

public enum CraftingUnitType implements ICraftingUnitType {
    UNIT(0),
    ACCELERATOR(0),
    DENSE_ACCELERATOR(0),
    HYPERDENSE_ACCELERATOR(0),
    QUANTUM_ACCELERATOR(0),
    INTERSTELLAR_ACCELERATOR(0),
    STORAGE_1K(1),
    STORAGE_4K(4),
    STORAGE_16K(16),
    STORAGE_64K(64),
    STORAGE_256K(256),
    STORAGE_1M(1L << 10),
    STORAGE_4M(4L << 10),
    STORAGE_16M(16L << 10),
    STORAGE_64M(64L << 10),
    STORAGE_256M(256L << 10),
    STORAGE_1B(1L << 20),
    STORAGE_4B(4L << 20),
    STORAGE_16B(16L << 20),
    STORAGE_64B(64L << 20),
    STORAGE_256B(256L << 20),
    STORAGE_1T(1L << 30),
    STORAGE_4T(4L << 30),
    STORAGE_16T(16L << 30),
    STORAGE_64T(64L << 30),
    STORAGE_256T(256L << 30),
    STORAGE_1Q(1L << 50),
    STORAGE_4Q(4L << 50),
    STORAGE_16Q(16L << 50),
    STORAGE_64Q(64L << 50),
    STORAGE_256Q(256L << 50),
    MONITOR(0);

    private final long storageKb;

    CraftingUnitType(long storageKb) {
        this.storageKb = storageKb;
    }

    public static CraftingUnitType accelerator(CraftingTier tier) {
        return valueOf(tier.name() + "_ACCELERATOR");
    }

    private CraftingTier acceleratorTier() {
        return CraftingTier.valueOf(name().replace("_ACCELERATOR", ""));
    }

    @Override
    public long getStorageBytes() {
        return SaturatingMath.multiply(1024, this.storageKb);
    }

    @Override
    public int getAcceleratorThreads() {
        return switch (this) {
            case ACCELERATOR -> 1;
            case DENSE_ACCELERATOR, HYPERDENSE_ACCELERATOR, QUANTUM_ACCELERATOR, INTERSTELLAR_ACCELERATOR ->
                acceleratorTier().jobs();
            default -> 0;
        };
    }

    @Override
    public Item getItemFromType() {
        var definition = switch (this) {
            case UNIT -> AEBlocks.CRAFTING_UNIT;
            case ACCELERATOR -> AEBlocks.CRAFTING_ACCELERATOR;
            case DENSE_ACCELERATOR, HYPERDENSE_ACCELERATOR, QUANTUM_ACCELERATOR, INTERSTELLAR_ACCELERATOR ->
                AEBlocks.TIERED_CRAFTING_ACCELERATORS.get(acceleratorTier());
            case STORAGE_1K -> AEBlocks.CRAFTING_STORAGE_1K;
            case STORAGE_4K -> AEBlocks.CRAFTING_STORAGE_4K;
            case STORAGE_16K -> AEBlocks.CRAFTING_STORAGE_16K;
            case STORAGE_64K -> AEBlocks.CRAFTING_STORAGE_64K;
            case STORAGE_256K -> AEBlocks.CRAFTING_STORAGE_256K;
            case MONITOR -> AEBlocks.CRAFTING_MONITOR;
            // The tiers above 256k are registered in a loop
            default -> AEBlocks.HIGH_CRAFTING_STORAGE.entrySet().stream()
                    .filter(e -> name().equalsIgnoreCase("STORAGE_" + e.getKey().namePrefix()))
                    .findFirst()
                    .orElseThrow()
                    .getValue();
        };
        return definition.asItem();
    }
}
