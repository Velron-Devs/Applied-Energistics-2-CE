package appeng.init;

import net.minecraft.core.cauldron.CauldronInteraction;

import appeng.core.definitions.AEItems;
import appeng.items.tools.MemoryCardItem;
import appeng.items.tools.powered.AbstractPortableCell;
import appeng.items.tools.powered.WirelessTerminalItem;

public class InitCauldronInteraction {
    public static void init() {
        // Undye all dyeable items
        for (var def : AEItems.getItems()) {
            if (def.asItem() instanceof AbstractPortableCell || def.asItem() instanceof MemoryCardItem
                    || def.asItem() instanceof WirelessTerminalItem) {
                CauldronInteraction.WATER.map().put(def.asItem(), CauldronInteraction.DYED_ITEM);
            }
        }
    }
}
