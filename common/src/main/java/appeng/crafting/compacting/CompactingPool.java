package appeng.crafting.compacting;

import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongMaps;

import appeng.api.stacks.AEKey;

/**
 * The single stock of a compacting drawer, shared by all its tiers (nugget, ingot, block...). The drawer shows every
 * tier as if it held the whole stock, so the network sees e.g. 81 nuggets AND 9 ingots AND 1 block while taking any of
 * them empties the others.
 * <p>
 * Ported from AE2 Compacting Fix by Roni Cohen (MIT).
 *
 * @param baseAmount the stock, in the smallest unit (e.g. nuggets)
 * @param factors    for each tier, how many smallest units one item is worth (nugget 1, ingot 9, block 81)
 */
public record CompactingPool(long baseAmount, Object2LongMap<AEKey> factors) {

    public CompactingPool {
        factors = Object2LongMaps.unmodifiable(factors);
    }

    public long factor(AEKey key) {
        return factors.getLong(key);
    }

    /** How many items of this tier the drawer shows: the whole stock, converted. */
    public long view(AEKey key) {
        return baseAmount / factor(key);
    }
}
