package appeng.integration.modules.emi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeType;

import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiInitRegistry;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiCraftingRecipe;
import dev.emi.emi.api.recipe.EmiInfoRecipe;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.VanillaEmiRecipeCategories;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;

import appeng.api.features.P2PTunnelAttunementInternal;
import appeng.api.integrations.emi.EmiStackConverters;
import appeng.api.upgrades.Upgrades;
import appeng.core.AEConfig;
import appeng.core.AppEng;
import appeng.core.FacadeCreativeTab;
import appeng.core.MachinesConfig;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.ItemDefinition;
import appeng.core.definitions.machines.MachinesModule;
import appeng.core.localization.GuiText;
import appeng.core.localization.ItemModText;
import appeng.core.localization.LocalizationEnum;
import appeng.integration.abstraction.ItemListMod;
import appeng.integration.modules.itemlists.ItemPredicates;
import appeng.integration.modules.occultism.OccultismCompat;
import appeng.integration.modules.occultism.viewers.OccultismEmi;
import appeng.menu.me.items.CraftingTermMenu;
import appeng.menu.me.items.PatternEncodingTermMenu;
import appeng.menu.me.items.WirelessCraftingTermMenu;
import appeng.menu.me.wireless.WirelessPatternEncodingTermMenu;
import appeng.recipes.AERecipeTypes;
import appeng.recipes.condenser.CondenserRecipes;
import appeng.recipes.game.StorageCellUpgradeRecipe;
import appeng.resourcecells.ResourceIngredients;
import appeng.resourcecells.SimpleKeyType;

@EmiEntrypoint
public class AppEngEmiPlugin implements EmiPlugin {
    static final ResourceLocation TEXTURE = AppEng.makeId("textures/guis/jei.png");

    @Override
    public void initialize(EmiInitRegistry registry) {
        registry.addIngredientSerializer(ResourceEmiStack.class, new ResourceEmiStack.Serializer());
    }

