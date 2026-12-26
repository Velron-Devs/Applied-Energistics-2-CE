package appeng.crafting;

/**
 * Upper bounds for the amounts that players can request or encode.
 */
public final class CraftingLimits {
    /**
     * Largest amount (in the smallest unit of the resource, i.e. items or mB) that can be requested for auto-crafting.
     */
    public static final long MAX_REQUEST_AMOUNT = 1_000_000_000_000L;

    /**
     * Largest amount (in display units, i.e. items or buckets) of a single processing pattern slot.
     */
    public static final long MAX_PATTERN_SLOT_UNITS = 1_000_000_000L;

    private CraftingLimits() {
    }
}
