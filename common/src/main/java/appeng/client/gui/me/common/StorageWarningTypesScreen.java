/*
 * Based on AE2 Storage Warnings by Unfamily (MIT License).
 */

package appeng.client.gui.me.common;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.Consumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.renderer.Rect2i;

import guideme.PageAnchor;

import appeng.api.stacks.AEKeyType;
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
 * Terminal sub screen to turn the storage warnings on or off, all of them or by resource type.
 */
public class StorageWarningTypesScreen<C extends MEStorageMenu> extends AESubScreen<C, MEStorageScreen<C>> {

    private static final int SPACING = AECheckbox.SIZE + 6;
    /** Its text may take two lines */
    private static final int SWITCH_HEIGHT = SPACING + 6;
    private static final int SWITCH_WIDTH = 180;

    public StorageWarningTypesScreen(MEStorageScreen<C> parent) {
        super(parent, "/screens/key_type_selection.json");

        widgets.add("back", new TabButton(Icon.BACK, menu.getHost().getMainMenuIcon().getHoverName(),
                btn -> returnToParent()));
        widgets.add("keytypes", new Checkboxes());
        setTextContent("dialog_title", GuiText.StorageWarningTypesTitle.text());

        var height = 20 + SWITCH_HEIGHT + AEKeyTypes.getAll().size() * SPACING + 6;
        this.style.getGeneratedBackground().setHeight(height);
        this.imageHeight = height;
    }

    static <C extends MEStorageMenu> void open(MEStorageScreen<C> terminal) {
        terminal.switchToScreen(new StorageWarningTypesScreen<>(terminal));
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

            var typeCheckboxes = new ArrayList<AECheckbox>();
            var enabled = new AECheckbox(x, y, SWITCH_WIDTH, AECheckbox.SIZE, screen.getStyle(),
                    GuiText.StorageWarningEnabled.text());
            enabled.setSelected(config.isStorageWarnings());
            enabled.setChangeListener(() -> {
                config.setStorageWarnings(enabled.isSelected());
                typeCheckboxes.forEach(checkbox -> checkbox.active = enabled.isSelected());
            });
            addWidget.accept(enabled);
            y += SWITCH_HEIGHT;

            // Always in the same order, items and fluids first
            var keyTypes = AEKeyTypes.getAll().stream().sorted(Comparator.comparing(AEKeyType::getRawId)).toList();
            for (var keyType : keyTypes) {
                var text = keyType.getDescription();
                var width = 24 + Minecraft.getInstance().font.width(text);
                var checkbox = new AECheckbox(x, y, width, AECheckbox.SIZE, screen.getStyle(), text);
                checkbox.setSelected(config.isStorageWarningFor(keyType.getId()));
                checkbox.setChangeListener(
                        () -> config.setStorageWarningFor(keyType.getId(), checkbox.isSelected()));
                checkbox.active = enabled.isSelected();
                typeCheckboxes.add(checkbox);
                addWidget.accept(checkbox);
                y += SPACING;
            }
        }
    }
}