    @Override
    public void register(EmiRegistry registry) {

        ItemListMod.setAdapter(new EmiItemListModAdapter());

        EmiStackConverters.register(new EmiItemStackConverter());
        EmiStackConverters.register(new EmiFluidStackConverter());
        EmiStackConverters.register(new ResourceEmiStack.Converter());
        for (var key : ResourceIngredients.getAll()) {
            registry.addEmiStack(new ResourceEmiStack(key, SimpleKeyType.clickAmount(key)));
        }

        // Screen handling
        registry.addGenericExclusionArea(new EmiAeBaseScreenExclusionZones());
        registry.addGenericStackProvider(new EmiAeBaseScreenStackProvider());
        registry.addGenericDragDropHandler(new EmiAeBaseScreenDragDropHandler());

        // Additional Workstations
        registerWorkstations(registry);

        // Descriptions
        registerDescriptions(registry);

        // Recipe transfer
        registry.addRecipeHandler(PatternEncodingTermMenu.TYPE,
                new EmiEncodePatternHandler<>(PatternEncodingTermMenu.class));
        registry.addRecipeHandler(CraftingTermMenu.TYPE, new EmiUseCraftingRecipeHandler<>(CraftingTermMenu.class));
        registry.addRecipeHandler(WirelessPatternEncodingTermMenu.TYPE,
                new EmiEncodePatternHandler<>(WirelessPatternEncodingTermMenu.class));
        registry.addRecipeHandler(WirelessCraftingTermMenu.TYPE,
                new EmiUseCraftingRecipeHandler<>(WirelessCraftingTermMenu.class));

        // Inscriber
        registry.addCategory(EmiInscriberRecipe.CATEGORY);
        for (var inscriber : List.of(AEBlocks.INSCRIBER, AEBlocks.INSCRIBER_X8, AEBlocks.INSCRIBER_X64,
                AEBlocks.ADVANCED_INSCRIBER, AEBlocks.ADVANCED_INSCRIBER_X8, AEBlocks.ADVANCED_INSCRIBER_X64)) {
            registry.addWorkstation(EmiInscriberRecipe.CATEGORY, EmiStack.of(inscriber));
        }
        if (MachinesConfig.enabled()) {
            registry.addWorkstation(VanillaEmiRecipeCategories.BREWING, EmiStack.of(MachinesModule.BREWING_MACHINE));
        }
        adaptRecipeType(registry, AERecipeTypes.INSCRIBER, EmiInscriberRecipe::new);

        // Charger
        registry.addCategory(EmiChargerRecipe.CATEGORY);
        registry.addWorkstation(EmiChargerRecipe.CATEGORY, EmiStack.of(AEBlocks.CHARGER));
        registry.addWorkstation(EmiChargerRecipe.CATEGORY, EmiStack.of(AEBlocks.CRANK));
        adaptRecipeType(registry, AERecipeTypes.CHARGER, EmiChargerRecipe::new);

        // Crystal growth
        registry.addCategory(EmiCrystalGrowthRecipe.CATEGORY);
        registry.addWorkstation(EmiCrystalGrowthRecipe.CATEGORY, EmiStack.of(AEBlocks.CRYSTAL_GROWTH_CHAMBER));
        for (var chamber : appeng.core.definitions.tiers.ExtraTiers.GROWTH_CHAMBERS.values()) {
            registry.addWorkstation(EmiCrystalGrowthRecipe.CATEGORY, EmiStack.of(chamber));
        }
        adaptRecipeType(registry, AERecipeTypes.CRYSTAL_GROWTH, EmiCrystalGrowthRecipe::new);

        // Special upgrade recipes
        adaptSpecialRecipes(registry, StorageCellUpgradeRecipe.class, this::convertStorageCellUpgradeRecipe);

        // P2P attunement
        registry.addCategory(EmiP2PAttunementRecipe.CATEGORY);
        registry.addDeferredRecipes(this::registerP2PAttunements);

        // Condenser
        registry.addCategory(EmiCondenserRecipe.CATEGORY);
        registry.addWorkstation(EmiCondenserRecipe.CATEGORY, EmiStack.of(AEBlocks.CONDENSER));
        for (var condenser : appeng.core.definitions.tiers.ExtraTiers.CONDENSERS.values()) {
            registry.addWorkstation(EmiCondenserRecipe.CATEGORY, EmiStack.of(condenser));
        }
        CondenserRecipes.list(registry.getRecipeManager())
                .forEach(holder -> registry.addRecipe(new EmiCondenserRecipe(holder)));

        // Entropy Manipulator
        registry.addCategory(EmiEntropyRecipe.CATEGORY);
        registry.addWorkstation(EmiEntropyRecipe.CATEGORY, EmiStack.of(AEItems.ENTROPY_MANIPULATOR));
        adaptRecipeType(registry, AERecipeTypes.ENTROPY, EmiEntropyRecipe::new);

        // In-World Transformation
        registry.addCategory(EmiTransformRecipe.CATEGORY);
        adaptRecipeType(registry, AERecipeTypes.TRANSFORM, EmiTransformRecipe::new);

        if (OccultismCompat.isActive()) {
            OccultismEmi.register(registry);
        }

        // Facades
        if (AEConfig.instance().isEnableFacadeRecipesInRecipeViewer()) {
            registry.addDeferredRecipes(this::registerFacades);
        }

        // Simple item upgrades
        for (var entry : Upgrades.getUpgradableItems().entrySet()) {
            for (var upgrade : entry.getValue()) {
                registry.addRecipe(new EmiAddItemUpgradeRecipe(entry.getKey(), upgrade));
            }
        }

        // Remove items
        registry.removeEmiStacks(emiStack -> {
            var stack = emiStack.getItemStack();
            return !stack.isEmpty() && ItemPredicates.shouldBeHidden(stack);
        });
    }

    private EmiRecipe convertStorageCellUpgradeRecipe(RecipeHolder<StorageCellUpgradeRecipe> holder) {
        var recipe = holder.value();
        var cellStack = EmiStack.of(recipe.getInputCell());
        cellStack.setRemainder(EmiStack.of(recipe.getResultComponent()));
        var inputs = new ArrayList<EmiIngredient>(List.of(cellStack, EmiStack.of(recipe.getInputComponent())));
        recipe.getInputHousing().ifPresent(housing -> {
            var housingStack = EmiStack.of(housing);
            recipe.getResultHousing().ifPresent(result -> housingStack.setRemainder(EmiStack.of(result)));
            inputs.add(housingStack);
        });
        return new EmiCraftingRecipe(
                inputs,
                EmiStack.of(recipe.getResultCell()),
                holder.id(),
                true) {
            @Override
            public boolean supportsRecipeTree() {
                return false; // Since this is an upgrade recipe, do not show on tree
            }
        };
    }

