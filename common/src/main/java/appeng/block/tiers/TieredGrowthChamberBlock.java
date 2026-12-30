package appeng.block.tiers;

import appeng.block.misc.CrystalGrowthChamberBlock;
import appeng.core.definitions.tiers.CraftingTier;

/**
 * A crystal growth chamber with several pages of rows.
 */
public class TieredGrowthChamberBlock extends CrystalGrowthChamberBlock {
    private final CraftingTier tier;

    public TieredGrowthChamberBlock(CraftingTier tier) {
        this.tier = tier;
    }

    public CraftingTier tier() {
        return tier;
    }
}
