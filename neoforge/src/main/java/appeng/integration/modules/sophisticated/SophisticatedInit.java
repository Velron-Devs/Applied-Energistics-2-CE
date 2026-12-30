package appeng.integration.modules.sophisticated;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerRegistry;

import appeng.api.ids.AECreativeTabIds;
import appeng.core.AppEng;
import appeng.integration.modules.sophisticated.client.SophisticatedClientInit;

/**
 * Entry point of the optional compatibility. Must only be touched if Sophisticated Core is loaded.
 */
public final class SophisticatedInit {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AppEng.MOD_ID);
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU,
            AppEng.MOD_ID);

    private SophisticatedInit() {
    }

    public static void init(IEventBus modEventBus) {
        for (var kind : RemoteKind.values()) {
            SophisticatedCompat.UPGRADES.put(kind, ITEMS.register(kind.itemId(), () -> new RemoteUpgradeItem(kind)));
        }
        ITEMS.register(modEventBus);
        RemoteTerminalLocator.register();
        MENUS.register("remote_terminal", () -> RemoteMenus.TERMINAL);
        MENUS.register("remote_crafting", () -> RemoteMenus.CRAFTING);
        MENUS.register(modEventBus);
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> {
            for (var kind : RemoteKind.values()) {
                UpgradeContainerRegistry.register(AppEng.makeId(kind.itemId()), RemoteUpgradeContainer.TYPE);
            }
        }));
        modEventBus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == AECreativeTabIds.MAIN) {
                SophisticatedCompat.UPGRADES.values().forEach(item -> event.accept(item.get()));
            }
        });
        if (FMLEnvironment.dist == Dist.CLIENT) {
            SophisticatedClientInit.init(modEventBus);
        }
    }
}
