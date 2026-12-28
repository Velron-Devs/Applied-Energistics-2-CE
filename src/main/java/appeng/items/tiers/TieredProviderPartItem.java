package appeng.items.tiers;

import appeng.core.definitions.tiers.CraftingTier;
import appeng.items.parts.PartItem;
import appeng.parts.tiers.TieredProviderPart;

public class TieredProviderPartItem extends PartItem<TieredProviderPart> {
    private final CraftingTier tier;

    public TieredProviderPartItem(Properties properties, CraftingTier tier) {
        super(properties, TieredProviderPart.class, TieredProviderPart::new);
        this.tier = tier;
    }

    public CraftingTier tier() {
        return tier;
    }
}
