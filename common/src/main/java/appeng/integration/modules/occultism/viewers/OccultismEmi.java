package appeng.integration.modules.occultism.viewers;

import java.util.List;

import com.klikli_dev.occultism.integration.emi.impl.OccultismEmiPlugin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiPlayerInventory;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.recipe.VanillaEmiRecipeCategories;
import dev.emi.emi.api.recipe.handler.EmiCraftContext;
import dev.emi.emi.api.recipe.handler.EmiRecipeHandler;
import dev.emi.emi.api.stack.Comparison;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;

import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.machine.SpiritMachineKind;
import appeng.integration.modules.occultism.summoner.SummonerMenu;

/**
 * Only call this with Occultism.
 */
public final class OccultismEmi {
    private OccultismEmi() {
    }

    public static void register(EmiRegistry registry) {
        for (var machine : OccultismContent.SPIRIT_MACHINES.values()) {
            registry.setDefaultComparison(machine.asItem(), Comparison.compareData(stack -> {
                var spirit = stack.getItemStack().get(OccultismContent.CAPTURED_SPIRIT);
                return spirit == null ? null : spirit.type();
            }));
        }

        var category = new Category();
        registry.addCategory(category);
        for (var chamber : OccultismContent.RITUAL_CHAMBERS.values()) {
            registry.addWorkstation(category, EmiStack.of(chamber));
        }
        var level = Minecraft.getInstance().level;
        if (level != null) {
            ChamberLevel.getAll(level).forEach(entry -> registry.addRecipe(new Recipe(category, entry)));
        }

        var chamber = EmiStack.of(OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.MARID));
        registry.addWorkstation(OccultismEmiPlugin.RITUAL_CATEGORY, chamber);
        registry.addWorkstation(OccultismEmiPlugin.SPIRIT_FIRE_CATEGORY, chamber);
        registry.addWorkstation(OccultismEmiPlugin.RITUAL_CATEGORY, EmiStack.of(OccultismContent.SUMMONER));
        addMachine(registry, SpiritMachineKind.MILL, OccultismEmiPlugin.CRUSHING_CATEGORY);
        addMachine(registry, SpiritMachineKind.FURNACE, VanillaEmiRecipeCategories.SMELTING,
                VanillaEmiRecipeCategories.BLASTING, VanillaEmiRecipeCategories.SMOKING,
                VanillaEmiRecipeCategories.CAMPFIRE_COOKING);
        addMachine(registry, SpiritMachineKind.CRYSTALLIZER, OccultismEmiPlugin.CRYSTALLIZE_CATEGORY);
        addMachine(registry, SpiritMachineKind.TRADER, OccultismEmiPlugin.TRADER_CATEGORY);

        registry.addRecipeHandler(SummonerMenu.TYPE, new SummonHandler());
    }

    private static void addMachine(EmiRegistry registry, SpiritMachineKind kind, EmiRecipeCategory... categories) {
        for (var category : categories) {
            registry.addWorkstation(category, EmiStack.of(OccultismContent.SPIRIT_MACHINES.get(kind)));
        }
    }

    private static class Category extends EmiRecipeCategory {
        Category() {
            super(ChamberLevel.ID, EmiStack.of(OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.MARID)));
        }

        @Override
        public Component getName() {
            return OccultismText.ViewerCategory.text();
        }
    }

    private record Recipe(EmiRecipeCategory category, ChamberLevel level) implements EmiRecipe {
        @Override
        public EmiRecipeCategory getCategory() {
            return category;
        }

        @Override
        public ResourceLocation getId() {
            return level.getId();
        }

        @Override
        public List<EmiIngredient> getInputs() {
            return level.getEntries().stream().filter(ChamberLevel.Entry::input)
                    .<EmiIngredient>map(entry -> EmiStack.of(entry.stack())).toList();
        }

        @Override
        public List<EmiStack> getOutputs() {
            return level.getEntries().stream().filter(entry -> !entry.input()).map(entry -> EmiStack.of(entry.stack()))
                    .toList();
        }

        // Teaches the chamber, and doesn't make the results
        @Override
        public boolean supportsRecipeTree() {
            return false;
        }

        @Override
        public int getDisplayWidth() {
            return ChamberLevel.WIDTH;
        }

        @Override
        public int getDisplayHeight() {
            return ChamberLevel.HEIGHT;
        }

        @Override
        public void addWidgets(WidgetHolder widgets) {
            widgets.addText(level.getTitle(Minecraft.getInstance().font), 0, 0, ChamberLevel.TITLE_COLOR, false);
            widgets.addText(level.getRequirement(), 0, 10, ChamberLevel.TEXT_COLOR, false);
            widgets.addText(level.getResultsLabel(), 0, level.getResultsLabelY(), ChamberLevel.TEXT_COLOR, false);
            for (var entry : level.getEntries()) {
                widgets.addSlot(EmiStack.of(entry.stack()), entry.x(), entry.y()).appendTooltip(entry.hint());
            }
        }
    }

    private static class SummonHandler implements EmiRecipeHandler<SummonerMenu> {
        @Override
        public EmiPlayerInventory getInventory(AbstractContainerScreen<SummonerMenu> screen) {
            return new EmiPlayerInventory(Minecraft.getInstance().player);
        }

        @Override
        public boolean supportsRecipe(EmiRecipe recipe) {
            return recipe.getCategory() == OccultismEmiPlugin.RITUAL_CATEGORY && recipe.getId() != null;
        }

        @Override
        public boolean alwaysDisplaySupport(EmiRecipe recipe) {
            return true;
        }

        @Override
        public boolean canCraft(EmiRecipe recipe, EmiCraftContext<SummonerMenu> context) {
            return SummonRequest.getProblem(context.getScreenHandler(), recipe.getId()) == null;
        }

        @Override
        public boolean craft(EmiRecipe recipe, EmiCraftContext<SummonerMenu> context) {
            if (!canCraft(recipe, context)) {
                return false;
            }
            Minecraft.getInstance().setScreen(context.getScreen());
            SummonRequest.send(context.getScreenHandler(), recipe.getId(), context.getAmount() > 1);
            return true;
        }

        @Override
        public List<ClientTooltipComponent> getTooltip(EmiRecipe recipe, EmiCraftContext<SummonerMenu> context) {
            var problem = SummonRequest.getProblem(context.getScreenHandler(), recipe.getId());
            return problem == null ? List.of()
                    : List.of(ClientTooltipComponent.create(problem.text().getVisualOrderText()));
        }
    }
}
