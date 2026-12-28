package appeng.init.client.machines;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;

import appeng.client.render.tesr.InscriberTESR;
import appeng.core.definitions.machines.MachinesModule;
import appeng.client.gui.machines.AEBrewingScreen;
import appeng.client.gui.machines.AEContainerProtectionScreen;
import appeng.client.render.machines.AEEnchantingTableRenderer;
import appeng.client.gui.machines.AEEnchantingTableScreen;
import appeng.client.gui.machines.AEFishScreen;
import appeng.me.protection.ProtectionNetwork;

/** Client only registrations. */
public final class MachinesClient {
    private MachinesClient() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener((RegisterMenuScreensEvent event) -> {
            event.register(MachinesModule.ENCHANTING_TABLE_MENU.get(), AEEnchantingTableScreen::new);
            event.register(MachinesModule.FISH_MENU.get(), AEFishScreen::new);
            event.register(MachinesModule.BREWING_MENU.get(), AEBrewingScreen::new);
            event.register(MachinesModule.CONTAINER_PROTECTION_MENU.get(), AEContainerProtectionScreen::new);
        });
        modBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> {
            event.registerBlockEntityRenderer(MachinesModule.ENCHANTING_TABLE_ENTITY.get(),
                    AEEnchantingTableRenderer::new);
            event.registerBlockEntityRenderer(MachinesModule.inscriberEntity().get(), InscriberTESR::new);
        });
        ProtectionNetwork.bindClient(ContainerProtectionClient::state, ContainerProtectionClient::reply);
        NeoForge.EVENT_BUS.register(ContainerProtectionClient.class);
    }
}
