package appeng.items.tiers;

import appeng.core.definitions.tiers.CraftingTier;
import appeng.items.parts.PartItem;
import appeng.parts.tiers.TieredInterfacePart;

/**
 * The cable version of a tiered interface.
 */
public class TieredInterfacePartItem extends PartItem<TieredInterfacePart> {
    private final CraftingTier tier;

    public TieredInterfacePartItem(Properties properties, CraftingTier tier) {
        super(properties, TieredInterfacePart.class, TieredInterfacePart::new);
        this.tier = tier;
    }

    public CraftingTier tier() {
        return tier;
    }
}
