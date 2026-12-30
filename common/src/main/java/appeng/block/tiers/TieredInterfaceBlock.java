package appeng.block.tiers;

import appeng.block.misc.InterfaceBlock;
import appeng.core.definitions.tiers.CraftingTier;

/**
 * An interface with several pages of slots.
 */
public class TieredInterfaceBlock extends InterfaceBlock {
    private final CraftingTier tier;

    public TieredInterfaceBlock(CraftingTier tier) {
        this.tier = tier;
    }

    public CraftingTier tier() {
        return tier;
    }
}
