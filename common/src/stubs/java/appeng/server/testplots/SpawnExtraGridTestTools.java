package appeng.server.testplots;

import net.minecraft.resources.ResourceLocation;

import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGrid;

public class SpawnExtraGridTestTools {
    public SpawnExtraGridTestTools(ResourceLocation plotId, InternalInventory inventory, IGrid grid) {
    }

    public static void fire(SpawnExtraGridTestTools event) {
    }

    public InternalInventory getInventory() {
        throw new AssertionError();
    }

    public IGrid getGrid() {
        throw new AssertionError();
    }
}
