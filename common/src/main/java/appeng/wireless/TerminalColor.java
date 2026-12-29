/*
 * Adapted from Wireless Terminal Color! by Fooba (LGPL-3.0-only).
 */
package appeng.wireless;

import org.jetbrains.annotations.Nullable;

import net.minecraft.Util;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.CraftingInput;

import appeng.helpers.WirelessTerminalMenuHost;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.AEBaseMenu;

/**
 * The color and the name of wireless terminals. They are dyed and washed like leather armor. A terminal that was dyed
 * with all 16 dyes over time can also change its color all the time, when it is named {@code jeb_} or from its
 * settings.
 */
public final class TerminalColor {
    public static final int MAX_NAME_LENGTH = 50;

    // The same names as in the NeoForge-only branch of this project, so that its terminals keep working
    private static final String TAG_DYES_USED = "terminal_dyes_used";
    private static final String TAG_RAINBOW = "terminal_rainbow";
    private static final int ALL_DYES = 0xFFFF;
    private static final int RAINBOW_MILLIS = 8000;
    /** How much of the background of a screen stays as it is, so that texts can be read on it. */
    private static final float SCREEN_LIGHTNESS = 0.7f;

    private TerminalColor() {
    }

    /**
     * Remembers which dyes went into a terminal.
     */
    public static void rememberDyes(ItemStack result, CraftingInput input) {
        if (!(result.getItem() instanceof WirelessTerminalItem)) {
            return;
        }
        var previous = getData(result).getInt(TAG_DYES_USED);
        var used = previous;
        for (var stack : input.items()) {
            if (stack.getItem() instanceof DyeItem dye) {
                used |= 1 << dye.getDyeColor().getId();
            }
        }
        if (used != previous) {
            var dyes = used;
            CustomData.update(DataComponents.CUSTOM_DATA, result, tag -> tag.putInt(TAG_DYES_USED, dyes));
        }
    }

    public static boolean hasAllDyes(ItemStack stack) {
        return stack.getItem() instanceof WirelessTerminalItem && getData(stack).getInt(TAG_DYES_USED) == ALL_DYES;
    }

    /**
     * @return Whether the terminal goes through all colors. One whose color was washed off does not.
     */
    public static boolean isRainbow(ItemStack stack) {
        if (!stack.has(DataComponents.DYED_COLOR) || !hasAllDyes(stack)) {
            return false;
        }
        var data = getData(stack);
        if (data.contains(TAG_RAINBOW)) {
            return data.getBoolean(TAG_RAINBOW);
        }
        var name = stack.get(DataComponents.CUSTOM_NAME);
        return name != null && name.getString().equals("jeb_");
    }

    public static void setRainbow(ItemStack stack, boolean rainbow) {
        if (hasAllDyes(stack)) {
            CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putBoolean(TAG_RAINBOW, rainbow));
        }
    }

    public static void rename(ItemStack stack, String name) {
        name = StringUtil.filterText(name).strip();
        if (name.isEmpty()) {
            stack.remove(DataComponents.CUSTOM_NAME);
        } else {
            name = name.substring(0, Math.min(name.length(), MAX_NAME_LENGTH));
            stack.set(DataComponents.CUSTOM_NAME, Component.literal(name));
        }
    }

    /**
     * Colors the second layer of the item, which covers the screen and the tip of the antenna.
     */
    public static int getItemColor(ItemStack stack, int tintIndex) {
        // Invisible without a color
        return tintIndex != 1 ? -1 : getColor(stack);
    }

    /**
     * @return The opaque color of the terminal, or 0 if it has none.
     */
    private static int getColor(ItemStack stack) {
        if (isRainbow(stack)) {
            return FastColor.ARGB32
                    .opaque(Mth.hsvToRgb(Util.getMillis() % RAINBOW_MILLIS / (float) RAINBOW_MILLIS, 1, 1));
        }
        var color = stack.get(DataComponents.DYED_COLOR);
        return color == null ? 0 : FastColor.ARGB32.opaque(color.rgb());
    }

    /**
     * @return Red, green and blue to multiply the background of a screen with, or null if it wasn't opened from a dyed
     *         terminal.
     */
    @Nullable
    public static float[] getScreenTint(AEBaseMenu menu) {
        if (!(menu.getTarget() instanceof WirelessTerminalMenuHost<?> host)) {
            return null;
        }
        var color = getColor(host.getItemStack());
        if (color == 0) {
            return null;
        }
        return new float[] { lighten(FastColor.ARGB32.red(color)), lighten(FastColor.ARGB32.green(color)),
                lighten(FastColor.ARGB32.blue(color)) };
    }

    private static float lighten(int channel) {
        return Mth.lerp(SCREEN_LIGHTNESS, channel / 255f, 1);
    }

    private static CompoundTag getData(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }
}
