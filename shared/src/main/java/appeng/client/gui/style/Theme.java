package appeng.client.gui.style;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

import appeng.core.AEConfig;
import appeng.core.AppEng;

/**
 * Switches the AE2 UI between its light and dark theme at runtime, without reloading resources.
 * <p>
 * In dark mode, textures and GUI sprites are redirected to their dark variant if one exists:
 * <ul>
 * <li>Texture <code>ns:textures/path.png</code> is replaced by <code>ns:textures/path_darkmode.png</code>.</li>
 * <li>GUI sprite <code>ns:path</code> is replaced by <code>ns:path_darkmode</code>.</li>
 * </ul>
 * If no dark variant exists, the light variant is used. Colors are switched by
 * {@link ScreenStyle#getColor(PaletteColor)}.
 */
public final class Theme {
    private static final String DARK_MODE_SUFFIX = "_darkmode";

    /**
     * Dark mode is only offered if at least this texture is present, to never draw light text on a light background.
     */
    private static final ResourceLocation MARKER = AppEng.makeId("textures/guis/states_darkmode.png");

    private static final Map<ResourceLocation, ResourceLocation> darkTextures = new HashMap<>();
    private static Boolean available;

    private Theme() {
    }

    /**
     * @return True if the resources needed for dark mode are present.
     */
    public static boolean isAvailable() {
        if (available == null) {
            available = Minecraft.getInstance().getResourceManager().getResource(MARKER).isPresent();
        }
        return available;
    }

    public static boolean isDark() {
        return AEConfig.instance().isDarkMode() && isAvailable();
    }

    /**
     * Called when resources are reloaded, since this changes which dark variants are available.
     */
    static void clearCaches() {
        darkTextures.clear();
        available = null;
    }

    /**
     * Resolves the texture that should actually be used for drawing the given texture with the current theme.
     */
    public static ResourceLocation resolveTexture(ResourceLocation texture) {
        if (!isDark()) {
            return texture;
        }
        return darkTextures.computeIfAbsent(texture, Theme::findDarkTexture);
    }

    /**
     * Resolves the GUI sprite that should actually be used for drawing the given GUI sprite with the current theme.
     */
    public static ResourceLocation resolveGuiSprite(ResourceLocation sprite) {
        if (!isDark()) {
            return sprite;
        }

        var darkSprite = sprite.withSuffix(DARK_MODE_SUFFIX);
        var found = Minecraft.getInstance().getGuiSprites().getSprite(darkSprite);
        return found.contents().name().equals(darkSprite) ? darkSprite : sprite;
    }

    private static ResourceLocation findDarkTexture(ResourceLocation texture) {
        var path = texture.getPath();
        if (!path.endsWith(".png")) {
            return texture;
        }
        var darkTexture = texture.withPath(path.substring(0, path.length() - 4) + DARK_MODE_SUFFIX + ".png");
        return Minecraft.getInstance().getResourceManager().getResource(darkTexture).isPresent() ? darkTexture
                : texture;
    }
}
