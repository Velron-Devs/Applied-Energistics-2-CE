/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.integration.modules.mekanism.multiplier;

/**
 * The four machine tiers. Energy values are given in FE like the original and stored as AE.
 */
public enum MultiplierTier {
    BASIC("", "", 1, 200_000, 3, 3, 1),
    ADVANCED("_advanced", "Advanced ", 2, 800_000, 6, 5, 2),
    ELITE("_elite", "Elite ", 4, 3_200_000, 9, 7, 4),
    ULTIMATE("_ultimate", "Ultimate ", 8, 12_800_000, 12, 9, 8);

    public final String idSuffix;
    public final String namePrefix;
    public final int speed;
    public final int energyCapacityFe;
    /** Output slots of the multiplier. */
    public final int outputSlots;
    /** Parallel input and output columns of the processing machine. */
    public final int columns;
    /** Seed slots of the multiplier, 64 crystals each. */
    public final int seedSlots;

    MultiplierTier(String idSuffix, String namePrefix, int speed, int energyCapacityFe, int outputSlots, int columns,
            int seedSlots) {
        this.idSuffix = idSuffix;
        this.namePrefix = namePrefix;
        this.speed = speed;
        this.energyCapacityFe = energyCapacityFe;
        this.outputSlots = outputSlots;
        this.columns = columns;
        this.seedSlots = seedSlots;
    }
}