    private void registerWorkstations(EmiRegistry registry) {
        ItemStack craftingTerminal = AEParts.CRAFTING_TERMINAL.stack();
        registry.addWorkstation(VanillaEmiRecipeCategories.CRAFTING, EmiStack.of(craftingTerminal));

        ItemStack wirelessCraftingTerminal = AEItems.WIRELESS_CRAFTING_TERMINAL.stack();
        registry.addWorkstation(VanillaEmiRecipeCategories.CRAFTING, EmiStack.of(wirelessCraftingTerminal));
    }

    private void registerDescriptions(EmiRegistry registry) {

        addDescription(registry, AEItems.CERTUS_QUARTZ_CRYSTAL, GuiText.CertusQuartzObtain);
        addDescription(registry, appeng.core.definitions.spawner.SpawnerModule.EXPERIENCE_CRYSTAL,
                appeng.core.localization.SpawnerText.CrystalInfo);

        if (AEConfig.instance().isSpawnPressesInMeteoritesEnabled()) {
            addDescription(registry, AEItems.LOGIC_PROCESSOR_PRESS, GuiText.inWorldCraftingPresses);
            addDescription(registry, AEItems.CALCULATION_PROCESSOR_PRESS,
                    GuiText.inWorldCraftingPresses);
            addDescription(registry, AEItems.ENGINEERING_PROCESSOR_PRESS,
                    GuiText.inWorldCraftingPresses);
            addDescription(registry, AEItems.SILICON_PRESS, GuiText.inWorldCraftingPresses);
        }

        addDescription(registry, AEBlocks.CRANK.item(), ItemModText.CRANK_DESCRIPTION);

    }

    private void addDescription(EmiRegistry registry, ItemDefinition<?> item, LocalizationEnum... lines) {

        var info = new EmiInfoRecipe(
                List.of(EmiStack.of(item)),
                Arrays.stream(lines).<Component>map(LocalizationEnum::text).toList(),
                null);
        registry.addRecipe(info);

    }

    private static <C extends RecipeInput, T extends Recipe<C>> void adaptRecipeType(EmiRegistry registry,
            RecipeType<T> recipeType,
            Function<RecipeHolder<T>, ? extends EmiRecipe> adapter) {
        registry.getRecipeManager().getAllRecipesFor(recipeType)
                .stream()
                .map(adapter)
                .forEach(registry::addRecipe);
    }

    private static <T extends Recipe<?>> void adaptSpecialRecipes(EmiRegistry registry,
            Class<T> recipeClass,
            Function<RecipeHolder<T>, ? extends EmiRecipe> adapter) {
        registry.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING)
                .stream()
                .filter(r -> recipeClass.isInstance(r.value()))
                .map(r -> adapter.apply(new RecipeHolder<>(r.id(), recipeClass.cast(r.value()))))
                .forEach(registry::addRecipe);
    }

    private void registerP2PAttunements(Consumer<EmiRecipe> recipeConsumer) {

        var all = EmiApi.getIndexStacks();
        for (var entry : P2PTunnelAttunementInternal.getApiTunnels()) {
            var inputs = all.stream().filter(stack -> entry.stackPredicate().test(stack.getItemStack()))
                    .toList();
            if (inputs.isEmpty()) {
                continue;
            }
            recipeConsumer.accept(
                    new EmiP2PAttunementRecipe(
                            EmiIngredient.of(inputs),
                            EmiStack.of(entry.tunnelType()),
                            ItemModText.P2P_API_ATTUNEMENT.text().append("\n").append(entry.description())));
        }

        for (var entry : P2PTunnelAttunementInternal.getTagTunnels().entrySet()) {
            var ingredient = EmiIngredient.of(entry.getKey());
            if (ingredient.isEmpty()) {
                continue;
            }
            recipeConsumer.accept(
                    new EmiP2PAttunementRecipe(
                            ingredient,
                            EmiStack.of(entry.getValue()),
                            ItemModText.P2P_TAG_ATTUNEMENT.text()));
        }
    }

    private void registerFacades(Consumer<EmiRecipe> recipeConsumer) {
        var generator = new EmiFacadeGenerator();
        for (var facade : FacadeCreativeTab.getDisplayItems()) {
            generator.getRecipeFor(facade).ifPresent(recipeConsumer);
        }
    }
}
