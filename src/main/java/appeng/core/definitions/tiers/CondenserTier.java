package appeng.core.definitions.tiers;

/**
 * The matter condenser tiers. Each one doubles the previous.
 */
public enum CondenserTier {
    MK1,
    MK2,
    MK3,
    MK4,
    MK5,
    MK6,
    MK7,
    MK8;

    public int level() {
        return ordinal() + 1;
    }

    public int multiplier() {
        return 2 << ordinal();
    }

    public String suffix() {
        return "mk" + level();
    }
}
