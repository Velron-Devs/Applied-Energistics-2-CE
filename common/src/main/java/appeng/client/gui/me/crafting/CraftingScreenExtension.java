package appeng.client.gui.me.crafting;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.WidgetContainer;

/**
 * Lets addons add to the crafting confirmation and crafting status screens. Register factories using
 * {@link CraftingScreenExtensions}. One instance is created per opened screen.
 *
 * @param <S> The screen type.
 * @param <E> The type of the entries shown in the table of the screen.
 */
public interface CraftingScreenExtension<S extends AEBaseScreen<?>, E> {
    /**
     * Called at the end of the screen's constructor. Widgets added here need a position in the screen's style JSON.
     */
    default void init(S screen, WidgetContainer widgets) {
    }

    default void updateBeforeRender(S screen) {
    }

    default void drawForeground(S screen, GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX,
            int mouseY) {
    }

    /**
     * Add lines to the small text shown inside a table cell.
     */
    default void addEntryDescription(E entry, List<Component> lines) {
    }

    /**
     * Add lines to the tooltip of a table cell.
     */
    default void addEntryTooltip(E entry, List<Component> lines) {
    }
}
