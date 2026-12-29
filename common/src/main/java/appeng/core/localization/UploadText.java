/*
 * Ported from AE2 Auto Pattern Upload (https://github.com/GaLicn/AE2-Auto-Pattern-Upload) by GaLi.
 * Licensed under the GNU Lesser General Public License v3.0 or later, see
 * META-INF/licenses/AE2AutoPatternUpload.txt.
 */

package appeng.core.localization;

/**
 * Texts of uploading patterns to a pattern provider.
 */
public enum UploadText implements LocalizationEnum {
    UploadButton("Upload pattern to provider"),
    SettingButton("Button to upload patterns to a provider"),
    SettingAutoUpload("Upload automatically to the only match"),
    ProviderTitle("Choose pattern provider"),
    Search("Search provider"),
    NoProviders("No available providers"),
    NoMatch("No provider matches the search"),
    BackTooltip("Return to the pattern encoding terminal"),
    AutoUpload("Auto upload: %s"),
    AutoUploadTooltip("Upload automatically when exactly one provider matches the recipe"),
    On("On"),
    Off("Off"),
    MappingValue("Provider search term"),
    MappingAdd("Add mapping"),
    MappingManagement("Mappings"),
    MappingTitle("Recipe Type Mappings"),
    MappingFilter("Filter"),
    MappingKey("Recipe type ID / alias"),
    MappingSave("Save"),
    MappingNew("New"),
    MappingDelete("Delete"),
    MappingReload("Reload"),
    MappingPage("Page %s/%s, %s entries"),
    MappingRequired("Recipe type and search term are required"),
    MappingSaved("Mapping saved"),
    MappingSaveFailed("Failed to save mapping"),
    MappingDeleted("Mapping deleted"),
    MappingDeleteFailed("Failed to delete mapping"),
    MappingReloaded("Mappings reloaded"),
    Uploaded("Pattern uploaded to: %s"),
    UploadFailed("Could not upload the pattern to the pattern provider");

    private final String englishText;

    UploadText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.upload." + name();
    }
}
