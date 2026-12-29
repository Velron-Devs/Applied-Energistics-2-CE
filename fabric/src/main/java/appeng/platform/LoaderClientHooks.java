package appeng.platform;

import java.util.List;
import java.util.Optional;

import com.mojang.blaze3d.platform.InputConstants;

import org.lwjgl.glfw.GLFW;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

import appeng.core.AppEngClient;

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
    /**
     * If the key of the mapping is physically held, no matter which other mappings use the same key.
     */
    public static boolean isHeld(KeyMapping mapping) {
        var key = getBoundKey(mapping);
        if (key.equals(InputConstants.UNKNOWN)) {
            return false;
        }
        var window = Minecraft.getInstance().getWindow().getWindow();
        return switch (key.getType()) {
            case KEYSYM -> InputConstants.isKeyDown(window, key.getValue());
            case MOUSE -> GLFW.glfwGetMouseButton(window, key.getValue()) == GLFW.GLFW_PRESS;
            case SCANCODE -> mapping.isDown();
        };
    }

    /**
     * Keys that AE2 checks on its own, so that they never take the key away from another mapping.
     */
    public static boolean isSharedKey(KeyMapping mapping) {
        return mapping == AppEngClient.MOUSE_WHEEL_ITEM_MODIFIER || mapping == AppEngClient.PART_PLACEMENT_OPPOSITE
                || isGuiKey(mapping);
    }

    /**
     * Keys that only do something in a terminal.
     */
    public static boolean isGuiKey(KeyMapping mapping) {
        return mapping == AppEngClient.PIN_ENTRY || mapping == AppEngClient.FAVORITE_ENTRY
                || mapping == AppEngClient.SEARCH_VIEWER_INGREDIENT;
    }

    public static boolean matches(KeyMapping mapping, int keyCode, int scanCode) {
        return mapping.matches(keyCode, scanCode);
    }

    public static InputConstants.Key getBoundKey(KeyMapping mapping) {
        return KeyBindingHelper.getBoundKeyOf(mapping);
    }
}
