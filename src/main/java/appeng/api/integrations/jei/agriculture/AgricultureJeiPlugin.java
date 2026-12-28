package appeng.api.integrations.jei.agriculture;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.core.AppEng;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.core.localization.AgricultureText;
import appeng.api.integrations.industrialforegoing.IndustrialForegoingCompat;
import appeng.helpers.agriculture.Templates;

/**
 * The recipes are built from the registries and tags, so modded seeds, saplings and spawn eggs show up on their own.
 */
@JeiPlugin
public class AgricultureJeiPlugin implements IModPlugin {
    private static final RecipeType<ChamberDisplay> CROP = RecipeType.create(AppEng.MOD_ID, "crop_assembly_chamber",
            ChamberDisplay.class);
    private static final RecipeType<ChamberDisplay> BIOMATERIAL = RecipeType.create(AppEng.MOD_ID,
            "biomaterial_synthesis_chamber", ChamberDisplay.class);

    @Override
    public ResourceLocation getPluginUid() {
        return AppEng.makeId("agriculture");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        if (!AgricultureModule.isActive()) {
            return;
        }
        var helper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new ChamberCategory(helper, CROP, AgricultureText.CropCategory, AgricultureModule.cropChamber()),
                new ChamberCategory(helper, BIOMATERIAL, AgricultureText.BiomaterialCategory,
                        AgricultureModule.biomaterialChamber()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        if (AgricultureModule.isActive()) {
            registration.addRecipes(CROP, cropRecipes());
            registration.addRecipes(BIOMATERIAL, biomaterialRecipes());
        }
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (AgricultureModule.isActive()) {
            registration.addRecipeCatalyst(AgricultureModule.cropChamber().stack(), CROP);
            registration.addRecipeCatalyst(AgricultureModule.biomaterialChamber().stack(), BIOMATERIAL);
        }
    }

    private static List<ChamberDisplay> cropRecipes() {
        var result = new ArrayList<ChamberDisplay>();
        result.add(display(Items.CHORUS_FLOWER, stack(Items.CHORUS_FLOWER, 1), stack(Items.CHORUS_FRUIT, 1)));

        var seen = new HashSet<Item>();
        seen.add(Items.CHORUS_FLOWER);
        for (var item : BuiltInRegistries.ITEM) {
            var input = new ItemStack(item);
            if (!Templates.isSeedLike(input) || !seen.add(item)) {
                continue;
            }
            result.add(Templates.isFlower(input) ? display(item, stack(item, 3))
                    : new ChamberDisplay(input, exampleDrops(item)));
        }
        return result;
    }

    /** name_seeds gives name, or name_essence for Mystical Agriculture, plus the seeds. */
    private static List<GenericStack> exampleDrops(Item seed) {
        var vanilla = Map.of(Items.WHEAT_SEEDS, Items.WHEAT, Items.BEETROOT_SEEDS, Items.BEETROOT,
                Items.TORCHFLOWER_SEEDS, Items.TORCHFLOWER, Items.PITCHER_POD, Items.PITCHER_PLANT);
        var id = BuiltInRegistries.ITEM.getKey(seed);
        Item crop = vanilla.get(seed);
        if (crop == null && id.getPath().endsWith("_seeds")) {
            var name = id.getPath().substring(0, id.getPath().length() - "_seeds".length());
            for (var path : new String[] { name + "_essence", name }) {
                crop = BuiltInRegistries.ITEM
                        .getOptional(ResourceLocation.fromNamespaceAndPath(id.getNamespace(), path))
                        .orElse(null);
                if (crop != null) {
                    break;
                }
            }
        }
        return crop == null ? List.of(stack(seed, 1)) : List.of(stack(crop, 1), stack(seed, 1));
    }

    private static List<ChamberDisplay> biomaterialRecipes() {
        var result = new ArrayList<ChamberDisplay>();
        boolean industrial = IndustrialForegoingCompat.isLoaded();

        for (var type : BuiltInRegistries.ENTITY_TYPE) {
            var egg = SpawnEggItem.byId(type);
            if (egg == null) {
                continue;
            }
            var outputs = new ArrayList<GenericStack>();
            if (type == EntityType.CHICKEN) {
                outputs.add(stack(Items.EGG, 1));
            } else if (type == EntityType.SHEEP) {
                outputs.add(stack(Items.WHITE_WOOL, 1));
            } else if (type == EntityType.MOOSHROOM) {
                outputs.add(stack(AgricultureModule.milkProtein(), 1));
                outputs.add(stack(AgricultureModule.fungusMixture(), 1));
            } else if (type == EntityType.COW) {
                outputs.add(stack(AgricultureModule.milkProtein(), 1));
            } else if (industrial) {
                // The amounts of a mob with 20 health
                fluid(outputs, IndustrialForegoingCompat.pinkSlime());
                fluid(outputs, IndustrialForegoingCompat.liquidMeat());
            }
            if (!outputs.isEmpty()) {
                result.add(new ChamberDisplay(new ItemStack(egg), outputs));
            }
        }

        for (var holder : BuiltInRegistries.ITEM.getTagOrEmpty(ItemTags.SAPLINGS)) {
            var sapling = holder.value();
            var outputs = new ArrayList<GenericStack>();
            var log = Templates.logOf(sapling);
            if (log != null) {
                outputs.add(stack(log, 5));
            }
            outputs.add(stack(sapling, 1));
            if (sapling == Items.OAK_SAPLING) {
                outputs.add(stack(Items.APPLE, 1));
            }
            if (industrial) {
                fluid(outputs, IndustrialForegoingCompat.latex());
            }
            result.add(new ChamberDisplay(new ItemStack(sapling), outputs));
        }

        for (var mushroom : Templates.MUSHROOMS) {
            result.add(display(mushroom, stack(mushroom, 3)));
        }
        return result;
    }

    private static ChamberDisplay display(Item input, GenericStack... outputs) {
        return new ChamberDisplay(new ItemStack(input), List.of(outputs));
    }

    private static GenericStack stack(ItemLike item, long amount) {
        return new GenericStack(AEItemKey.of(item), amount);
    }

    private static void fluid(List<GenericStack> outputs, Fluid fluid) {
        if (fluid != null) {
            outputs.add(new GenericStack(AEFluidKey.of(fluid), AEFluidKey.AMOUNT_BUCKET));
        }
    }
}
