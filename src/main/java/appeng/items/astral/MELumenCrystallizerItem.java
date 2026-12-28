package appeng.items.astral;

import appeng.items.parts.PartItem;
import appeng.parts.astral.MELumenCrystallizerPart;

public final class MELumenCrystallizerItem extends PartItem<MELumenCrystallizerPart> {
    public MELumenCrystallizerItem() {
        super(new Properties(), MELumenCrystallizerPart.class, MELumenCrystallizerPart::new);
    }
}
