package appeng.items.astral;

import appeng.items.parts.PartItem;
import appeng.parts.astral.StarlightP2PTunnelPart;

public final class StarlightP2PTunnelItem extends PartItem<StarlightP2PTunnelPart> {
    public StarlightP2PTunnelItem() {
        super(new Properties(), StarlightP2PTunnelPart.class, StarlightP2PTunnelPart::new);
    }
}
