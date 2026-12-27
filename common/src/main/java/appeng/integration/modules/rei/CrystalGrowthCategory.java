package appeng.integration.modules.rei;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.network.chat.Component;

import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.api.common.util.EntryStacks;

import appeng.core.definitions.AEBlocks;
import appeng.integration.modules.emi.EmiText;

public class CrystalGrowthCategory implements DisplayCategory<CrystalGrowthDisplay> {
    @Override
    public CategoryIdentifier<? extends CrystalGrowthDisplay> getCategoryIdentifier() {
        return CrystalGrowthDisplay.ID;
    }

    @Override
    public Component getTitle() {
        return EmiText.CATEGORY_CRYSTAL_GROWTH.text();
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(AEBlocks.CRYSTAL_GROWTH_CHAMBER.stack());
    }

    @Override
    public List<Widget> setupDisplay(CrystalGrowthDisplay display, Rectangle bounds) {
        var widgets = new ArrayList<Widget>();
        int x = bounds.x + 6;
        int y = bounds.y + 6;
        widgets.add(Widgets.wrapRenderer(bounds, new BackgroundRenderer(getDisplayWidth(display), getDisplayHeight())));

        var stages = display.getStages();
        for (int i = 0; i < stages.size(); i++) {
            widgets.add(Widgets.createSlot(new Point(x + i * 18, y)).markInput().entries(stages.get(i)));
        }

        var recipe = display.holder().value();
        recipe.base().ifPresent(item -> widgets.add(Widgets.createSlot(new Point(x, y + 23)).markInput()
                .entries(EntryIngredients.of(item))));
        recipe.catalyst().ifPresent(item -> widgets.add(Widgets.createSlot(new Point(x + 18, y + 23)).markInput()
                .entries(EntryIngredients.of(item))));

        widgets.add(Widgets.createArrow(new Point(x + 76, y)));
        widgets.add(Widgets.createSlot(new Point(x + 106, y)).markOutput()
                .entry(EntryStacks.of(recipe.getResultItem())));
        return widgets;
    }

    @Override
    public int getDisplayWidth(CrystalGrowthDisplay display) {
        return 134;
    }

    @Override
    public int getDisplayHeight() {
        return 52;
    }
}
