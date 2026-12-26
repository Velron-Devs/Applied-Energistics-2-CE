package appeng.integration.modules.sophisticated;

import java.util.EnumMap;
import java.util.Map;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerRegistry;

import appeng.api.ids.AECreativeTabIds;
import appeng.integration.modules.sophisticated.client.SophisticatedClient;

/**
 * Entry point of the optional compatibility. Must only be touched if Sophisticated Core is loaded.
 */
public final class SophisticatedCompat {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("ae2");

    public static final Map<RemoteKind, DeferredItem<RemoteUpgradeItem>> UPGRADES = new EnumMap<>(RemoteKind.class);

    private SophisticatedCompat() {
    }

    public static void init(IEventBus modEventBus) {
        for (var kind : RemoteKind.values()) {
            UPGRADES.put(kind, ITEMS.register(kind.itemId(), () -> new RemoteUpgradeItem(kind)));
        }
        ITEMS.register(modEventBus);
        RemoteTerminalLocator.register();
        RemoteMenus.MENUS.register(modEventBus);

        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> UPGRADES.values()
                .forEach(item -> UpgradeContainerRegistry.register(item.getId(), RemoteUpgradeContainer.TYPE))));
        modEventBus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == AECreativeTabIds.MAIN) {
                UPGRADES.values().forEach(item -> event.accept(item.get()));
            }
        });

        if (FMLEnvironment.dist == Dist.CLIENT) {
            SophisticatedClient.init(modEventBus);
        }
    }
}
