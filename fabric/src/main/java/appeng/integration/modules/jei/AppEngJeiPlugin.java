package appeng.integration.modules.jei;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeManager;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IModIngredientRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;

import appeng.api.features.P2PTunnelAttunementInternal;
import appeng.api.ids.AEComponents;
import appeng.api.integrations.jei.IngredientConverters;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.implementations.InscriberScreen;
import appeng.core.AEConfig;
import appeng.core.AppEng;
import appeng.core.MachinesConfig;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.machines.MachinesModule;
import appeng.core.localization.GuiText;
import appeng.core.localization.ItemModText;
import appeng.core.localization.LocalizationEnum;
import appeng.integration.abstraction.ItemListMod;
import appeng.integration.modules.itemlists.CompatLayerHelper;
import appeng.integration.modules.itemlists.ItemPredicates;
import appeng.integration.modules.jei.transfer.EncodePatternTransferHandler;
import appeng.integration.modules.jei.transfer.JeiRecipeCategories;
import appeng.integration.modules.jei.transfer.UseCraftingRecipeTransferHandler;
import appeng.integration.modules.mekanism.ChemicalJeiConverter;
import appeng.integration.modules.mekanism.MekanismSupport;
import appeng.integration.modules.occultism.OccultismCompat;
import appeng.integration.modules.occultism.viewers.OccultismJei;
import appeng.integration.modules.sophisticated.recipeviewers.SophisticatedJei;
import appeng.menu.me.items.CraftingTermMenu;
import appeng.menu.me.items.PatternEncodingTermMenu;
import appeng.menu.me.items.WirelessCraftingTermMenu;
import appeng.menu.me.wireless.WirelessPatternEncodingTermMenu;
import appeng.platform.LoaderInfo;
import appeng.recipes.AERecipeTypes;
import appeng.recipes.condenser.CondenserRecipes;

@JeiPlugin
public class AppEngJeiPlugin implements IModPlugin {
    private static final ResourceLocation UID = AppEng.makeId("core");

    public AppEngJeiPlugin() {
        IngredientConverters.register(new ItemIngredientConverter());
        IngredientConverters.register(new FluidIngredientConverter());
        IngredientConverters.register(new ResourceIngredient());
        if (MekanismSupport.isModLoaded()) {
            ChemicalJeiConverter.register();
        }
    }

    @Override
    public ResourceLocation getPluginUid() {
        return UID;
    }

    @Override
    public void registerIngredients(IModIngredientRegistration registration) {
        ResourceIngredient.register(registration);
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        registration.registerSubtypeInterpreter(AEItems.FACADE.asItem(), new ISubtypeInterpreter<ItemStack>() {
            @Override
            public Object getSubtypeData(ItemStack ingredient, UidContext context) {
                return ingredient.get(AEComponents.FACADE_ITEM);
            }

            @SuppressWarnings("removal")
            @Override
            public String getLegacyStringSubtypeInfo(ItemStack ingredient, UidContext context) {
                var data = ingredient.get(AEComponents.FACADE_ITEM);
                return data != null ? data.toString() : "";
            }
        });
        if (OccultismCompat.isActive()) {
            OccultismJei.registerSubtypes(registration);
        }
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        var helper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new TransformCategory(helper),
                new CondenserCategory(helper),
                new InscriberCategory(helper),
                new AttunementCategory(helper),
                new ChargerCategory(helper),
                new CrystalGrowthCategory(helper),
                new EntropyCategory(helper));
        if (OccultismCompat.isActive()) {
            OccultismJei.registerCategories(registration);
        }
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        var level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        var recipeManager = level.getRecipeManager();

        registration.addRecipes(InscriberCategory.TYPE, getRecipes(recipeManager, AERecipeTypes.INSCRIBER));
        registration.addRecipes(ChargerCategory.TYPE, getRecipes(recipeManager, AERecipeTypes.CHARGER));
        registration.addRecipes(CrystalGrowthCategory.TYPE, getRecipes(recipeManager, AERecipeTypes.CRYSTAL_GROWTH));
        registration.addRecipes(TransformCategory.TYPE, getRecipes(recipeManager, AERecipeTypes.TRANSFORM));
        registration.addRecipes(EntropyCategory.TYPE, getRecipes(recipeManager, AERecipeTypes.ENTROPY));
        registration.addRecipes(CondenserCategory.TYPE, CondenserRecipes.list(recipeManager));
        registration.addRecipes(AttunementCategory.TYPE, getAttunements(registration));

