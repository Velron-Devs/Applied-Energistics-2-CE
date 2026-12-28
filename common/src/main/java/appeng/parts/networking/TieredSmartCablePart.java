package appeng.parts.networking;

import appeng.api.parts.IPartItem;
import appeng.api.util.AEColor;
import appeng.core.definitions.AEParts;
import appeng.items.parts.ColoredPartItem;
import appeng.me.IChannelCapacityOwner;

/**
 * Super, hyper and ultra smart cables. They behave like the smart cable with a higher channel capacity.
 */
public class TieredSmartCablePart extends SmartCablePart implements IChannelCapacityOwner {

    private final CableTier tier;

    public TieredSmartCablePart(ColoredPartItem<?> partItem, CableTier tier) {
        super(partItem);
        this.tier = tier;
    }

    @Override
    public CableTier getCableTier() {
        return tier;
    }

    @Override
    public int getBaseChannelCapacity() {
        return tier.smartChannels();
    }

    @Override
    protected IPartItem<?> getPartItemForColor(AEColor color) {
        return AEParts.getTieredSmartCable(tier).item(color);
    }
}
