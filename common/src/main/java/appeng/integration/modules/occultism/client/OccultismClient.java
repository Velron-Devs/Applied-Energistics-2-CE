package appeng.integration.modules.occultism.client;

import net.minecraft.util.FastColor;
import net.minecraft.world.item.ItemStack;

import appeng.api.client.AEKeyRendering;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.MobSoulKeyType;
import appeng.integration.modules.occultism.summoner.SummonKey;
import appeng.integration.modules.occultism.summoner.SummonKeyType;
import appeng.items.storage.BasicStorageCell;

/**
 * Only load this class if the integration is active.
 */
public final class OccultismClient {
    private OccultismClient() {
    }

    /** The LED of the cell. Without an alpha of its own, the item would be invisible. */
    public static int getCellColor(ItemStack stack, int tintIndex) {
        return FastColor.ARGB32.opaque(BasicStorageCell.getColor(stack, tintIndex));
    }

    public static void registerKeyRendering() {
        AEKeyRendering.register(MobSoulKeyType.INSTANCE, MobSoulKey.class, new MobSoulRenderHandler());
        AEKeyRendering.register(SummonKeyType.INSTANCE, SummonKey.class, new SummonRenderHandler());
    }
}
