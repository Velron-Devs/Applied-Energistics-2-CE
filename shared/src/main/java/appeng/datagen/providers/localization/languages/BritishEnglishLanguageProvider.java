package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class BritishEnglishLanguageProvider extends OrderedLanguageProvider {
    public BritishEnglishLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "en_gb", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Cables
        add("item.ae2.gray_glass_cable", "Grey ME Glass Cable");
        add("item.ae2.light_gray_glass_cable", "Light Grey ME Glass Cable");

        add("item.ae2.gray_covered_cable", "Grey ME Covered Cable");
        add("item.ae2.light_gray_covered_cable", "Light Grey ME Covered Cable");

        add("item.ae2.gray_smart_cable", "Grey ME Smart Cable");
        add("item.ae2.light_gray_smart_cable", "Light Grey ME Smart Cable");

        add("item.ae2.gray_covered_dense_cable", "Grey ME Dense Covered Cable");
        add("item.ae2.light_gray_covered_dense_cable", "Light Grey ME Dense Covered Cable");

        add("item.ae2.gray_smart_dense_cable", "Grey ME Dense Smart Cable");
        add("item.ae2.light_gray_smart_dense_cable", "Light Grey ME Dense Smart Cable");

        // Tools
        add("item.ae2.color_applicator", "Colour Applicator");

        // Paint balls
        add("item.ae2.gray_paint_ball", "Grey Paint Ball");
        add("item.ae2.light_gray_paint_ball", "Light Grey Paint Ball");

        add("item.ae2.gray_lumen_paint_ball", "Grey Lumen Paint Ball");
        add("item.ae2.light_gray_lumen_paint_ball", "Light Grey Lumen Paint Ball");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Gray", "Grey");
        add("gui.ae2.LightGray", "Light Grey");

        // GUI: terminals
        add("gui.tooltips.ae2.TerminalStyle_Small", "Small Centred Terminal");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Medium Centred Terminal");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Tall Centred Terminal");

        // Item tooltips and recipe hints
        add("gui.ae2.inWorldCraftingPresses",
                "Crafting Presses are obtained by breaking a Mysterious Cube. Mysterious Cubes are in the centre of meteorites which can be found in around the world. They can be located by using a meteorite compass.");

        // Advancements
        add("achievement.ae2.Compass", "Meteorite Hunter");
        add("achievement.ae2.Compass.desc", "Craft a Meteorite Compass");
        add("achievement.ae2.Charger", "It's Chargin' Time !");
        add("achievement.ae2.Charger.desc", "Craft a Charger");
        add("achievement.ae2.ChargedQuartz", "Shocking");
        add("achievement.ae2.ChargedQuartz.desc", "Charge Quartz with a Charger");

        add("achievement.ae2.Controller", "Networking Switchboard");
        add("achievement.ae2.NetworkTool", "Network Diagnostics");
    }
}
