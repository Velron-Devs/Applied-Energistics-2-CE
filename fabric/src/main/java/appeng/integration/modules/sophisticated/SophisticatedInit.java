package appeng.integration.modules.sophisticated;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerRegistry;

import appeng.api.ids.AECreativeTabIds;
import appeng.core.AppEng;

/**
 * Entry point of the optional compatibility. Must only be touched if Sophisticated Core is loaded.
 */
public final class SophisticatedInit {
    private SophisticatedInit() {
    }

    public static void init() {
        for (var kind : RemoteKind.values()) {
            var id = AppEng.makeId(kind.itemId());
            var item = Registry.register(BuiltInRegistries.ITEM, id, new RemoteUpgradeItem(kind));
            SophisticatedCompat.UPGRADES.put(kind, () -> item);
            UpgradeContainerRegistry.register(id, RemoteUpgradeContainer.TYPE);
        }
        RemoteTerminalLocator.register();
        Registry.register(BuiltInRegistries.MENU, AppEng.makeId("remote_terminal"), RemoteMenus.TERMINAL);
        Registry.register(BuiltInRegistries.MENU, AppEng.makeId("remote_crafting"), RemoteMenus.CRAFTING);
        ItemGroupEvents.modifyEntriesEvent(AECreativeTabIds.MAIN).register(entries -> SophisticatedCompat.UPGRADES
                .values().forEach(item -> entries.accept(item.get())));
    }
}
