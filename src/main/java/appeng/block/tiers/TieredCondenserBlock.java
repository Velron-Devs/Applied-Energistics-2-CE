package appeng.block.tiers;

import appeng.block.misc.CondenserBlock;
import appeng.core.definitions.tiers.CondenserTier;

/**
 * A matter condenser that counts every condensed item several times. It shares the screen and logic of the basic one.
 */
public class TieredCondenserBlock extends CondenserBlock {
    private final CondenserTier tier;

    public TieredCondenserBlock(CondenserTier tier) {
        this.tier = tier;
    }

    public CondenserTier tier() {
        return tier;
    }
}
