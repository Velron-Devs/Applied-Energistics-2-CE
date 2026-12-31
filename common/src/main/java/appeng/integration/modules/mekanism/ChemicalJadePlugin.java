package appeng.integration.modules.mekanism;

import net.minecraft.resources.ResourceLocation;

import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

import appeng.api.AECapabilities;
import appeng.platform.Lookups;

/**
 * Mekanism lists the chemical tanks of interfaces and pattern providers, which already show them as their slots.
 */
@WailaPlugin(MekanismSupport.MOD_ID)
public class ChemicalJadePlugin implements IWailaPlugin {
    private static final ResourceLocation CHEMICALS = ResourceLocation.fromNamespaceAndPath(MekanismSupport.MOD_ID,
            "chemical");

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        if (!MekanismSupport.isModLoaded()) {
            return;
        }
        registration.addTooltipCollectedCallback((box, accessor) -> {
            if (accessor instanceof BlockAccessor block
                    && Lookups.find(AECapabilities.GENERIC_INTERNAL_INV, block.getLevel(), block.getPosition(),
                            block.getBlockState(), block.getBlockEntity(), block.getSide()) != null) {
                box.getTooltip().remove(CHEMICALS);
            }
        });
    }
}
