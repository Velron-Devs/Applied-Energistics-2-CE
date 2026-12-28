package appeng.client.gui.me.common;

import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

import appeng.client.gui.AESubScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.AECheckbox;
import appeng.client.gui.widgets.TabButton;
import appeng.core.localization.GuiText;
import appeng.core.network.serverbound.WirelessTerminalActionPacket;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.integration.abstraction.ItemListMod;
import appeng.menu.SlotSemantics;
import appeng.menu.me.common.MEStorageMenu;
import appeng.menu.me.items.PatternEncodingTermMenu;
import appeng.wireless.WirelessFlag;

public class TerminalSettingsScreen<C extends MEStorageMenu> extends AESubScreen<C, MEStorageScreen<C>> {

    private final AECheckbox pinAutoCraftedItemsCheckbox;
    private final AECheckbox notifyForFinishedCraftingJobsCheckbox;
    private final AECheckbox clearGridOnCloseCheckbox;
    private final AECheckbox darkModeCheckbox;
    private final AECheckbox restockBlankPatternsCheckbox;
    private final AECheckbox returnPatternButtonCheckbox;
    private final AECheckbox feedingCheckbox;
    private final AECheckbox storageWarningsCheckbox;
    private final AECheckbox patternUploadButtonCheckbox;
    private final AECheckbox patternUploadAutoCheckbox;

    private final AECheckbox useInternalSearchRadio;
    private final AECheckbox useExternalSearchRadio;

    private final AECheckbox rememberCheckbox;
    private final AECheckbox autoFocusCheckbox;
    private final AECheckbox syncWithExternalCheckbox;
    private final AECheckbox clearExternalCheckbox;

    public TerminalSettingsScreen(MEStorageScreen<C> parent) {
        super(parent, "/screens/terminals/terminal_settings.json");

        addBackButton();

        Component externalSearchMod;
        boolean hasExternalSearch;
        if (ItemListMod.isEnabled()) {
            externalSearchMod = Component.literal(ItemListMod.getShortName());
            hasExternalSearch = true;
        } else {
            // User doesn't have either, so disable the buttons but show what *would* be possible
            externalSearchMod = Component.literal("REI/EMI");
            hasExternalSearch = false;
        }

        pinAutoCraftedItemsCheckbox = widgets.addCheckbox("pinAutoCraftedItemsCheckbox",
                GuiText.TerminalSettingsPinAutoCraftedItems.text(), this::save);
        notifyForFinishedCraftingJobsCheckbox = widgets.addCheckbox("notifyForFinishedCraftingJobsCheckbox",
                GuiText.TerminalSettingsNotifyForFinishedJobs.text(), this::save);
        clearGridOnCloseCheckbox = widgets.addCheckbox("clearGridOnCloseCheckbox",
                GuiText.TerminalSettingsClearGridOnClose.text(), this::save);

        darkModeCheckbox = widgets.addCheckbox("darkModeCheckbox", GuiText.TerminalSettingsDarkMode.text(),
                this::save);
        // Not offered without the dark mode textures
        darkModeCheckbox.visible = appeng.client.gui.style.Theme.isAvailable();

        restockBlankPatternsCheckbox = widgets.addCheckbox("restockBlankPatternsCheckbox",
                GuiText.TerminalSettingsRestockPatterns.text(), this::save);
        returnPatternButtonCheckbox = widgets.addCheckbox("returnPatternButtonCheckbox",
                GuiText.TerminalSettingsReturnPattern.text(), this::save);
        var patternTerminal = menu instanceof PatternEncodingTermMenu;
        restockBlankPatternsCheckbox.visible = patternTerminal;
        returnPatternButtonCheckbox.visible = patternTerminal;

        patternUploadButtonCheckbox = widgets.addCheckbox("patternUploadButtonCheckbox",
                appeng.core.localization.UploadText.SettingButton.text(), this::save);
        patternUploadAutoCheckbox = widgets.addCheckbox("patternUploadAutoCheckbox",
                appeng.core.localization.UploadText.SettingAutoUpload.text(), this::save);
        patternUploadButtonCheckbox.visible = patternTerminal;
        patternUploadAutoCheckbox.visible = patternTerminal;

        feedingCheckbox = widgets.addCheckbox("feedingCheckbox", GuiText.TerminalSettingsFeeding.text(),
                this::saveFeeding);
        feedingCheckbox.visible = menu.getHost() instanceof WirelessTerminalMenuHost<?>;

        storageWarningsCheckbox = widgets.addCheckbox("storageWarningsCheckbox",
                GuiText.TerminalSettingsStorageWarnings.text(), this::save);

        useInternalSearchRadio = widgets.addCheckbox("useInternalSearchRadio",
                GuiText.SearchSettingsUseInternalSearch.text(), this::switchToAeSearch);
        useInternalSearchRadio.setRadio(true);
        useExternalSearchRadio = widgets.addCheckbox("useExternalSearchRadio",
                GuiText.SearchSettingsUseExternalSearch.text(externalSearchMod), this::switchToExternalSearch);
        useExternalSearchRadio.setRadio(true);
        useExternalSearchRadio.active = hasExternalSearch;

        rememberCheckbox = widgets.addCheckbox("rememberCheckbox", GuiText.SearchSettingsRememberSearch.text(),
                this::save);
        autoFocusCheckbox = widgets.addCheckbox("autoFocusCheckbox", GuiText.SearchSettingsAutoFocus.text(),
                this::save);

        syncWithExternalCheckbox = widgets.addCheckbox("syncWithExternalCheckbox",
                GuiText.SearchSettingsSyncWithExternal.text(externalSearchMod), this::save);
        clearExternalCheckbox = widgets.addCheckbox("clearExternalCheckbox",
                GuiText.SearchSettingsClearExternal.text(externalSearchMod), this::save);

        updateState();
    }

