package appeng.client.gui.me.common;

import org.jetbrains.annotations.Nullable;

import guideme.PageAnchor;

import appeng.client.gui.AESubScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.AECheckbox;
import appeng.client.gui.widgets.TabButton;
import appeng.core.AppEng;
import appeng.core.localization.GuiText;
import appeng.core.localization.UploadText;
import appeng.menu.me.common.MEStorageMenu;

/**
 * The settings that only pattern encoding terminals have.
 */
public class PatternTerminalSettingsScreen<C extends MEStorageMenu> extends AESubScreen<C, MEStorageScreen<C>> {
    private static final PageAnchor HELP_PAGE = new PageAnchor(
            AppEng.makeId("items-blocks-machines/patterns.md"), null);

    private final AECheckbox restockBlankPatterns;
    private final AECheckbox returnPatternButton;
    private final AECheckbox uploadButton;
    private final AECheckbox uploadAuto;

    private PatternTerminalSettingsScreen(MEStorageScreen<C> parent) {
        super(parent, "/screens/terminals/pattern_terminal_settings.json");

        widgets.add("back", new TabButton(Icon.BACK, menu.getHost().getMainMenuIcon().getHoverName(),
                btn -> returnToParent()));
        restockBlankPatterns = widgets.addCheckbox("restockBlankPatterns",
                GuiText.TerminalSettingsRestockPatterns.text(), this::save);
        returnPatternButton = widgets.addCheckbox("returnPatternButton",
                GuiText.TerminalSettingsReturnPattern.text(), this::save);
        uploadButton = widgets.addCheckbox("uploadButton", UploadText.SettingButton.text(), this::save);
        uploadAuto = widgets.addCheckbox("uploadAuto", UploadText.SettingAutoUpload.text(), this::save);

        restockBlankPatterns.setSelected(config.isRestockBlankPatterns());
        returnPatternButton.setSelected(config.isReturnPatternButton());
        uploadButton.setSelected(config.isPatternUploadButton());
        uploadAuto.setSelected(config.isPatternUploadAuto());
        uploadAuto.active = uploadButton.isSelected();
    }

    static <C extends MEStorageMenu> void open(MEStorageScreen<C> terminal) {
        terminal.switchToScreen(new PatternTerminalSettingsScreen<>(terminal));
    }

    private void save() {
        config.setRestockBlankPatterns(restockBlankPatterns.isSelected());
        config.setReturnPatternButton(returnPatternButton.isSelected());
        config.setPatternUploadButton(uploadButton.isSelected());
        config.setPatternUploadAuto(uploadAuto.isSelected());
        uploadAuto.active = uploadButton.isSelected();
    }

    @Nullable
    @Override
    protected PageAnchor getHelpTopic() {
        return HELP_PAGE;
    }
}
