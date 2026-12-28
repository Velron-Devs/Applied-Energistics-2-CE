package appeng.parts.networking;

import appeng.api.parts.IPartItem;
import appeng.api.util.AEColor;
import appeng.core.definitions.AEParts;
import appeng.items.parts.ColoredPartItem;
import appeng.me.IChannelCapacityOwner;

/**
 * Super, hyper and ultra dense cables. They behave like the smart dense cable with a higher channel capacity.
 */
public class TieredDenseCablePart extends SmartDenseCablePart implements IChannelCapacityOwner {

    private final CableTier tier;

    public TieredDenseCablePart(ColoredPartItem<?> partItem, CableTier tier) {
        super(partItem);
        this.tier = tier;
    }

    @Override
    public CableTier getCableTier() {
        return tier;
    }

    @Override
    public int getBaseChannelCapacity() {
        return tier.denseChannels();
    }

    @Override
    protected IPartItem<?> getPartItemForColor(AEColor color) {
        return AEParts.getTieredDenseCable(tier).item(color);
    }
}
