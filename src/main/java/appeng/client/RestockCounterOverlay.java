/*
 * Based on the restock counter of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */

package appeng.client;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AmountFormat;
import appeng.api.stacks.GenericStack;
import appeng.core.AppEng;

/**
 * Draws the amount that is left in the network over the hotbar slots that are restocked from it.
 */
public final class RestockCounterOverlay {
    private static final float SCALE = 0.5f;

    private static List<@Nullable GenericStack> hotbar = List.of();

    private RestockCounterOverlay() {
    }

    public static void register(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.HOTBAR, AppEng.makeId("restock_counter"), RestockCounterOverlay::render);
    }

    public static void update(List<@Nullable GenericStack> counts) {
        hotbar = counts;
    }

    public static void clear() {
        hotbar = List.of();
    }

    private static void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
        var minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null || minecraft.options.hideGui || player.isSpectator() || player.isCreative()) {
            return;
        }

        var font = minecraft.font;
        for (int i = 0; i < Math.min(hotbar.size(), Inventory.getSelectionSize()); i++) {
            var entry = hotbar.get(i);
            // The counts may be a few ticks old, so only draw them if the slot still holds the same item
            if (entry == null || !(entry.what() instanceof AEItemKey key)
                    || !key.matches(player.getInventory().getItem(i))) {
                continue;
            }

            var x = guiGraphics.guiWidth() / 2 - 90 + i * 20 + 2;
            var y = guiGraphics.guiHeight() - 19;

            var pose = guiGraphics.pose();
            pose.pushPose();
            pose.translate(x, y, 200);
            pose.scale(SCALE, SCALE, 1);
            var text = key.formatAmount(entry.amount(), AmountFormat.SLOT);
            guiGraphics.drawString(font, text, 0, 0, entry.amount() > 0 ? 0xFFFFFF : 0xFF5555, true);
            pose.popPose();
        }
    }
}
