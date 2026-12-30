package appeng.core.definitions.tiers;

import java.util.Locale;
import java.util.function.Supplier;

import net.minecraft.world.level.ItemLike;

import appeng.core.definitions.AEItems;
import appeng.core.localization.TierText;

/**
 * The tiers of the molecular assemblers, pattern providers, interfaces, co-processors and crystal growth chambers. Each
 * one uses one of the fork's high tier processors.
 */
public enum CraftingTier {
    DENSE("Dense", 10, 1000, () -> AEItems.MILLION_PROCESSOR),
    HYPERDENSE("Hyperdense", 40, 2000, () -> AEItems.BILLION_PROCESSOR),
    QUANTUM("Quantum", 70, 3000, () -> AEItems.TRILLION_PROCESSOR),
    INTERSTELLAR("Interstellar", 200, 4000, () -> AEItems.QUINTILLION_PROCESSOR);

    private final String englishName;
    private final int jobs;
    private final int patterns;
    private final Supplier<ItemLike> processor;

    CraftingTier(String englishName, int jobs, int patterns, Supplier<ItemLike> processor) {
        this.englishName = englishName;
        this.jobs = jobs;
        this.patterns = patterns;
        this.processor = processor;
    }

    public String englishName() {
        return englishName;
    }

    /**
     * How many crafting jobs an assembler of this tier runs at once, and how many threads its co-processor adds.
     */
    public int jobs() {
        return jobs;
    }

    /**
     * How many slots an interface of this tier has.
     */
    public int interfaceSlots() {
        return 36 * (ordinal() + 1);
    }

    /**
     * How many rows a crystal growth chamber of this tier has.
     */
    public int growthRows() {
        return 6 * (ordinal() + 1);
    }

    /**
     * How many patterns a provider of this tier holds.
     */
    public int patterns() {
        return patterns;
    }

    public ItemLike processor() {
        return processor.get();
    }

    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    public TierText assemblerTitle() {
        return switch (this) {
            case DENSE -> TierText.DenseAssembler;
            case HYPERDENSE -> TierText.HyperdenseAssembler;
            case QUANTUM -> TierText.QuantumAssembler;
            case INTERSTELLAR -> TierText.InterstellarAssembler;
        };
    }
}