        registration.addRecipes(RecipeTypes.CRAFTING, ExtraCraftingRecipes.storageCellUpgrades(recipeManager));
        registration.addRecipes(RecipeTypes.CRAFTING, ExtraCraftingRecipes.itemUpgrades());
        registration.addRecipes(RecipeTypes.CRAFTING, ExtraCraftingRecipes.universalTerminals());
        registration.addRecipes(RecipeTypes.CRAFTING, ExtraCraftingRecipes.skyStoneConversions());
        if (AEConfig.instance().isEnableFacadeRecipesInRecipeViewer()) {
            registration.addRecipes(RecipeTypes.CRAFTING, ExtraCraftingRecipes.facades());
        }

        registerDescriptions(registration);
        if (OccultismCompat.isActive()) {
            OccultismJei.registerRecipes(registration);
        }
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(AEParts.CRAFTING_TERMINAL.stack(), RecipeTypes.CRAFTING);
        registration.addRecipeCatalyst(AEItems.WIRELESS_CRAFTING_TERMINAL.stack(), RecipeTypes.CRAFTING);
        registration.addRecipeCatalyst(AEItems.WIRELESS_UNIVERSAL_TERMINAL.stack(), RecipeTypes.CRAFTING);
        for (var inscriber : List.of(AEBlocks.INSCRIBER, AEBlocks.INSCRIBER_X8, AEBlocks.INSCRIBER_X64,
                AEBlocks.ADVANCED_INSCRIBER, AEBlocks.ADVANCED_INSCRIBER_X8, AEBlocks.ADVANCED_INSCRIBER_X64)) {
            registration.addRecipeCatalyst(inscriber.stack(), InscriberCategory.TYPE);
        }
        if (MachinesConfig.enabled()) {
            registration.addRecipeCatalyst(MachinesModule.BREWING_MACHINE.stack(), RecipeTypes.BREWING);
        }
        registration.addRecipeCatalyst(AEBlocks.CHARGER.stack(), ChargerCategory.TYPE);
        registration.addRecipeCatalyst(AEBlocks.CRYSTAL_GROWTH_CHAMBER.stack(), CrystalGrowthCategory.TYPE);
        for (var chamber : appeng.core.definitions.tiers.ExtraTiers.GROWTH_CHAMBERS.values()) {
            registration.addRecipeCatalyst(chamber.stack(), CrystalGrowthCategory.TYPE);
        }
        registration.addRecipeCatalyst(AEBlocks.CRANK.stack(), ChargerCategory.TYPE);
        registration.addRecipeCatalyst(AEBlocks.CONDENSER.stack(), CondenserCategory.TYPE);
        for (var condenser : appeng.core.definitions.tiers.ExtraTiers.CONDENSERS.values()) {
            registration.addRecipeCatalyst(condenser.stack(), CondenserCategory.TYPE);
        }
        registration.addRecipeCatalyst(AEItems.ENTROPY_MANIPULATOR.stack(), EntropyCategory.TYPE);
        if (OccultismCompat.isActive()) {
            OccultismJei.registerCatalysts(registration);
        }
    }

    @Override
    public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
        var helper = registration.getTransferHelper();
        registration.addRecipeTransferHandler(
                new UseCraftingRecipeTransferHandler<>(CraftingTermMenu.class, CraftingTermMenu.TYPE, helper),
                RecipeTypes.CRAFTING);
        registration.addRecipeTransferHandler(
                new UseCraftingRecipeTransferHandler<>(WirelessCraftingTermMenu.class, WirelessCraftingTermMenu.TYPE,
                        helper),
                RecipeTypes.CRAFTING);
        if (LoaderInfo.isModLoaded("sophisticatedcore")) {
            SophisticatedJei.registerTransfer(registration);
        }
        if (OccultismCompat.isActive()) {
            OccultismJei.registerTransfer(registration);
        }
        registration.addUniversalRecipeTransferHandler(new EncodePatternTransferHandler<>(
                PatternEncodingTermMenu.class, PatternEncodingTermMenu.TYPE, registration.getJeiHelpers()));
        registration.addUniversalRecipeTransferHandler(new EncodePatternTransferHandler<>(
                WirelessPatternEncodingTermMenu.class, WirelessPatternEncodingTermMenu.TYPE,
                registration.getJeiHelpers()));
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addGenericGuiContainerHandler((Class) AEBaseScreen.class, new AeGuiContainerHandler());
        registration.addGhostIngredientHandler(AEBaseScreen.class, new AeGhostIngredientHandler());
        registration.addRecipeClickArea(InscriberScreen.class, 82, 39, 26, 16, InscriberCategory.TYPE);
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        JeiRecipeCategories.setRuntime(jeiRuntime);
        // If EMI or REI are installed, their adapters take precedence
        var modList = FabricLoader.getInstance();
        if (!modList.isModLoaded("emi")
                && (CompatLayerHelper.IS_LOADED || !modList.isModLoaded("roughlyenoughitems"))) {
            ItemListMod.setAdapter(new JeiItemListModAdapter(jeiRuntime));
        }

        var ingredientManager = jeiRuntime.getIngredientManager();
        var hidden = ingredientManager.getAllItemStacks()
                .stream()
                .filter(ItemPredicates::shouldBeHidden)
                .toList();
        if (!hidden.isEmpty()) {
            ingredientManager.removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, hidden);
        }
    }

    private static <C extends RecipeInput, T extends Recipe<C>> List<RecipeHolder<T>> getRecipes(
            RecipeManager recipeManager, net.minecraft.world.item.crafting.RecipeType<T> type) {
        return List.copyOf(recipeManager.getAllRecipesFor(type));
    }

    private static List<AttunementRecipe> getAttunements(IRecipeRegistration registration) {
        var result = new ArrayList<AttunementRecipe>();
        var allStacks = registration.getIngredientManager().getAllItemStacks();

        for (var entry : P2PTunnelAttunementInternal.getApiTunnels()) {
            var inputs = allStacks.stream().filter(entry.stackPredicate()).toList();
            if (!inputs.isEmpty()) {
                result.add(new AttunementRecipe(inputs, new ItemStack(entry.tunnelType()),
                        ItemModText.P2P_API_ATTUNEMENT.text().append("\n").append(entry.description())));
            }
        }

        for (var entry : P2PTunnelAttunementInternal.getTagTunnels().entrySet()) {
            var inputs = allStacks.stream().filter(stack -> stack.is(entry.getKey())).toList();
            if (!inputs.isEmpty()) {
                result.add(new AttunementRecipe(inputs, new ItemStack(entry.getValue()),
                        ItemModText.P2P_TAG_ATTUNEMENT.text()));
            }
        }

        return result;
    }

    private static void registerDescriptions(IRecipeRegistration registration) {
        addDescription(registration, AEItems.CERTUS_QUARTZ_CRYSTAL.stack(), GuiText.CertusQuartzObtain);
        addDescription(registration, appeng.core.definitions.spawner.SpawnerModule.EXPERIENCE_CRYSTAL.stack(),
                appeng.core.localization.SpawnerText.CrystalInfo);

        if (AEConfig.instance().isSpawnPressesInMeteoritesEnabled()) {
            addDescription(registration, AEItems.LOGIC_PROCESSOR_PRESS.stack(), GuiText.inWorldCraftingPresses);
            addDescription(registration, AEItems.CALCULATION_PROCESSOR_PRESS.stack(),
                    GuiText.inWorldCraftingPresses);
            addDescription(registration, AEItems.ENGINEERING_PROCESSOR_PRESS.stack(),
                    GuiText.inWorldCraftingPresses);
            addDescription(registration, AEItems.SILICON_PRESS.stack(), GuiText.inWorldCraftingPresses);
        }

        addDescription(registration, AEBlocks.CRANK.stack(), ItemModText.CRANK_DESCRIPTION);
    }

    private static void addDescription(IRecipeRegistration registration, ItemStack stack,
            LocalizationEnum... lines) {
        registration.addIngredientInfo(stack, VanillaTypes.ITEM_STACK,
                Arrays.stream(lines).<Component>map(LocalizationEnum::text).toArray(Component[]::new));
    }
}
