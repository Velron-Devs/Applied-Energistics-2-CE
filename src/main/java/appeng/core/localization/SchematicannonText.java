/*
 * Ported from Schematicannon Processing Pattern (https://github.com/Myitian/SchematicannonProcessingPattern)
 * by Myitian. Licensed under the MIT License, see META-INF/licenses/SchematicannonProcessingPattern.txt.
 */

package appeng.core.localization;


public enum SchematicannonText implements LocalizationEnum {
    TooManyMaterials("Too many materials for one pattern: %s (maximum %s)");

    private final String englishText;

    SchematicannonText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.schematicannon." + name();
    }
}
