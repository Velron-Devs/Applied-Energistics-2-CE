package appeng.integration.modules.occultism.viewers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.plugin.common.BuiltinPlugin;

import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.machine.SpiritMachineKind;

/**
 * Only call this with Occultism, which has no categories of its own in REI.
 */
public final class OccultismRei {
    private static final CategoryIdentifier<LevelDisplay> CHAMBER_LEVELS = CategoryIdentifier.of(ChamberLevel.ID);
    private static final int MARGIN = 5;

    private OccultismRei() {
    }

    public static void registerCategories(CategoryRegistry registry) {
        registry.add(new Category());
        for (var chamber : OccultismContent.RITUAL_CHAMBERS.values()) {
            registry.addWorkstations(CHAMBER_LEVELS, EntryStacks.of(chamber.stack()));
        }
        var furnace = EntryStacks.of(OccultismContent.SPIRIT_MACHINES.get(SpiritMachineKind.FURNACE).stack());
        registry.addWorkstations(BuiltinPlugin.SMELTING, furnace);
        registry.addWorkstations(BuiltinPlugin.BLASTING, furnace);
        registry.addWorkstations(BuiltinPlugin.SMOKING, furnace);
        registry.addWorkstations(BuiltinPlugin.CAMPFIRE, furnace);
    }

    public static void registerDisplays(DisplayRegistry registry) {
        var level = Minecraft.getInstance().level;
        if (level != null) {
            ChamberLevel.getAll(level).forEach(entry -> registry.add(new LevelDisplay(entry)));
        }
    }

    private record LevelDisplay(ChamberLevel level) implements Display {
        private List<EntryIngredient> getEntries(boolean input) {
            return level.getEntries().stream().filter(entry -> entry.input() == input)
                    .map(entry -> EntryIngredients.of(entry.stack())).toList();
        }

        @Override
        public List<EntryIngredient> getInputEntries() {
            return getEntries(true);
        }

        @Override
        public List<EntryIngredient> getOutputEntries() {
            return getEntries(false);
        }

        @Override
        public CategoryIdentifier<?> getCategoryIdentifier() {
            return CHAMBER_LEVELS;
        }

        @Override
        public Optional<ResourceLocation> getDisplayLocation() {
            return Optional.of(level.getId());
        }
    }

    private static class Category implements DisplayCategory<LevelDisplay> {
        @Override
        public CategoryIdentifier<? extends LevelDisplay> getCategoryIdentifier() {
            return CHAMBER_LEVELS;
        }

        @Override
        public Component getTitle() {
            return OccultismText.ViewerCategory.text();
        }

        @Override
        public Renderer getIcon() {
            return EntryStacks.of(OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.MARID).stack());
        }

        @Override
        public List<Widget> setupDisplay(LevelDisplay display, Rectangle bounds) {
            var level = display.level();
            var x = bounds.x + MARGIN;
            var y = bounds.y + MARGIN;
            var widgets = new ArrayList<Widget>();
            widgets.add(Widgets.createRecipeBase(bounds));
            widgets.add(Widgets.createLabel(new Point(x, y), level.getTitle(Minecraft.getInstance().font))
                    .leftAligned().noShadow().color(ChamberLevel.TITLE_COLOR | 0xFF000000));
            widgets.add(Widgets.createLabel(new Point(x, y + 10), level.getRequirement()).leftAligned().noShadow()
                    .color(ChamberLevel.TEXT_COLOR | 0xFF000000));
            widgets.add(Widgets.createLabel(new Point(x, y + level.getResultsLabelY()), level.getResultsLabel())
                    .leftAligned().noShadow().color(ChamberLevel.TEXT_COLOR | 0xFF000000));
            for (var entry : level.getEntries()) {
                var slot = Widgets.createSlot(new Point(x + entry.x() + 1, y + entry.y() + 1));
                widgets.add((entry.input() ? slot.markInput() : slot.markOutput()).entry(EntryStacks.of(entry.stack())
                        .tooltip(entry.hint())));
            }
            return widgets;
        }

        @Override
        public int getDisplayWidth(LevelDisplay display) {
            return ChamberLevel.WIDTH + 2 * MARGIN;
        }

        @Override
        public int getDisplayHeight() {
            return ChamberLevel.HEIGHT + 2 * MARGIN;
        }
    }
}
