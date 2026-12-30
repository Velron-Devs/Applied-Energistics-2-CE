package appeng.integration.modules.mekanism;

import net.minecraft.network.chat.Component;

import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.core.AppEng;
import appeng.helpers.patternprovider.MekanisticPatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.items.parts.PartModels;
import appeng.items.tools.MemoryCardItem;
import appeng.parts.PartModel;
import appeng.parts.crafting.PatternProviderPart;

public class MekanisticPatternProviderPart extends PatternProviderPart {
    private static final String BASE = "part/mekanistic_pattern_provider_base";

    @PartModels
    public static final PartModel MEKANISTIC_OFF = new PartModel(AppEng.makeId(BASE),
            AppEng.makeId("part/interface_off"));

    @PartModels
    public static final PartModel MEKANISTIC_ON = new PartModel(AppEng.makeId(BASE),
            AppEng.makeId("part/interface_on"));

    @PartModels
    public static final PartModel MEKANISTIC_HAS_CHANNEL = new PartModel(AppEng.makeId(BASE),
            AppEng.makeId("part/interface_has_channel"));

    public MekanisticPatternProviderPart(IPartItem<?> partItem) {
        super(partItem);
    }

    @Override
    protected PatternProviderLogic createLogic() {
        return new MekanisticPatternProviderLogic(getMainNode(), this);
    }

    /** Shared with the block. */
    @Override
    protected Component getMemoryCardSourceName() {
        return MemoryCardItem.getSettingsSourceName(MekanismContent.providerBlock());
    }

    @Override
    public IPartModel getStaticModels() {
        if (isActive() && isPowered()) {
            return MEKANISTIC_HAS_CHANNEL;
        }
        return isPowered() ? MEKANISTIC_ON : MEKANISTIC_OFF;
    }
}
