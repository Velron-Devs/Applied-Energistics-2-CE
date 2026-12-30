package appeng.integration.modules.draconicevolution;

import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.core.AppEng;
import appeng.helpers.patternprovider.FusionPatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.items.parts.PartModels;
import appeng.parts.PartModel;
import appeng.parts.crafting.PatternProviderPart;

public class DraconicPatternProviderPart extends PatternProviderPart {
    private static final String BASE = "part/draconic_pattern_provider_base";

    @PartModels
    public static final PartModel DRACONIC_OFF = new PartModel(AppEng.makeId(BASE),
            AppEng.makeId("part/interface_off"));

    @PartModels
    public static final PartModel DRACONIC_ON = new PartModel(AppEng.makeId(BASE),
            AppEng.makeId("part/interface_on"));

    @PartModels
    public static final PartModel DRACONIC_HAS_CHANNEL = new PartModel(AppEng.makeId(BASE),
            AppEng.makeId("part/interface_has_channel"));

    public DraconicPatternProviderPart(IPartItem<?> partItem) {
        super(partItem);
    }

    @Override
    protected PatternProviderLogic createLogic() {
        return new FusionPatternProviderLogic(getMainNode(), this);
    }

    @Override
    public IPartModel getStaticModels() {
        if (isActive() && isPowered()) {
            return DRACONIC_HAS_CHANNEL;
        }
        return isPowered() ? DRACONIC_ON : DRACONIC_OFF;
    }
}
