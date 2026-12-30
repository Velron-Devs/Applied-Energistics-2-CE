/*
 * The Astral Sorcery support in this package is ported from AppliedAstralsorcery
 * (https://github.com/Aquariverr/AppliedAstralsorcery) by Aquariverr.
 * MIT License, see META-INF/licenses/AppliedAstralsorcery.txt.
 */

package appeng.core.definitions.astral;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;

import appeng.api.features.P2PTunnelAttunement;
import appeng.core.AstralConfig;
import appeng.core.network.astral.ChaliceFluidSelection;
import appeng.core.network.astral.TransmutationFilterSelection;
import appeng.core.network.astral.TransmutationMarkerAmount;
import appeng.helpers.astral.MachineMemoryCard;
import appeng.init.client.astral.AstralClient;
import appeng.integration.modules.astralsorcery.lumen.LumenIntegration;
import appeng.items.astral.AstralFluixCrystalItem;
import appeng.items.astral.MEResonatingWandItem;

/**
 * Astral Sorcery support: lumen storage and ME machines. Only loaded when Astral Sorcery is installed (which brings
 * ObserverLib and Curios): nothing outside this class may touch the rest of the package without checking
 * {@link #isActive()} first. Data generation refers to its content by id only, so it needs no registration.
 */
public final class AstralModule {
    private AstralModule() {
    }

    /**
     * Not active next to the original AppliedAstralsorcery, which does the same things.
     */
    public static boolean isActive() {
        var mods = ModList.get();
        return mods.isLoaded("astralsorcery") && !mods.isLoaded("appliedas");
    }

    public static void init(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.SERVER, AstralConfig.SPEC, "ae2-astral-server.toml");
        AstralContent.register(modBus);

        modBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> {
            LumenIntegration.register();
            P2PTunnelAttunement.registerAttunementTag(AstralContent.STARLIGHT_P2P_TUNNEL);
            MEResonatingWandItem.registerLinking();
        }));
        modBus.addListener(ChaliceFluidSelection::register);
        modBus.addListener(TransmutationFilterSelection::register);
        modBus.addListener(TransmutationMarkerAmount::register);

        NeoForge.EVENT_BUS.register(AstralFluixCrystalItem.class);
        NeoForge.EVENT_BUS.register(MachineMemoryCard.class);

        if (FMLEnvironment.dist.isClient()) {
            AstralClient.register(modBus);
        }
    }
}
