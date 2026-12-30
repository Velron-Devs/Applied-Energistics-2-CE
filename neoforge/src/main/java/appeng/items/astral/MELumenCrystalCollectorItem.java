package appeng.items.astral;

import appeng.items.parts.PartItem;
import appeng.parts.astral.MELumenCrystalCollectorPart;

public final class MELumenCrystalCollectorItem extends PartItem<MELumenCrystalCollectorPart> {
    public MELumenCrystalCollectorItem() {
        super(new Properties(), MELumenCrystalCollectorPart.class, MELumenCrystalCollectorPart::new);
    }
}