    @Override
    protected void init() {
        super.init();

        // The screen JSON includes the toolbox, but we don't actually have a need for it here
        setSlotsHidden(SlotSemantics.TOOLBOX, true);
    }

    private void switchToAeSearch() {
        useInternalSearchRadio.setSelected(true);
        useExternalSearchRadio.setSelected(false);
        save();
    }

    private void switchToExternalSearch() {
        useInternalSearchRadio.setSelected(false);
        useExternalSearchRadio.setSelected(true);
        save();
    }

    private void addBackButton() {
        var label = menu.getHost().getMainMenuIcon().getHoverName();
        TabButton button = new TabButton(Icon.BACK, label, btn -> returnToParent());
        widgets.add("back", button);
    }

    private void updateState() {
        pinAutoCraftedItemsCheckbox.setSelected(config.isPinAutoCraftedItems());
        notifyForFinishedCraftingJobsCheckbox.setSelected(config.isNotifyForFinishedCraftingJobs());
        clearGridOnCloseCheckbox.setSelected(config.isClearGridOnClose());
        darkModeCheckbox.setSelected(config.isDarkMode());
        restockBlankPatternsCheckbox.setSelected(config.isRestockBlankPatterns());
        returnPatternButtonCheckbox.setSelected(config.isReturnPatternButton());
        patternUploadButtonCheckbox.setSelected(config.isPatternUploadButton());
        patternUploadAutoCheckbox.setSelected(config.isPatternUploadAuto());
        if (menu.getHost() instanceof WirelessTerminalMenuHost<?> wireless) {
            feedingCheckbox.setSelected(WirelessFlag.FEEDING.get(wireless.getItemStack()));
        }

        storageWarningsCheckbox.setSelected(config.isStorageWarnings());

        useInternalSearchRadio.setSelected(!config.isUseExternalSearch());
        useExternalSearchRadio.setSelected(config.isUseExternalSearch());
        rememberCheckbox.setSelected(config.isRememberLastSearch());
        autoFocusCheckbox.setSelected(config.isAutoFocusSearch());
        syncWithExternalCheckbox.setSelected(config.isSyncWithExternalSearch());
        clearExternalCheckbox.setSelected(config.isClearExternalSearchOnOpen());

        rememberCheckbox.visible = useInternalSearchRadio.isSelected();
        autoFocusCheckbox.visible = useInternalSearchRadio.isSelected();
        syncWithExternalCheckbox.visible = useInternalSearchRadio.isSelected();

        clearExternalCheckbox.visible = useExternalSearchRadio.isSelected();
    }

    private void saveFeeding() {
        // Stored on the terminal, since the card also works while the terminal is closed
        var enabled = feedingCheckbox.isSelected();
        if (menu.getHost() instanceof WirelessTerminalMenuHost<?> wireless) {
            WirelessFlag.FEEDING.set(wireless.getItemStack(), enabled);
        }
        PacketDistributor.sendToServer(new WirelessTerminalActionPacket(WirelessTerminalActionPacket.Action.SET_FLAG,
                WirelessFlag.FEEDING.ordinal(), enabled ? 1 : 0));
    }

    private void save() {
        config.setUseExternalSearch(useExternalSearchRadio.isSelected());
        config.setRememberLastSearch(rememberCheckbox.isSelected());
        config.setAutoFocusSearch(autoFocusCheckbox.isSelected());
        config.setSyncWithExternalSearch(syncWithExternalCheckbox.isSelected());
        config.setClearExternalSearchOnOpen(clearExternalCheckbox.isSelected());
        config.setPinAutoCraftedItems(pinAutoCraftedItemsCheckbox.isSelected());
        config.setNotifyForFinishedCraftingJobs(notifyForFinishedCraftingJobsCheckbox.isSelected());
        config.setClearGridOnClose(clearGridOnCloseCheckbox.isSelected());
        config.setDarkMode(darkModeCheckbox.isSelected());
        config.setRestockBlankPatterns(restockBlankPatternsCheckbox.isSelected());
        config.setReturnPatternButton(returnPatternButtonCheckbox.isSelected());
        config.setPatternUploadButton(patternUploadButtonCheckbox.isSelected());
        config.setPatternUploadAuto(patternUploadAutoCheckbox.isSelected());
        config.setStorageWarnings(storageWarningsCheckbox.isSelected());

        updateState();
    }
}
