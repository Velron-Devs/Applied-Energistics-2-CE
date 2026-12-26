package appeng.platform;

import java.util.List;
import java.util.Optional;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

/**
 * What shared client code asks of the loader. The other loader has the same methods.
 */
public final class LoaderClientHooks {
    private LoaderClientHooks() {
    }

    /**
     * Shows the tooltip of an item, letting other mods change it where the loader has an event for that.
     */
    public static void renderTooltip(GuiGraphics guiGraphics, Font font, List<Component> lines,
            Optional<TooltipComponent> image, ItemStack stack, int x, int y) {
        guiGraphics.renderTooltip(font, lines, image, x, y);
    }

    /**
     * @return True if the pressed key is the one bound to the mapping.
     */
    public static boolean matches(KeyMapping mapping, int keyCode, int scanCode) {
        return mapping.matches(keyCode, scanCode);
    }

    public static InputConstants.Key getBoundKey(KeyMapping mapping) {
        return KeyBindingHelper.getBoundKeyOf(mapping);
    }
}
