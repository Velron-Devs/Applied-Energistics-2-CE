/*
 * Based on AE2 Storage Warnings by Unfamily (MIT License).
 */

package appeng.client.gui.me.common;

import java.util.function.Consumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.renderer.Rect2i;

import guideme.PageAnchor;

import appeng.api.stacks.AEKeyTypes;
import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.ICompositeWidget;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.AECheckbox;
import appeng.client.gui.widgets.TabButton;
import appeng.core.localization.GuiText;
import appeng.menu.me.common.MEStorageMenu;

/**
 * Terminal sub screen to choose the resource types for which storage warnings are shown.
 */
public class StorageWarningTypesScreen<C extends MEStorageMenu> extends AESubScreen<C, MEStorageScreen<C>> {

    private static final int SPACING = AECheckbox.SIZE + 6;

    public StorageWarningTypesScreen(MEStorageScreen<C> parent) {
        super(parent, "/screens/key_type_selection.json");

        widgets.add("back", new TabButton(Icon.BACK, menu.getHost().getMainMenuIcon().getHoverName(),
                btn -> returnToParent()));
        widgets.add("keytypes", new Checkboxes());
        setTextContent("dialog_title", GuiText.StorageWarningTypesTitle.text());

        var height = 20 + AEKeyTypes.getAll().size() * SPACING + 6;
        this.style.getGeneratedBackground().setHeight(height);
        this.imageHeight = height;
    }

    @Nullable
    @Override
    protected PageAnchor getHelpTopic() {
        return StorageWarningScreen.HELP_PAGE;
    }

    private class Checkboxes implements ICompositeWidget {
        private Rect2i bounds = new Rect2i(0, 0, 0, 0);

        @Override
        public void setPosition(Point position) {
            bounds = new Rect2i(position.getX(), position.getY(), bounds.getWidth(), bounds.getHeight());
        }

        @Override
        public void setSize(int width, int height) {
            bounds = new Rect2i(bounds.getX(), bounds.getY(), width, height);
        }

        @Override
        public Rect2i getBounds() {
            return bounds;
        }

        @Override
        public void populateScreen(Consumer<AbstractWidget> addWidget, Rect2i screenBounds, AEBaseScreen<?> screen) {
            var x = bounds.getX() + screenBounds.getX();
            var y = bounds.getY() + screenBounds.getY();

            for (var keyType : AEKeyTypes.getAll()) {
                var text = keyType.getDescription();
                var width = 24 + Minecraft.getInstance().font.width(text);
                var checkbox = new AECheckbox(x, y, width, AECheckbox.SIZE, screen.getStyle(), text);
                checkbox.setSelected(config.isStorageWarningFor(keyType.getId()));
                checkbox.setChangeListener(
                        () -> config.setStorageWarningFor(keyType.getId(), checkbox.isSelected()));
                addWidget.accept(checkbox);
                y += SPACING;
            }
        }
    }
}
