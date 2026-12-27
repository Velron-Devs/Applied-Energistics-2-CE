package appeng.platform;

import java.util.List;
import java.util.Optional;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

public final class LoaderClientHooks {
    public static void renderTooltip(GuiGraphics guiGraphics, Font font, List<Component> lines,
            Optional<TooltipComponent> image, ItemStack stack, int x, int y) {
    }

    public static boolean matches(KeyMapping mapping, int keyCode, int scanCode) {
        throw new AssertionError();
    }

    public static InputConstants.Key getBoundKey(KeyMapping mapping) {
        throw new AssertionError();
    }
}
