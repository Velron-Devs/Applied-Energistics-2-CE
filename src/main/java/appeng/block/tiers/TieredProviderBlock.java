package appeng.block.tiers;

import appeng.core.definitions.tiers.CraftingTier;
import appeng.block.crafting.PatternProviderBlock;

public class TieredProviderBlock extends PatternProviderBlock {
    private final CraftingTier tier;

    public TieredProviderBlock(CraftingTier tier) {
        this.tier = tier;
    }

    public CraftingTier tier() {
        return tier;
    }
}
