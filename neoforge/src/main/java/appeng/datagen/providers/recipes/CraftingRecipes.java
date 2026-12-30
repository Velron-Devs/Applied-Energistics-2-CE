
package appeng.datagen.providers.recipes;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.crafting.DifferenceIngredient;

import appeng.api.stacks.AEKeyType;
import appeng.api.util.AEColor;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.ColoredItemDefinition;
import appeng.core.definitions.ItemDefinition;
import appeng.core.definitions.ResourceCells;
import appeng.datagen.providers.tags.ConventionTags;
import appeng.items.materials.MaterialItem;
import appeng.items.tools.powered.PortableCellItem;
import appeng.recipes.game.StorageCellDisassemblyRecipe;
import appeng.recipes.game.UniversalTerminalRecipe;
import appeng.resourcecells.ResourceType;

public class CraftingRecipes extends AE2RecipeProvider {
    public CraftingRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public String getName() {
        return "AE2 Crafting Recipes";
    }

    @Override
    protected void buildRecipes(RecipeOutput consumer) {
        ResourceCellRecipes.addRecipes(consumer);
        ChemicalCellRecipes.addRecipes(consumer);

        // ====================================================
        // Basic Cards
        // ====================================================
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.BASIC_CARD, 2)
                .pattern("ab ")
                .pattern("cdb")
                .pattern("ab ")
                .define('a', ConventionTags.GOLD_INGOT)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', ConventionTags.REDSTONE)
                .define('d', AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("materials/basiccard"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.CAPACITY_CARD)
                .requires(ConventionTags.ALL_CERTUS_QUARTZ)
                .requires(AEItems.BASIC_CARD)
                .unlockedBy("has_basic_card", has(AEItems.BASIC_CARD))
                .save(consumer, AppEng.makeId("materials/cardcapacity"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.CRAFTING_CARD)
                .requires(Items.CRAFTING_TABLE)
                .requires(AEItems.BASIC_CARD)
                .unlockedBy("has_basic_card", has(AEItems.BASIC_CARD))
                .save(consumer, AppEng.makeId("materials/cardcrafting"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.REDSTONE_CARD)
                .requires(Items.REDSTONE_TORCH)
                .requires(AEItems.BASIC_CARD)
                .unlockedBy("has_basic_card", has(AEItems.BASIC_CARD))
                .save(consumer, AppEng.makeId("materials/cardredstone"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.VOID_CARD)
                .requires(AEItems.CALCULATION_PROCESSOR)
                .requires(AEItems.BASIC_CARD)
                .unlockedBy("has_basic_card", has(AEItems.BASIC_CARD))
                .save(consumer, AppEng.makeId("materials/cardvoid"));

        // ====================================================
        // Advanced Cards
        // ====================================================
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ADVANCED_CARD, 2)
                .pattern("ab ")
                .pattern("cdb")
                .pattern("ab ")
                .define('a', ConventionTags.DIAMOND)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', ConventionTags.REDSTONE)
                .define('d', AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("materials/advancedcard"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.FUZZY_CARD)
                .requires(AEItems.ADVANCED_CARD)
                .requires(ItemTags.WOOL)
                .unlockedBy("has_advanced_card", has(AEItems.ADVANCED_CARD))
                .save(consumer, AppEng.makeId("materials/cardfuzzy"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.INVERTER_CARD)
                .requires(Items.REDSTONE_TORCH)
                .requires(AEItems.ADVANCED_CARD)
                .unlockedBy("has_advanced_card", has(AEItems.ADVANCED_CARD))
                .save(consumer, AppEng.makeId("materials/cardinverter"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.SPEED_CARD)
                .requires(AEItems.ADVANCED_CARD)
                .requires(ConventionTags.ALL_FLUIX)
                .unlockedBy("has_advanced_card", has(AEItems.ADVANCED_CARD))
                .save(consumer, AppEng.makeId("materials/cardspeed"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.EQUAL_DISTRIBUTION_CARD)
                .requires(AEItems.ADVANCED_CARD)
                .requires(AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_advanced_card", has(AEItems.ADVANCED_CARD))
                .save(consumer, AppEng.makeId("materials/carddistribution"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ENERGY_CARD)
                .pattern("ab")
                .define('a', ConventionTags.DENSE_ENERGY_CELL)
                .define('b', AEItems.ADVANCED_CARD)
                .unlockedBy("has_advanced_card", has(AEItems.ADVANCED_CARD))
                .save(consumer, AppEng.makeId("materials/cardenergy"));

        // ====================================================
        // Misc Materials
        // ====================================================
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ANNIHILATION_CORE, 2)
                .pattern("abc")
                .define('a', ConventionTags.ALL_NETHER_QUARTZ)
                .define('b', ConventionTags.FLUIX_DUST)
                .define('c', AEItems.LOGIC_PROCESSOR)
                .unlockedBy("has_logic_processor", has(AEItems.LOGIC_PROCESSOR))
                .save(consumer, AppEng.makeId("materials/annihilationcore"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.FORMATION_CORE, 2)
                .pattern("abc")
                .define('a', ConventionTags.ALL_CERTUS_QUARTZ)
                .define('b', ConventionTags.FLUIX_DUST)
                .define('c', AEItems.LOGIC_PROCESSOR)
                .unlockedBy("has_logic_processor", has(AEItems.LOGIC_PROCESSOR))
                .save(consumer, AppEng.makeId("materials/formationcore"));

        // ====================================================
        // recipes/misc
        // ====================================================

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.SKY_STONE_CHEST)
                .pattern("aaa")
                .pattern("a a")
                .pattern("aaa")
                .define('a', AEBlocks.SKY_STONE_BLOCK)
                .unlockedBy("has_sky_stone_block", has(AEBlocks.SKY_STONE_BLOCK))
                .save(consumer, AppEng.makeId("misc/chests_sky_stone"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.SMOOTH_SKY_STONE_CHEST)
                .pattern("aaa")
                .pattern("a a")
                .pattern("aaa")
                .define('a', AEBlocks.SMOOTH_SKY_STONE_BLOCK)
                .unlockedBy("has_smooth_sky_stone_block", has(AEBlocks.SMOOTH_SKY_STONE_BLOCK))
                .save(consumer, AppEng.makeId("misc/chests_smooth_sky_stone"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.SKY_STONE_TANK)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .define('a', AEBlocks.SKY_STONE_BLOCK)
                .define('b', AEBlocks.QUARTZ_GLASS)
                .unlockedBy("has_sky_stone_block", has(AEBlocks.SKY_STONE_BLOCK))
                .save(consumer, AppEng.makeId("misc/tank_sky_stone"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_CRYSTAL, 4)
                .requires(AEBlocks.QUARTZ_BLOCK)
                .unlockedBy("has_quartz_block", has(AEBlocks.QUARTZ_BLOCK))
                .save(consumer, AppEng.makeId("misc/deconstruction_certus_quartz_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_CRYSTAL, 4)
                .requires(AEBlocks.CUT_QUARTZ_BLOCK)
                .unlockedBy("has_cut_quartz_block", has(AEBlocks.CUT_QUARTZ_BLOCK))
                .save(consumer, AppEng.makeId("misc/deconstruction_cut_certus_quartz_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_CRYSTAL, 4)
                .requires(AEBlocks.SMOOTH_QUARTZ_BLOCK)
                .unlockedBy("has_smooth_quartz_block", has(AEBlocks.SMOOTH_QUARTZ_BLOCK))
                .save(consumer, AppEng.makeId("misc/deconstruction_smooth_certus_quartz_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_CRYSTAL, 4)
                .requires(AEBlocks.QUARTZ_BRICKS)
                .unlockedBy("has_quartz_bricks", has(AEBlocks.QUARTZ_BRICKS))
                .save(consumer, AppEng.makeId("misc/deconstruction_certus_quartz_bricks"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_CRYSTAL, 4)
                .requires(AEBlocks.QUARTZ_PILLAR)
                .unlockedBy("has_quartz_pillar", has(AEBlocks.QUARTZ_PILLAR))
                .save(consumer, AppEng.makeId("misc/deconstruction_certus_quartz_pillar"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_CRYSTAL, 4)
                .requires(AEBlocks.CHISELED_QUARTZ_BLOCK)
                .unlockedBy("has_chiseled_quartz_block", has(AEBlocks.CHISELED_QUARTZ_BLOCK))
                .save(consumer, AppEng.makeId("misc/deconstruction_chiseled_certus_quartz"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.FLUIX_CRYSTAL, 4)
                .requires(AEBlocks.FLUIX_BLOCK)
                .unlockedBy("has_fluix_block", has(AEBlocks.FLUIX_BLOCK))
                .save(consumer, AppEng.makeId("misc/deconstruction_fluix_block"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.FLUIX_PEARL)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', ConventionTags.FLUIX_DUST)
                .define('b', ConventionTags.ALL_FLUIX)
                .define('c', ConventionTags.ENDER_PEARL)
                .unlockedBy("has_dusts/fluix", has(ConventionTags.FLUIX_DUST))
                .unlockedBy("has_crystals/fluix", has(ConventionTags.ALL_FLUIX))
                .save(consumer, AppEng.makeId("misc/fluixpearl"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.TINY_TNT)
                .pattern("ab")
                .pattern("ba")
                .define('a', ConventionTags.ALL_QUARTZ_DUST)
                .define('b', Items.GUNPOWDER)
                .unlockedBy("has_gunpowder", has(Items.GUNPOWDER))
                .unlockedBy("has_dusts/quartz", has(ConventionTags.ALL_QUARTZ_DUST))
                .save(consumer, AppEng.makeId("misc/tiny_tnt"));

        // ====================================================
        // recipes/network
        // ====================================================

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.CRYSTAL_RESONANCE_GENERATOR)
                .pattern("cfc")
                .pattern("cqc")
                .pattern("iii")
                .define('i', ConventionTags.IRON_INGOT)
                .define('f', AEBlocks.FLUIX_BLOCK)
                .define('c', ConventionTags.COPPER_INGOT)
                .define('q', AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED)
                .unlockedBy(getHasName(AEBlocks.FLUIX_BLOCK), has(AEBlocks.FLUIX_BLOCK))
                .save(consumer, AppEng.makeId("network/crystal_resonance_generator"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.WIRELESS_ACCESS_POINT)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', AEItems.WIRELESS_RECEIVER)
                .define('b', AEItems.CALCULATION_PROCESSOR)
                .define('c', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .unlockedBy("has_wireless_receiver", has(AEItems.WIRELESS_RECEIVER))
                .save(consumer, AppEng.makeId("network/wireless_access_point"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.WIRELESS_TRANSCEIVER)
                .pattern("iri")
                .pattern("pfp")
                .pattern("ici")
                .define('i', ConventionTags.IRON_INGOT)
                .define('r', AEItems.WIRELESS_RECEIVER)
                .define('p', AEItems.ENGINEERING_PROCESSOR)
                .define('f', AEItems.FLUIX_PEARL)
                .define('c', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .unlockedBy("has_wireless_receiver", has(AEItems.WIRELESS_RECEIVER))
                .save(consumer, AppEng.makeId("network/wireless_transceiver"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.WIRELESS_BOOSTER, 2)
                .pattern("abc")
                .pattern("ddd")
                .define('a', ConventionTags.FLUIX_DUST)
                .define('b', ConventionTags.ALL_CERTUS_QUARTZ)
                .define('c', ConventionTags.ENDER_PEARL_DUST)
                .define('d', ConventionTags.IRON_INGOT)
                .unlockedBy("has_dusts/ender", has(ConventionTags.ENDER_PEARL_DUST))
                .save(consumer, AppEng.makeId("network/wireless_booster"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.WIRELESS_RECEIVER)
                .pattern(" a ")
                .pattern("bcb")
                .pattern(" b ")
                .define('a', AEItems.FLUIX_PEARL)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', AEParts.QUARTZ_FIBER)
                .unlockedBy("has_fluix_pearl", has(AEItems.FLUIX_PEARL))
                .save(consumer, AppEng.makeId("network/wireless_part"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.WIRELESS_TERMINAL)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', AEItems.WIRELESS_RECEIVER)
                .define('b', ConventionTags.TERMINAL)
                .define('c', ConventionTags.DENSE_ENERGY_CELL)
                .unlockedBy("has_terminal", has(AEParts.TERMINAL))
                .unlockedBy("has_dense_energy_cell", has(AEBlocks.DENSE_ENERGY_CELL))
                .unlockedBy("has_wireless_receiver", has(AEItems.WIRELESS_RECEIVER))
                .save(consumer, AppEng.makeId("network/wireless_terminal"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.WIRELESS_CRAFTING_TERMINAL)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', AEItems.WIRELESS_RECEIVER)
                .define('b', ConventionTags.CRAFTING_TERMINAL)
                .define('c', ConventionTags.DENSE_ENERGY_CELL)
                .unlockedBy("has_terminal", has(AEParts.CRAFTING_TERMINAL))
                .unlockedBy("has_dense_energy_cell", has(AEBlocks.DENSE_ENERGY_CELL))
                .unlockedBy("has_wireless_receiver", has(AEItems.WIRELESS_RECEIVER))
                .save(consumer, AppEng.makeId("network/wireless_crafting_terminal"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.WIRELESS_CRAFTING_TERMINAL)
                .requires(AEItems.WIRELESS_TERMINAL)
                .requires(Items.CRAFTING_TABLE)
                .requires(AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_terminal", has(AEItems.WIRELESS_TERMINAL))
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("network/upgrade_wireless_crafting_terminal"));
        wirelessTerminalRecipes(consumer);

        // ====================================================
        // recipes/network/blocks
        // ====================================================

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.CELL_WORKBENCH)
                .pattern("aba")
                .pattern("cdc")
                .pattern("ccc")
                .define('a', ItemTags.WOOL)
                .define('b', AEItems.CALCULATION_PROCESSOR)
                .define('c', ConventionTags.IRON_INGOT)
                .define('d', ConventionTags.CHEST)
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("network/blocks/cell_workbench"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.CONTROLLER)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', AEBlocks.SMOOTH_SKY_STONE_BLOCK)
                .define('b', AEItems.FLUIX_CRYSTAL)
                .define('c', AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_purified_fluix_crystal", has(AEItems.FLUIX_CRYSTAL))
                .unlockedBy("has_engineering_processor", has(AEItems.ENGINEERING_PROCESSOR))
                .save(consumer, AppEng.makeId("network/blocks/controller"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.CHARGER)
                .pattern("aba")
                .pattern("a  ")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_crystals/fluix", has(ConventionTags.ALL_FLUIX))
                .save(consumer, AppEng.makeId("network/blocks/crystal_processing_charger"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.CRANK)
                .pattern("aaa")
                .pattern("  a")
                .pattern("  b")
                .define('a', ConventionTags.WOOD_STICK)
                .define('b', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_stick", has(ConventionTags.WOOD_STICK))
                .unlockedBy("has_copper_ingot", has(ConventionTags.COPPER_INGOT))
                .save(consumer, AppEng.makeId("network/blocks/crank"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.GROWTH_ACCELERATOR)
                .pattern("aba")
                .pattern("cdc")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .define('c', AEBlocks.QUARTZ_GLASS)
                .define('d', AEBlocks.FLUIX_BLOCK)
                .unlockedBy("has_fluix_block", has(AEBlocks.FLUIX_BLOCK))
                .unlockedBy("has_glass_cable", has(AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT)))
                .unlockedBy("has_quartz_glass", has(AEBlocks.QUARTZ_GLASS))
                .save(consumer, AppEng.makeId("network/blocks/crystal_processing_growth_accelerator"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.DENSE_ENERGY_CELL)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .define('a', ConventionTags.ENERGY_CELL)
                .define('b', AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_energy_cell", has(AEBlocks.ENERGY_CELL))
                .save(consumer, AppEng.makeId("network/blocks/energy_dense_energy_cell"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.ENERGY_ACCEPTOR)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', AEBlocks.QUARTZ_GLASS)
                .define('c', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_crystals/fluix", has(ConventionTags.ALL_FLUIX))
                .save(consumer, AppEng.makeId("network/blocks/energy_energy_acceptor"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.ENERGY_ACCEPTOR)
                .requires(AEParts.ENERGY_ACCEPTOR)
                .unlockedBy("has_cable_energy_acceptor", has(AEParts.ENERGY_ACCEPTOR))
                .save(consumer, AppEng.makeId("network/blocks/energy_energy_acceptor_alt"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.ENERGY_CELL)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', ConventionTags.ALL_CERTUS_QUARTZ)
                .define('b', ConventionTags.FLUIX_DUST)
                .define('c', AEBlocks.QUARTZ_GLASS)
                .unlockedBy("has_quartz_glass", has(AEBlocks.QUARTZ_GLASS))
                .unlockedBy("has_dusts/fluix", has(ConventionTags.FLUIX_DUST))
                .unlockedBy("has_crystals/certus", has(ConventionTags.ALL_CERTUS_QUARTZ))
                .save(consumer, AppEng.makeId("network/blocks/energy_energy_cell"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.VIBRATION_CHAMBER)
                .pattern("ded")
                .pattern("aba")
                .pattern("aca")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', Items.FURNACE)
                .define('c', ConventionTags.ENERGY_ACCEPTOR)
                .define('d', ConventionTags.COPPER_INGOT)
                .define('e', ConventionTags.FLUIX_CRYSTAL)
                .unlockedBy("has_energy_acceptor", has(AEBlocks.ENERGY_ACCEPTOR))
                .save(consumer, AppEng.makeId("network/blocks/energy_vibration_chamber"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.INSCRIBER)
                .pattern("aba")
                .pattern("c a")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', Items.PISTON)
                .define('c', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_crystals/fluix", has(ConventionTags.ALL_FLUIX))
                .save(consumer, AppEng.makeId("network/blocks/inscribers"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.CONDENSER)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', ConventionTags.GLASS_CHEAP)
                .define('c', ConventionTags.FLUIX_DUST)
                .unlockedBy("has_dusts/fluix", has(ConventionTags.FLUIX_DUST))
                .save(consumer, AppEng.makeId("network/blocks/io_condenser"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.IO_PORT)
                .pattern("aaa")
                .pattern("bcb")
                .pattern("ded")
                .define('a', ConventionTags.GLASS_CHEAP)
                .define('b', ConventionTags.DRIVE)
                .define('c', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', AEItems.LOGIC_PROCESSOR)
                .unlockedBy("has_drive", has(AEBlocks.DRIVE))
                .save(consumer, AppEng.makeId("network/blocks/io_port"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.PATTERN_PROVIDER)
                .pattern("aba")
                .pattern("c d")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', Items.CRAFTING_TABLE)
                .define('c', AEItems.ANNIHILATION_CORE)
                .define('d', AEItems.FORMATION_CORE)
                .unlockedBy("has_annihilation_core", has(AEItems.ANNIHILATION_CORE))
                .unlockedBy("has_formation_core", has(AEItems.FORMATION_CORE))
                .save(consumer, AppEng.makeId("network/blocks/pattern_providers_interface"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.PATTERN_PROVIDER)
                .requires(AEParts.PATTERN_PROVIDER)
                .unlockedBy("has_cable_pattern_provider", has(AEParts.PATTERN_PROVIDER))
                .save(consumer, AppEng.makeId("network/blocks/pattern_providers_interface_alt"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.PATTERN_PROVIDER)
                .requires(AEBlocks.PATTERN_PROVIDER)
                .unlockedBy("has_pattern_provider", has(AEBlocks.PATTERN_PROVIDER))
                .save(consumer, AppEng.makeId("network/blocks/pattern_providers_interface_part"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.REPLENISHER)
                .requires(AEBlocks.INTERFACE)
                .requires(AEItems.LOGIC_PROCESSOR)
                .requires(AEItems.CALCULATION_PROCESSOR)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_interface", has(AEBlocks.INTERFACE))
                .save(consumer, AppEng.makeId("network/blocks/replenisher"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.INTERFACE)
                .pattern("aba")
                .pattern("c d")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', ConventionTags.GLASS_CHEAP)
                .define('c', AEItems.ANNIHILATION_CORE)
                .define('d', AEItems.FORMATION_CORE)
                .unlockedBy("has_annihilation_core", has(AEItems.ANNIHILATION_CORE))
                .unlockedBy("has_formation_core", has(AEItems.FORMATION_CORE))
                .save(consumer, AppEng.makeId("network/blocks/interfaces_interface"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.INTERFACE)
                .requires(AEParts.INTERFACE)
                .unlockedBy("has_cable_interface", has(AEParts.INTERFACE))
                .save(consumer, AppEng.makeId("network/blocks/interfaces_interface_alt"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.INTERFACE)
                .requires(AEBlocks.INTERFACE)
                .unlockedBy("has_interface", has(AEBlocks.INTERFACE))
                .save(consumer, AppEng.makeId("network/blocks/interfaces_interface_part"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.QUANTUM_LINK)
                .pattern("aba")
                .pattern("b b")
                .pattern("aba")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', AEItems.FLUIX_PEARL)
                .unlockedBy("has_fluix_pearl", has(AEItems.FLUIX_PEARL))
                .save(consumer, AppEng.makeId("network/blocks/quantum_link"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.QUANTUM_RING)
                .pattern("aba")
                .pattern("cde")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', AEItems.LOGIC_PROCESSOR)
                .define('c', AEItems.ENGINEERING_PROCESSOR)
                .define('d', ConventionTags.ENERGY_CELL)
                .define('e', ConventionTags.SMART_DENSE_CABLE)
                .unlockedBy("has_fluix_smart_dense_cable", has(ConventionTags.SMART_DENSE_CABLE))
                .unlockedBy("has_energy_cell", has(AEBlocks.ENERGY_CELL))
                .unlockedBy("has_logic_processor", has(AEItems.LOGIC_PROCESSOR))
                .unlockedBy("has_engineering_processor", has(AEItems.ENGINEERING_PROCESSOR))
                .save(consumer, AppEng.makeId("network/blocks/quantum_ring"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.SPATIAL_ANCHOR)
                .pattern("aaa")
                .pattern("bcb")
                .pattern("ded")
                .define('a', ConventionTags.SPATIAL_PYLON)
                .define('b', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .define('c', AEItems.SPATIAL_128_CELL_COMPONENT)
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_128_cubed_spatial_cell_component", has(AEItems.SPATIAL_128_CELL_COMPONENT))
                .unlockedBy("has_spatial_pylon", has(AEBlocks.SPATIAL_PYLON))
                .save(consumer, AppEng.makeId("network/blocks/spatial_anchor"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.SPATIAL_IO_PORT)
                .pattern("aaa")
                .pattern("bcb")
                .pattern("ded")
                .define('a', ConventionTags.GLASS_CHEAP)
                .define('b', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .define('c', ConventionTags.IO_PORT)
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_io_port", has(AEBlocks.IO_PORT))
                .unlockedBy("has_engineering_processor", has(AEItems.ENGINEERING_PROCESSOR))
                .save(consumer, AppEng.makeId("network/blocks/spatial_io_port"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.SPATIAL_PYLON)
                .pattern("aba")
                .pattern("cdc")
                .pattern("aba")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .define('c', ConventionTags.FLUIX_DUST)
                .define('d', ConventionTags.ALL_FLUIX)
                .unlockedBy("has_crystals/fluix", has(ConventionTags.ALL_FLUIX))
                .unlockedBy("has_glass_cable", has(AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT)))
                .save(consumer, AppEng.makeId("network/blocks/spatial_io_pylon"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.ME_CHEST)
                .pattern("aba")
                .pattern("c c")
                .pattern("ded")
                .define('a', ConventionTags.GLASS_CHEAP)
                .define('b', ConventionTags.TERMINAL)
                .define('c', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_glass_cable", has(AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT)))
                .unlockedBy("has_terminal", has(AEParts.TERMINAL))
                .unlockedBy("has_crystals/fluix", has(ConventionTags.ALL_FLUIX))
                .save(consumer, AppEng.makeId("network/blocks/storage_chest"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.DRIVE)
                .pattern("aba")
                .pattern("c c")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', AEItems.ENGINEERING_PROCESSOR)
                .define('c', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .unlockedBy("has_engineering_processor", has(AEItems.ENGINEERING_PROCESSOR))
                .save(consumer, AppEng.makeId("network/blocks/storage_drive"));

        addCables(consumer);

        // ====================================================
        // recipes/network/cells
        // ====================================================

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ITEM_CELL_HOUSING)
                .pattern("aba")
                .pattern("b b")
                .pattern("cdc")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', ConventionTags.IRON_INGOT)
                .define('d', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_dusts/redstone", has(ConventionTags.REDSTONE))
                .save(consumer, AppEng.makeId("network/cells/item_cell_housing"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.FLUID_CELL_HOUSING)
                .pattern("aba")
                .pattern("b b")
                .pattern("ccc")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_dusts/redstone", has(ConventionTags.REDSTONE))
                .save(consumer, AppEng.makeId("network/cells/fluid_cell_housing"));

        addFluidCells(consumer);
        addHighTiers(consumer);
        addHousingUpgrades(consumer, AEItems.ITEM_CELL_HOUSINGS.values(), Items.IRON_BLOCK);
        addHousingUpgrades(consumer, AEItems.FLUID_CELL_HOUSINGS.values(), Items.COPPER_BLOCK);
        addHousingUpgrades(consumer, ResourceCells.housings(ResourceType.ENERGY), Items.REDSTONE_BLOCK);
        addHousingUpgrades(consumer, ResourceCells.housings(ResourceType.XP), Items.EXPERIENCE_BOTTLE);
        addItemCells(consumer);
        addSpatialCells(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.VIEW_CELL)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', ConventionTags.ALL_CERTUS_QUARTZ)
                .define('d', ConventionTags.IRON_INGOT)
                .unlockedBy("has_terminal", has(AEParts.TERMINAL))
                .save(consumer, AppEng.makeId("network/cells/view_cell"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.VIEW_CELL)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(ConventionTags.ALL_CERTUS_QUARTZ)
                .unlockedBy("has_terminal", has(AEParts.TERMINAL))
                .save(consumer, AppEng.makeId("network/cells/view_cell_storage"));

        // ====================================================
        // recipes/network/crafting
        // ====================================================

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.CRAFTING_UNIT)
                .pattern("aba")
                .pattern("cdc")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', AEItems.CALCULATION_PROCESSOR)
                .define('c', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .define('d', AEItems.LOGIC_PROCESSOR)
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("network/crafting/cpu_crafting_unit"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.CRAFTING_STORAGE_1K)
                .requires(AEBlocks.CRAFTING_UNIT)
                .requires(AEItems.CELL_COMPONENT_1K)
                .unlockedBy("has_crafting_unit", has(AEBlocks.CRAFTING_UNIT))
                .save(consumer, AppEng.makeId("network/crafting/1k_cpu_crafting_storage"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.CRAFTING_STORAGE_4K)
                .requires(AEBlocks.CRAFTING_UNIT)
                .requires(AEItems.CELL_COMPONENT_4K)
                .unlockedBy("has_crafting_unit", has(AEBlocks.CRAFTING_UNIT))
                .save(consumer, AppEng.makeId("network/crafting/4k_cpu_crafting_storage"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.CRAFTING_STORAGE_16K)
                .requires(AEBlocks.CRAFTING_UNIT)
                .requires(AEItems.CELL_COMPONENT_16K)
                .unlockedBy("has_crafting_unit", has(AEBlocks.CRAFTING_UNIT))
                .save(consumer, AppEng.makeId("network/crafting/16k_cpu_crafting_storage"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.CRAFTING_STORAGE_64K)
                .requires(AEBlocks.CRAFTING_UNIT)
                .requires(AEItems.CELL_COMPONENT_64K)
                .unlockedBy("has_crafting_unit", has(AEBlocks.CRAFTING_UNIT))
                .save(consumer, AppEng.makeId("network/crafting/64k_cpu_crafting_storage"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.CRAFTING_STORAGE_256K)
                .requires(AEBlocks.CRAFTING_UNIT)
                .requires(AEItems.CELL_COMPONENT_256K)
                .unlockedBy("has_crafting_unit", has(AEBlocks.CRAFTING_UNIT))
                .save(consumer, AppEng.makeId("network/crafting/256k_cpu_crafting_storage"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.CRAFTING_ACCELERATOR)
                .requires(AEBlocks.CRAFTING_UNIT)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_crafting_unit", has(AEBlocks.CRAFTING_UNIT))
                .save(consumer, AppEng.makeId("network/crafting/cpu_crafting_accelerator"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEBlocks.CRAFTING_MONITOR)
                .requires(AEBlocks.CRAFTING_UNIT)
                .requires(ConventionTags.STORAGE_MONITOR)
                .unlockedBy("has_crafting_unit", has(AEBlocks.CRAFTING_UNIT))
                .save(consumer, AppEng.makeId("network/crafting/cpu_crafting_monitor"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.MOLECULAR_ASSEMBLER)
                .pattern("aba")
                .pattern("cde")
                .pattern("aba")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', AEBlocks.QUARTZ_GLASS)
                .define('c', AEItems.ANNIHILATION_CORE)
                .define('d', Items.CRAFTING_TABLE)
                .define('e', AEItems.FORMATION_CORE)
                .unlockedBy("has_formation_core", has(AEItems.FORMATION_CORE))
                .unlockedBy("has_annihilation_core", has(AEItems.ANNIHILATION_CORE))
                .save(consumer, AppEng.makeId("network/crafting/molecular_assembler"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.BLANK_PATTERN, 2)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ded")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.GLOWSTONE)
                .define('c', ConventionTags.ALL_CERTUS_QUARTZ)
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_pattern_encoding_terminal", has(AEParts.PATTERN_ENCODING_TERMINAL))
                .save(consumer, AppEng.makeId("network/crafting/patterns_blank"));

        // ====================================================
        // recipes/network/parts
        // ====================================================

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.ENERGY_ACCEPTOR)
                .requires(AEBlocks.ENERGY_ACCEPTOR)
                .unlockedBy("has_energy_acceptor", has(AEBlocks.ENERGY_ACCEPTOR))
                .save(consumer, AppEng.makeId("network/parts/energy_acceptor"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.ANNIHILATION_PLANE)
                .pattern("aaa")
                .pattern("bcb")
                .define('a', ConventionTags.ALL_FLUIX)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', AEItems.ANNIHILATION_CORE)
                .unlockedBy("has_annihilation_core", has(AEItems.ANNIHILATION_CORE))
                .save(consumer, AppEng.makeId("network/parts/annihilation_plane_alt"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.ANNIHILATION_PLANE)
                .pattern("ab")
                .pattern("cb")
                .pattern("ab")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', ConventionTags.ALL_FLUIX)
                .define('c', AEItems.ANNIHILATION_CORE)
                .unlockedBy("has_annihilation_core", has(AEItems.ANNIHILATION_CORE))
                .save(consumer, AppEng.makeId("network/parts/annihilation_plane_alt2"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.EXPORT_BUS)
                .pattern("aba")
                .pattern(" c ")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', AEItems.FORMATION_CORE)
                .define('c', Items.PISTON)
                .unlockedBy("has_formation_core", has(AEItems.FORMATION_CORE))
                .save(consumer, AppEng.makeId("network/parts/export_bus"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.FORMATION_PLANE)
                .pattern("aaa")
                .pattern("bcb")
                .define('a', ConventionTags.ALL_FLUIX)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', AEItems.FORMATION_CORE)
                .unlockedBy("has_formation_core", has(AEItems.FORMATION_CORE))
                .save(consumer, AppEng.makeId("network/parts/formation_plane"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.FORMATION_PLANE)
                .pattern("ab")
                .pattern("cb")
                .pattern("ab")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', ConventionTags.ALL_FLUIX)
                .define('c', AEItems.FORMATION_CORE)
                .unlockedBy("has_formation_core", has(AEItems.FORMATION_CORE))
                .save(consumer, AppEng.makeId("network/parts/formation_plane_alt"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.IMPORT_BUS)
                .pattern(" a ")
                .pattern("bcb")
                .define('a', AEItems.ANNIHILATION_CORE)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', Items.PISTON)
                .unlockedBy("has_annihilation_core", has(AEItems.ANNIHILATION_CORE))
                .save(consumer, AppEng.makeId("network/parts/import_bus"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.LEVEL_EMITTER)
                .requires(Items.REDSTONE_TORCH)
                .requires(AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("network/parts/level_emitter"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.ENERGY_LEVEL_EMITTER)
                .requires(Items.REDSTONE_TORCH)
                .requires(AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED)
                .requires(AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("network/parts/energy_level_emitter"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.STORAGE_BUS)
                .requires(Items.PISTON)
                .requires(ConventionTags.INTERFACE)
                .requires(Items.PISTON)
                .unlockedBy("has_interface", has(ConventionTags.INTERFACE))
                .save(consumer, AppEng.makeId("network/parts/storage_bus"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.CONVERSION_MONITOR)
                .requires(AEItems.FORMATION_CORE)
                .requires(AEParts.STORAGE_MONITOR)
                .requires(AEItems.ANNIHILATION_CORE)
                .unlockedBy("has_storage_monitor", has(AEParts.STORAGE_MONITOR))
                .save(consumer, AppEng.makeId("network/parts/monitors_conversion"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.STORAGE_MONITOR)
                .requires(AEParts.LEVEL_EMITTER)
                .requires(ConventionTags.ILLUMINATED_PANEL)
                .unlockedBy("has_illuminated_panel", has(ConventionTags.ILLUMINATED_PANEL))
                .unlockedBy("has_level_emitter", has(AEParts.LEVEL_EMITTER))
                .save(consumer, AppEng.makeId("network/parts/monitors_storage"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.DARK_MONITOR)
                .requires(AEParts.MONITOR)
                .unlockedBy("has_monitor", has(AEParts.MONITOR))
                .save(consumer, AppEng.makeId("network/parts/panels_dark_monitor"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.MONITOR)
                .requires(AEParts.SEMI_DARK_MONITOR)
                .unlockedBy("has_semi_dark_monitor", has(AEParts.SEMI_DARK_MONITOR))
                .save(consumer, AppEng.makeId("network/parts/panels_monitor"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.SEMI_DARK_MONITOR, 3)
                .pattern(" ab")
                .pattern("cdb")
                .pattern(" ab")
                .define('a', ConventionTags.GLOWSTONE)
                .define('b', AEBlocks.QUARTZ_GLASS)
                .define('c', ConventionTags.IRON_INGOT)
                .define('d', ConventionTags.REDSTONE)
                .unlockedBy("has_quartz_glass", has(AEBlocks.QUARTZ_GLASS))
                .save(consumer, AppEng.makeId("network/parts/panels_semi_dark_monitor"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.SEMI_DARK_MONITOR)
                .requires(AEParts.DARK_MONITOR)
                .unlockedBy("has_dark_monitor", has(AEParts.DARK_MONITOR))
                .save(consumer, AppEng.makeId("network/parts/panels_semi_dark_monitor_alt"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.QUARTZ_FIBER, 3)
                .pattern("aaa")
                .pattern("bbb")
                .pattern("aaa")
                .define('a', ConventionTags.GLASS_CHEAP)
                .define('b', ConventionTags.ALL_QUARTZ_DUST)
                .unlockedBy("has_dusts/quartz", has(ConventionTags.ALL_QUARTZ_DUST))
                .save(consumer, AppEng.makeId("network/parts/quartz_fiber_part"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.TERMINAL)
                .requires(AEItems.FORMATION_CORE)
                .requires(ConventionTags.ILLUMINATED_PANEL)
                .requires(AEItems.LOGIC_PROCESSOR)
                .requires(AEItems.ANNIHILATION_CORE)
                .unlockedBy("has_formation_core", has(AEItems.FORMATION_CORE))
                .unlockedBy("has_illuminated_panel", has(ConventionTags.ILLUMINATED_PANEL))
                .unlockedBy("has_logic_processor", has(AEItems.LOGIC_PROCESSOR))
                .unlockedBy("has_annihilation_core", has(AEItems.ANNIHILATION_CORE))
                .save(consumer, AppEng.makeId("network/parts/terminals"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.CRAFTING_TERMINAL)
                .requires(AEParts.TERMINAL)
                .requires(Items.CRAFTING_TABLE)
                .requires(AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_terminal", has(AEParts.TERMINAL))
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("network/parts/terminals_crafting"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.PATTERN_ACCESS_TERMINAL)
                .requires(ConventionTags.ILLUMINATED_PANEL)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .requires(ConventionTags.PATTERN_PROVIDER)
                .unlockedBy("has_pattern_provider", has(ConventionTags.PATTERN_PROVIDER))
                .save(consumer, AppEng.makeId("network/parts/terminals_pattern_access"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.DRIVE_TERMINAL)
                .requires(ConventionTags.ILLUMINATED_PANEL)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .requires(AEBlocks.DRIVE)
                .unlockedBy("has_drive", has(AEBlocks.DRIVE))
                .save(consumer, AppEng.makeId("network/parts/terminals_drive"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.FILTER_TERMINAL)
                .requires(ConventionTags.ILLUMINATED_PANEL)
                .requires(AEItems.LOGIC_PROCESSOR)
                .requires(AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("network/parts/terminals_filter"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.PATTERN_ENCODING_TERMINAL)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .requires(AEParts.CRAFTING_TERMINAL)
                .unlockedBy("has_crafting_terminal", has(AEParts.CRAFTING_TERMINAL))
                .save(consumer, AppEng.makeId("network/parts/terminals_pattern_encoding"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.TOGGLE_BUS)
                .pattern(" a ")
                .pattern("bcb")
                .pattern(" a ")
                .define('a', ConventionTags.REDSTONE)
                .define('b', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .define('c', Items.LEVER)
                .unlockedBy("has_glass_cable", has(AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT)))
                .save(consumer, AppEng.makeId("network/parts/toggle_bus"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.TOGGLE_BUS)
                .requires(AEParts.INVERTED_TOGGLE_BUS)
                .unlockedBy("has_inverted_toggle_bus", has(AEParts.INVERTED_TOGGLE_BUS))
                .save(consumer, AppEng.makeId("network/parts/toggle_bus_alt"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.INVERTED_TOGGLE_BUS)
                .requires(AEParts.TOGGLE_BUS)
                .unlockedBy("has_toggle_bus", has(AEParts.TOGGLE_BUS))
                .save(consumer, AppEng.makeId("network/parts/toggle_bus_inverted_alt"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.ME_P2P_TUNNEL)
                .pattern(" a ")
                .pattern("aba")
                .pattern("ccc")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', AEItems.ENGINEERING_PROCESSOR)
                .define('c', ConventionTags.ALL_FLUIX)
                .unlockedBy("has_engineering_processor", has(AEItems.ENGINEERING_PROCESSOR))
                .save(consumer, AppEng.makeId("network/parts/tunnels_me"));

        // ====================================================
        // recipes/tools
        // ====================================================

        addQuartzTools(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.MATTER_CANNON)
                .pattern("aab")
                .pattern("cd ")
                .pattern("a  ")
                .define('a', ConventionTags.IRON_INGOT)
                .define('b', AEItems.FORMATION_CORE)
                .define('c', AEItems.CELL_COMPONENT_4K)
                .define('d', ConventionTags.ENERGY_CELL)
                .unlockedBy("has_formation_core", has(AEItems.FORMATION_CORE))
                .save(consumer, AppEng.makeId("tools/matter_cannon"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CHARGED_STAFF)
                .pattern("a  ")
                .pattern(" b ")
                .pattern("  b")
                .define('a', AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED)
                .define('b', ConventionTags.IRON_INGOT)
                .unlockedBy("has_charged_certus_quartz_crystal", has(AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED))
                .save(consumer, AppEng.makeId("tools/misctools_charged_staff"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ENTROPY_MANIPULATOR)
                .pattern("ab ")
                .pattern("cd ")
                .pattern("  d")
                .define('a', ConventionTags.ALL_FLUIX)
                .define('b', ConventionTags.ENERGY_CELL)
                .define('c', AEItems.ENGINEERING_PROCESSOR)
                .define('d', ConventionTags.IRON_INGOT)
                .unlockedBy("has_engineering_processor", has(AEItems.ENGINEERING_PROCESSOR))
                .save(consumer, AppEng.makeId("tools/misctools_entropy_manipulator"));

        portableCell(consumer, AEItems.PORTABLE_ITEM_CELL1K);
        portableCell(consumer, AEItems.PORTABLE_ITEM_CELL4K);
        portableCell(consumer, AEItems.PORTABLE_ITEM_CELL16K);
        portableCell(consumer, AEItems.PORTABLE_ITEM_CELL64K);
        portableCell(consumer, AEItems.PORTABLE_ITEM_CELL256K);
        portableCell(consumer, AEItems.PORTABLE_FLUID_CELL1K);
        portableCell(consumer, AEItems.PORTABLE_FLUID_CELL4K);
        portableCell(consumer, AEItems.PORTABLE_FLUID_CELL16K);
        portableCell(consumer, AEItems.PORTABLE_FLUID_CELL64K);
        portableCell(consumer, AEItems.PORTABLE_FLUID_CELL256K);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.COLOR_APPLICATOR)
                .pattern("ab ")
                .pattern("bc ")
                .pattern("  d")
                .define('a', AEItems.FORMATION_CORE)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', AEItems.CELL_COMPONENT_4K)
                .define('d', ConventionTags.ENERGY_CELL)
                .unlockedBy("has_formation_core", has(AEItems.FORMATION_CORE))
                .unlockedBy("has_energy_cell", has(AEBlocks.ENERGY_CELL))
                .save(consumer, AppEng.makeId("tools/network_color_applicator"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.MEMORY_CARD)
                .pattern("abb")
                .pattern("cdc")
                .define('a', AEItems.CALCULATION_PROCESSOR)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', ConventionTags.GOLD_INGOT)
                .define('d', ConventionTags.REDSTONE)
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("tools/network_memory_card"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.NETWORK_TOOL)
                .requires(ConventionTags.ILLUMINATED_PANEL)
                .requires(ConventionTags.CHEST)
                .requires(ConventionTags.QUARTZ_WRENCH)
                .requires(AEItems.CALCULATION_PROCESSOR)
                .unlockedBy("has_quartz_wrench", has(ConventionTags.QUARTZ_WRENCH))
                .unlockedBy("has_calculation_processor", has(AEItems.CALCULATION_PROCESSOR))
                .save(consumer, AppEng.makeId("tools/network_tool"));

        addPaintBalls(consumer);
        addSkyStoneUpgradeRecipes(consumer);

    }

    /**
     * Recipes that turn one block or part into another keep the sky stone style. Converting between the two styles is
     * handled by {@link appeng.recipes.game.SkyStoneConversionRecipe}.
     */
    private void addSkyStoneUpgradeRecipes(RecipeOutput consumer) {
        // Blocks <-> parts
        skyStoneShapeless(consumer, "network/blocks/energy_energy_acceptor_alt", AEBlocks.ENERGY_ACCEPTOR,
                AEParts.ENERGY_ACCEPTOR);
        skyStoneShapeless(consumer, "network/parts/energy_acceptor", AEParts.ENERGY_ACCEPTOR, AEBlocks.ENERGY_ACCEPTOR);
        skyStoneShapeless(consumer, "network/blocks/pattern_providers_interface_alt", AEBlocks.PATTERN_PROVIDER,
                AEParts.PATTERN_PROVIDER);
        skyStoneShapeless(consumer, "network/blocks/pattern_providers_interface_part", AEParts.PATTERN_PROVIDER,
                AEBlocks.PATTERN_PROVIDER);
        skyStoneShapeless(consumer, "network/blocks/interfaces_interface_alt", AEBlocks.INTERFACE, AEParts.INTERFACE);
        skyStoneShapeless(consumer, "network/blocks/interfaces_interface_part", AEParts.INTERFACE, AEBlocks.INTERFACE);

        // Cycling through the panels and toggle buses
        skyStoneShapeless(consumer, "network/parts/panels_dark_monitor", AEParts.DARK_MONITOR, AEParts.MONITOR);
        skyStoneShapeless(consumer, "network/parts/panels_monitor", AEParts.MONITOR, AEParts.SEMI_DARK_MONITOR);
        skyStoneShapeless(consumer, "network/parts/panels_semi_dark_monitor_alt", AEParts.SEMI_DARK_MONITOR,
                AEParts.DARK_MONITOR);
        skyStoneShapeless(consumer, "network/parts/toggle_bus_alt", AEParts.TOGGLE_BUS, AEParts.INVERTED_TOGGLE_BUS);
        skyStoneShapeless(consumer, "network/parts/toggle_bus_inverted_alt", AEParts.INVERTED_TOGGLE_BUS,
                AEParts.TOGGLE_BUS);

        // Crafting CPU blocks
        skyStoneShapeless(consumer, "network/crafting/1k_cpu_crafting_storage", AEBlocks.CRAFTING_STORAGE_1K,
                AEBlocks.CRAFTING_UNIT, AEItems.CELL_COMPONENT_1K);
        skyStoneShapeless(consumer, "network/crafting/4k_cpu_crafting_storage", AEBlocks.CRAFTING_STORAGE_4K,
                AEBlocks.CRAFTING_UNIT, AEItems.CELL_COMPONENT_4K);
        skyStoneShapeless(consumer, "network/crafting/16k_cpu_crafting_storage", AEBlocks.CRAFTING_STORAGE_16K,
                AEBlocks.CRAFTING_UNIT, AEItems.CELL_COMPONENT_16K);
        skyStoneShapeless(consumer, "network/crafting/64k_cpu_crafting_storage", AEBlocks.CRAFTING_STORAGE_64K,
                AEBlocks.CRAFTING_UNIT, AEItems.CELL_COMPONENT_64K);
        skyStoneShapeless(consumer, "network/crafting/256k_cpu_crafting_storage", AEBlocks.CRAFTING_STORAGE_256K,
                AEBlocks.CRAFTING_UNIT, AEItems.CELL_COMPONENT_256K);
        skyStoneShapeless(consumer, "network/crafting/cpu_crafting_accelerator", AEBlocks.CRAFTING_ACCELERATOR,
                AEBlocks.CRAFTING_UNIT, AEItems.ENGINEERING_PROCESSOR);
        skyStoneShapeless(consumer, "network/crafting/cpu_crafting_monitor", AEBlocks.CRAFTING_MONITOR,
                AEBlocks.CRAFTING_UNIT, ConventionTags.STORAGE_MONITOR);

        // Upgrades of parts
        skyStoneShapeless(consumer, "network/parts/monitors_conversion", AEParts.CONVERSION_MONITOR,
                AEParts.STORAGE_MONITOR, AEItems.FORMATION_CORE, AEItems.ANNIHILATION_CORE);
        skyStoneShapeless(consumer, "network/parts/monitors_storage", AEParts.STORAGE_MONITOR,
                AEParts.LEVEL_EMITTER, ConventionTags.ILLUMINATED_PANEL);
        skyStoneShapeless(consumer, "network/parts/terminals_crafting", AEParts.CRAFTING_TERMINAL,
                AEParts.TERMINAL, Items.CRAFTING_TABLE, AEItems.CALCULATION_PROCESSOR);
        skyStoneShapeless(consumer, "network/parts/terminals_pattern_encoding", AEParts.PATTERN_ENCODING_TERMINAL,
                AEParts.CRAFTING_TERMINAL, AEItems.ENGINEERING_PROCESSOR);
    }

    /**
     * Adds the sky stone version of a recipe that upgrades one block or part into another.
     *
     * @param baseRecipeId The id of the recipe for the regular variants.
     * @param result       The regular variant of the result.
     * @param upgraded     The regular variant of the block or part being upgraded.
     * @param ingredients  Other ingredients ({@link ItemLike} or item {@link TagKey}), which are used as-is.
     */
    @SuppressWarnings("unchecked")
    private void skyStoneShapeless(RecipeOutput consumer, String baseRecipeId, ItemLike result, ItemLike upgraded,
            Object... ingredients) {
        var skyStoneResult = appeng.core.definitions.SkyStoneVariants.getSkyStoneVariant(result);
        var skyStoneUpgraded = appeng.core.definitions.SkyStoneVariants.getSkyStoneVariant(upgraded);

        var builder = ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, skyStoneResult).requires(skyStoneUpgraded);
        for (var ingredient : ingredients) {
            if (ingredient instanceof ItemLike itemLike) {
                builder.requires(itemLike);
            } else {
                builder.requires((TagKey<Item>) ingredient);
            }
        }

        var lastSlash = baseRecipeId.lastIndexOf('/');
        var recipeId = baseRecipeId.substring(0, lastSlash + 1) + "sky_stone_"
                + baseRecipeId.substring(lastSlash + 1);
        builder.unlockedBy("has_upgraded", has(skyStoneUpgraded))
                .save(consumer, AppEng.makeId(recipeId));
    }

    private void portableCell(RecipeOutput consumer, ItemDefinition<PortableCellItem> cell) {
        ItemDefinition<?> housing;
        if (cell.get().getKeyType() == AEKeyType.items()) {
            housing = AEItems.ITEM_CELL_HOUSINGS.get(cell.get().getTier().unit());
        } else if (cell.get().getKeyType() == AEKeyType.fluids()) {
            housing = AEItems.FLUID_CELL_HOUSINGS.get(cell.get().getTier().unit());
        } else {
            throw new RuntimeException("No housing known for " + cell.get().getKeyType());
        }

        var component = cell.get().getTier().componentSupplier().get();
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, cell)
                .requires(ConventionTags.ME_CHEST)
                .requires(component)
                .requires(ConventionTags.ENERGY_CELL)
                .requires(housing)
                .unlockedBy("has_" + housing.id().getPath(), has(housing))
                .unlockedBy("has_energy_cell", has(AEBlocks.ENERGY_CELL))
                .save(consumer, cell.get().getRecipeId());
    }

    private void wirelessTerminalRecipes(RecipeOutput consumer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.WIRELESS_PATTERN_ENCODING_TERMINAL)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', AEItems.WIRELESS_RECEIVER)
                .define('b', AEParts.PATTERN_ENCODING_TERMINAL)
                .define('c', ConventionTags.DENSE_ENERGY_CELL)
                .unlockedBy("has_terminal", has(AEParts.PATTERN_ENCODING_TERMINAL))
                .unlockedBy("has_wireless_receiver", has(AEItems.WIRELESS_RECEIVER))
                .save(consumer, AppEng.makeId("network/wireless_pattern_encoding_terminal"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.WIRELESS_PATTERN_ACCESS_TERMINAL)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', AEItems.WIRELESS_RECEIVER)
                .define('b', AEParts.PATTERN_ACCESS_TERMINAL)
                .define('c', ConventionTags.DENSE_ENERGY_CELL)
                .unlockedBy("has_terminal", has(AEParts.PATTERN_ACCESS_TERMINAL))
                .unlockedBy("has_wireless_receiver", has(AEItems.WIRELESS_RECEIVER))
                .save(consumer, AppEng.makeId("network/wireless_pattern_access_terminal"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.WIRELESS_FILTER_TERMINAL)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', AEItems.WIRELESS_RECEIVER)
                .define('b', AEParts.FILTER_TERMINAL)
                .define('c', ConventionTags.DENSE_ENERGY_CELL)
                .unlockedBy("has_terminal", has(AEParts.FILTER_TERMINAL))
                .unlockedBy("has_wireless_receiver", has(AEItems.WIRELESS_RECEIVER))
                .save(consumer, AppEng.makeId("network/wireless_filter_terminal"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.WIRELESS_DRIVE_TERMINAL)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', AEItems.WIRELESS_RECEIVER)
                .define('b', AEParts.DRIVE_TERMINAL)
                .define('c', ConventionTags.DENSE_ENERGY_CELL)
                .unlockedBy("has_terminal", has(AEParts.DRIVE_TERMINAL))
                .unlockedBy("has_wireless_receiver", has(AEItems.WIRELESS_RECEIVER))
                .save(consumer, AppEng.makeId("network/wireless_drive_terminal"));
        SpecialRecipeBuilder.special(UniversalTerminalRecipe::new)
                .save(consumer, AppEng.makeId("network/universal_wireless_terminal"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.QUANTUM_BRIDGE_CARD)
                .pattern("a a")
                .pattern(" b ")
                .pattern("aca")
                .define('a', AEBlocks.QUANTUM_RING)
                .define('b', AEItems.ADVANCED_CARD)
                .define('c', AEBlocks.QUANTUM_LINK)
                .unlockedBy("has_quantum_ring", has(AEBlocks.QUANTUM_RING))
                .save(consumer, AppEng.makeId("materials/quantum_bridge_card"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.INFINITE_RANGE_CARD)
                .pattern("bnb")
                .pattern("rar")
                .pattern("bnb")
                .define('b', AEItems.WIRELESS_BOOSTER)
                .define('n', Items.NETHER_STAR)
                .define('r', AEItems.WIRELESS_RECEIVER)
                .define('a', AEItems.ADVANCED_CARD)
                .unlockedBy("has_wireless_receiver", has(AEItems.WIRELESS_RECEIVER))
                .save(consumer, AppEng.makeId("materials/infinite_range_card"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.DIMENSIONAL_CARD)
                .pattern("ses")
                .pattern("nin")
                .pattern("ses")
                .define('s', AEItems.SINGULARITY)
                .define('e', Items.NETHER_STAR)
                .define('n', Items.NETHERITE_INGOT)
                .define('i', AEItems.INFINITE_RANGE_CARD)
                .unlockedBy("has_infinite_range_card", has(AEItems.INFINITE_RANGE_CARD))
                .save(consumer, AppEng.makeId("materials/dimensional_card"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.MAGNET_CARD)
                .pattern("abc")
                .pattern("ded")
                .pattern("ddd")
                .define('a', Items.REDSTONE_BLOCK)
                .define('b', AEParts.ANNIHILATION_PLANE)
                .define('c', Items.LAPIS_BLOCK)
                .define('d', Items.IRON_BLOCK)
                .define('e', AEItems.ADVANCED_CARD)
                .unlockedBy("has_advanced_card", has(AEItems.ADVANCED_CARD))
                .save(consumer, AppEng.makeId("materials/magnet_card"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.IMPORT_CARD)
                .pattern("ere")
                .pattern("xra")
                .pattern("crc")
                .define('x', AEParts.IMPORT_BUS)
                .define('r', Items.REDSTONE_BLOCK)
                .define('a', AEItems.ADVANCED_CARD)
                .define('c', AEItems.CALCULATION_PROCESSOR)
                .define('e', AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_advanced_card", has(AEItems.ADVANCED_CARD))
                .save(consumer, AppEng.makeId("materials/import_card"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.EXPORT_CARD)
                .pattern("ere")
                .pattern("xra")
                .pattern("crc")
                .define('x', AEParts.EXPORT_BUS)
                .define('r', Items.REDSTONE_BLOCK)
                .define('a', AEItems.ADVANCED_CARD)
                .define('c', AEItems.CALCULATION_PROCESSOR)
                .define('e', AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_advanced_card", has(AEItems.ADVANCED_CARD))
                .save(consumer, AppEng.makeId("materials/export_card"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.FEEDING_CARD)
                .requires(AEItems.ADVANCED_CARD)
                .requires(Items.GOLDEN_CARROT)
                .unlockedBy("has_advanced_card", has(AEItems.ADVANCED_CARD))
                .save(consumer, AppEng.makeId("materials/feeding_card"));
    }

    private void addSpatialCells(RecipeOutput consumer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.SPATIAL_2_CELL_COMPONENT)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', ConventionTags.GLOWSTONE)
                .define('b', AEItems.FLUIX_PEARL)
                .define('c', AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_engineering_processor", has(AEItems.ENGINEERING_PROCESSOR))
                .unlockedBy("has_fluix_pearl", has(AEItems.FLUIX_PEARL))
                .save(consumer, AppEng.makeId("network/cells/spatial_components"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.SPATIAL_16_CELL_COMPONENT)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', ConventionTags.GLOWSTONE)
                .define('b', AEItems.SPATIAL_2_CELL_COMPONENT)
                .define('c', AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_2_cubed_spatial_cell_component", has(AEItems.SPATIAL_2_CELL_COMPONENT))
                .save(consumer, AppEng.makeId("network/cells/spatial_components_0"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.SPATIAL_128_CELL_COMPONENT)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', ConventionTags.GLOWSTONE)
                .define('b', AEItems.SPATIAL_16_CELL_COMPONENT)
                .define('c', AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_16_cubed_spatial_cell_component", has(AEItems.SPATIAL_16_CELL_COMPONENT))
                .save(consumer, AppEng.makeId("network/cells/spatial_components_1"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.SPATIAL_CELL2)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.SPATIAL_2_CELL_COMPONENT)
                .define('d', ConventionTags.IRON_INGOT)
                .unlockedBy("has_2_cubed_spatial_cell_component", has(AEItems.SPATIAL_2_CELL_COMPONENT))
                .save(consumer, AppEng.makeId("network/cells/spatial_storage_cell_2_cubed"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.SPATIAL_CELL2)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.SPATIAL_2_CELL_COMPONENT)
                .unlockedBy("has_2_cubed_spatial_cell_component", has(AEItems.SPATIAL_2_CELL_COMPONENT))
                .save(consumer, AppEng.makeId("network/cells/spatial_storage_cell_2_cubed_storage"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.SPATIAL_CELL16)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.SPATIAL_16_CELL_COMPONENT)
                .define('d', ConventionTags.IRON_INGOT)
                .unlockedBy("has_16_cubed_spatial_cell_component", has(AEItems.SPATIAL_16_CELL_COMPONENT))
                .save(consumer, AppEng.makeId("network/cells/spatial_storage_cell_16_cubed"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.SPATIAL_CELL16)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.SPATIAL_16_CELL_COMPONENT)
                .unlockedBy("has_16_cubed_spatial_cell_component", has(AEItems.SPATIAL_16_CELL_COMPONENT))
                .save(consumer, AppEng.makeId("network/cells/spatial_storage_cell_16_cubed_storage"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.SPATIAL_CELL128)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.SPATIAL_128_CELL_COMPONENT)
                .define('d', ConventionTags.IRON_INGOT)
                .unlockedBy("has_128_cubed_spatial_cell_component", has(AEItems.SPATIAL_128_CELL_COMPONENT))
                .save(consumer, AppEng.makeId("network/cells/spatial_storage_cell_128_cubed"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.SPATIAL_CELL128)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.SPATIAL_128_CELL_COMPONENT)
                .unlockedBy("has_128_cubed_spatial_cell_component", has(AEItems.SPATIAL_128_CELL_COMPONENT))
                .save(consumer, AppEng.makeId("network/cells/spatial_storage_cell_128_cubed_storage"));
    }

    /**
     * Presses, components, cells and crafting storage of the tiers above 256k. There are five sizes per processor.
     */
    private void addHighTiers(RecipeOutput consumer) {
        var processors = List.of(AEItems.MILLION_PROCESSOR, AEItems.BILLION_PROCESSOR, AEItems.TRILLION_PROCESSOR,
                AEItems.QUINTILLION_PROCESSOR);
        var presses = List.of(AEItems.MILLION_PROCESSOR_PRESS, AEItems.BILLION_PROCESSOR_PRESS,
                AEItems.TRILLION_PROCESSOR_PRESS, AEItems.QUINTILLION_PROCESSOR_PRESS);
        var dusts = List.of(AEItems.FLUIX_DUST, AEItems.ENDER_DUST, AEItems.MATTER_BALL, AEItems.SINGULARITY);

        ItemDefinition<?> previousComponent = AEItems.CELL_COMPONENT_256K;
        ItemDefinition<?> previousProcessor = AEItems.ENGINEERING_PROCESSOR;

        for (int i = 0; i < AEItems.HIGH_TIERS.size(); i++) {
            var tier = AEItems.HIGH_TIERS.get(i);
            var group = i / 5;
            var processor = processors.get(group);
            var size = tier.tier().idSuffix();

            // The first press of each processor is crafted, further ones are copied in the inscriber
            if (i % 5 == 0) {
                var press = presses.get(group);
                ShapedRecipeBuilder.shaped(RecipeCategory.MISC, press)
                        .pattern("bpb")
                        .pattern("pcp")
                        .pattern("bpb")
                        .define('b', Items.IRON_BLOCK)
                        .define('p', previousProcessor)
                        .define('c', previousComponent)
                        .unlockedBy("has_previous_component", has(previousComponent))
                        .save(consumer, AppEng.makeId("materials/" + press.id().getPath()));
                previousProcessor = processor;
            }

            var component = tier.component();
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, component)
                    .pattern("aba")
                    .pattern("cdc")
                    .pattern("aca")
                    .define('a', dusts.get(group))
                    .define('b', processor)
                    .define('c', previousComponent)
                    .define('d', AEBlocks.QUARTZ_GLASS)
                    .unlockedBy("has_previous_component", has(previousComponent))
                    .save(consumer,
                            AppEng.makeId("network/cells/item_storage_components_cell_" + size + "_part"));
            previousComponent = component;

            var itemHousing = AEItems.ITEM_CELL_HOUSINGS.get(tier.tier().unit());
            var fluidHousing = AEItems.FLUID_CELL_HOUSINGS.get(tier.tier().unit());
            highCell(consumer, tier.itemCell(), component, itemHousing, "item_storage_cell_" + size);
            highCell(consumer, tier.fluidCell(), component, fluidHousing, "fluid_storage_cell_" + size);
            highTypelessCell(consumer, tier.typelessItemCell(), component, itemHousing,
                    "typeless_item_storage_cell_" + size);
            highTypelessCell(consumer, tier.typelessFluidCell(), component, fluidHousing,
                    "typeless_fluid_storage_cell_" + size);
            portableCell(consumer, tier.portableItemCell());
            portableCell(consumer, tier.portableFluidCell());

            ShapelessRecipeBuilder
                    .shapeless(RecipeCategory.MISC, AEBlocks.HIGH_CRAFTING_STORAGE.get(tier.tier()))
                    .requires(AEBlocks.CRAFTING_UNIT)
                    .requires(component)
                    .unlockedBy("has_crafting_unit", has(AEBlocks.CRAFTING_UNIT))
                    .save(consumer, AppEng.makeId("network/crafting/" + size + "_cpu_crafting_storage"));
        }
    }

    private record HousingUpgrade(Ingredient corner, ItemLike side, ItemLike processor) {
    }

    /**
     * Makes the housing of each unit from the one before it. The costs grow with the units, like those of the
     * components.
     */
    private void addHousingUpgrades(RecipeOutput consumer, Collection<ItemDefinition<MaterialItem>> housings,
            ItemLike material) {
        var upgrades = List.of(
                new HousingUpgrade(Ingredient.of(AEBlocks.SKY_STONE_BLOCK), AEItems.FLUIX_DUST,
                        AEItems.MILLION_PROCESSOR),
                new HousingUpgrade(Ingredient.of(Tags.Items.GEMS_DIAMOND), AEItems.ENDER_DUST,
                        AEItems.BILLION_PROCESSOR),
                new HousingUpgrade(Ingredient.of(Tags.Items.INGOTS_NETHERITE), AEItems.MATTER_BALL,
                        AEItems.TRILLION_PROCESSOR),
                new HousingUpgrade(Ingredient.of(Items.NETHER_STAR), AEItems.SINGULARITY,
                        AEItems.QUINTILLION_PROCESSOR));
        var sizes = List.copyOf(housings);
        for (int i = 0; i < upgrades.size(); i++) {
            var upgrade = upgrades.get(i);
            var housing = sizes.get(i + 1);
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, housing)
                    .pattern("cpc")
                    .pattern("shs")
                    .pattern("cmc")
                    .define('c', upgrade.corner())
                    .define('p', upgrade.processor())
                    .define('s', upgrade.side())
                    .define('h', sizes.get(i))
                    .define('m', material)
                    .unlockedBy("has_processor", has(upgrade.processor()))
                    .save(consumer, AppEng.makeId("network/cells/" + housing.id().getPath()));
        }
    }

    private void highCell(RecipeOutput consumer, ItemDefinition<?> cell, ItemDefinition<?> component,
            ItemDefinition<?> housing, String name) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, cell)
                .requires(housing)
                .requires(component)
                .unlockedBy("has_component", has(component))
                .save(consumer, AppEng.makeId("network/cells/" + name + "_storage"));
    }

    private void highTypelessCell(RecipeOutput consumer, ItemDefinition<?> cell, ItemDefinition<?> component,
            ItemDefinition<?> housing, String name) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, cell)
                .requires(housing)
                .requires(component)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_component", has(component))
                .save(consumer, AppEng.makeId("network/cells/" + name + "_storage"));
        consumer.accept(AppEng.makeId("upgrade/" + name + "_disassembly"),
                new StorageCellDisassemblyRecipe(cell.asItem(),
                        List.of(component.stack(), AEItems.ENGINEERING_PROCESSOR.stack(), housing.stack())),
                null);
    }

    /**
     * The typeless cells are crafted like the AE2 cells, with an engineering processor in the bottom row.
     */
    private void shapedTypelessCell(RecipeOutput consumer, ItemLike cell, ItemLike component, boolean fluid,
            String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, cell)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ded")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', component)
                .define('d', fluid ? ConventionTags.COPPER_INGOT : ConventionTags.IRON_INGOT)
                .define('e', AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_component", has(component))
                .save(consumer, AppEng.makeId("network/cells/" + name));
    }

    private void addItemCells(RecipeOutput consumer) {
        var components = List.of(AEItems.CELL_COMPONENT_1K, AEItems.CELL_COMPONENT_4K, AEItems.CELL_COMPONENT_16K,
                AEItems.CELL_COMPONENT_64K, AEItems.CELL_COMPONENT_256K);
        var itemCells = List.of(AEItems.TYPELESS_ITEM_CELL_1K, AEItems.TYPELESS_ITEM_CELL_4K,
                AEItems.TYPELESS_ITEM_CELL_16K, AEItems.TYPELESS_ITEM_CELL_64K, AEItems.TYPELESS_ITEM_CELL_256K);
        var fluidCells = List.of(AEItems.TYPELESS_FLUID_CELL_1K, AEItems.TYPELESS_FLUID_CELL_4K,
                AEItems.TYPELESS_FLUID_CELL_16K, AEItems.TYPELESS_FLUID_CELL_64K, AEItems.TYPELESS_FLUID_CELL_256K);
        for (int i = 0; i < components.size(); i++) {
            shapedTypelessCell(consumer, itemCells.get(i), components.get(i), false,
                    itemCells.get(i).id().getPath());
            shapedTypelessCell(consumer, fluidCells.get(i), components.get(i), true,
                    fluidCells.get(i).id().getPath());
        }

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CELL_COMPONENT_1K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', ConventionTags.REDSTONE)
                .define('b', ConventionTags.ALL_CERTUS_QUARTZ)
                .define('c', AEItems.LOGIC_PROCESSOR)
                .unlockedBy("has_logic_processor", has(AEItems.LOGIC_PROCESSOR))
                .save(consumer, AppEng.makeId("network/cells/item_storage_components_cell_1k_part"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CELL_COMPONENT_4K)
                .pattern("aba")
                .pattern("cdc")
                .pattern("aca")
                .define('a', ConventionTags.REDSTONE)
                .define('b', AEItems.CALCULATION_PROCESSOR)
                .define('c', AEItems.CELL_COMPONENT_1K)
                .define('d', AEBlocks.QUARTZ_GLASS)
                .unlockedBy("has_cell_component_1k", has(AEItems.CELL_COMPONENT_1K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_components_cell_4k_part"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CELL_COMPONENT_16K)
                .pattern("aba")
                .pattern("cdc")
                .pattern("aca")
                .define('a', ConventionTags.GLOWSTONE)
                .define('b', AEItems.CALCULATION_PROCESSOR)
                .define('c', AEItems.CELL_COMPONENT_4K)
                .define('d', AEBlocks.QUARTZ_GLASS)
                .unlockedBy("has_cell_component_4k", has(AEItems.CELL_COMPONENT_4K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_components_cell_16k_part"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CELL_COMPONENT_64K)
                .pattern("aba")
                .pattern("cdc")
                .pattern("aca")
                .define('a', ConventionTags.GLOWSTONE)
                .define('b', AEItems.CALCULATION_PROCESSOR)
                .define('c', AEItems.CELL_COMPONENT_16K)
                .define('d', AEBlocks.QUARTZ_GLASS)
                .unlockedBy("has_cell_component_16k", has(AEItems.CELL_COMPONENT_16K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_components_cell_64k_part"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CELL_COMPONENT_256K)
                .pattern("aba")
                .pattern("cdc")
                .pattern("aca")
                .define('a', ConventionTags.SKY_STONE_DUST)
                .define('b', AEItems.CALCULATION_PROCESSOR)
                .define('c', AEItems.CELL_COMPONENT_64K)
                .define('d', AEBlocks.QUARTZ_GLASS)
                .unlockedBy("has_cell_component_64k", has(AEItems.CELL_COMPONENT_64K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_components_cell_256k_part"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_ITEM_CELL_1K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_1K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_1k", has(AEItems.CELL_COMPONENT_1K))
                .save(consumer, AppEng.makeId("network/cells/typeless_item_storage_cell_1k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_item_storage_cell_1k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_ITEM_CELL_1K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_1K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.ITEM_CELL_HOUSING.stack())),
                null);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_ITEM_CELL_4K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_4K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_4k", has(AEItems.CELL_COMPONENT_4K))
                .save(consumer, AppEng.makeId("network/cells/typeless_item_storage_cell_4k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_item_storage_cell_4k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_ITEM_CELL_4K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_4K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.ITEM_CELL_HOUSING.stack())),
                null);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_ITEM_CELL_16K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_16K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_16k", has(AEItems.CELL_COMPONENT_16K))
                .save(consumer, AppEng.makeId("network/cells/typeless_item_storage_cell_16k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_item_storage_cell_16k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_ITEM_CELL_16K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_16K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.ITEM_CELL_HOUSING.stack())),
                null);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_ITEM_CELL_64K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_64K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_64k", has(AEItems.CELL_COMPONENT_64K))
                .save(consumer, AppEng.makeId("network/cells/typeless_item_storage_cell_64k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_item_storage_cell_64k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_ITEM_CELL_64K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_64K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.ITEM_CELL_HOUSING.stack())),
                null);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_ITEM_CELL_256K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_256K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_256k", has(AEItems.CELL_COMPONENT_256K))
                .save(consumer, AppEng.makeId("network/cells/typeless_item_storage_cell_256k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_item_storage_cell_256k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_ITEM_CELL_256K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_256K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.ITEM_CELL_HOUSING.stack())),
                null);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_FLUID_CELL_1K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_1K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_1k", has(AEItems.CELL_COMPONENT_1K))
                .save(consumer, AppEng.makeId("network/cells/typeless_fluid_storage_cell_1k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_fluid_storage_cell_1k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_FLUID_CELL_1K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_1K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.FLUID_CELL_HOUSING.stack())),
                null);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_FLUID_CELL_4K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_4K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_4k", has(AEItems.CELL_COMPONENT_4K))
                .save(consumer, AppEng.makeId("network/cells/typeless_fluid_storage_cell_4k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_fluid_storage_cell_4k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_FLUID_CELL_4K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_4K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.FLUID_CELL_HOUSING.stack())),
                null);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_FLUID_CELL_16K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_16K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_16k", has(AEItems.CELL_COMPONENT_16K))
                .save(consumer, AppEng.makeId("network/cells/typeless_fluid_storage_cell_16k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_fluid_storage_cell_16k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_FLUID_CELL_16K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_16K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.FLUID_CELL_HOUSING.stack())),
                null);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_FLUID_CELL_64K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_64K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_64k", has(AEItems.CELL_COMPONENT_64K))
                .save(consumer, AppEng.makeId("network/cells/typeless_fluid_storage_cell_64k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_fluid_storage_cell_64k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_FLUID_CELL_64K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_64K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.FLUID_CELL_HOUSING.stack())),
                null);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.TYPELESS_FLUID_CELL_256K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_256K)
                .requires(AEItems.ENGINEERING_PROCESSOR)
                .unlockedBy("has_cell_component_256k", has(AEItems.CELL_COMPONENT_256K))
                .save(consumer, AppEng.makeId("network/cells/typeless_fluid_storage_cell_256k_storage"));
        consumer.accept(AppEng.makeId("upgrade/typeless_fluid_storage_cell_256k_disassembly"),
                new StorageCellDisassemblyRecipe(AEItems.TYPELESS_FLUID_CELL_256K.asItem(),
                        List.of(AEItems.CELL_COMPONENT_256K.stack(), AEItems.ENGINEERING_PROCESSOR.stack(),
                                AEItems.FLUID_CELL_HOUSING.stack())),
                null);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEBlocks.FLAWLESS_BUDDING_QUARTZ)
                .pattern("cnc")
                .pattern("qfq")
                .pattern("cqc")
                .define('c', AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED)
                .define('n', Items.NETHER_STAR)
                .define('q', AEBlocks.QUARTZ_BLOCK)
                .define('f', AEBlocks.FLAWED_BUDDING_QUARTZ)
                .unlockedBy("has_flawed_budding_quartz", has(AEBlocks.FLAWED_BUDDING_QUARTZ))
                .save(consumer, AppEng.makeId("decorative/flawless_budding_quartz"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ITEM_CELL_1K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ded")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_1K)
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_1k", has(AEItems.CELL_COMPONENT_1K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_1k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.ITEM_CELL_1K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_1K)
                .unlockedBy("has_cell_component_1k", has(AEItems.CELL_COMPONENT_1K))
                .unlockedBy("has_item_cell_housing", has(AEItems.ITEM_CELL_HOUSING))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_1k_storage"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ITEM_CELL_4K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ded")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_4K)
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_4k", has(AEItems.CELL_COMPONENT_4K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_4k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.ITEM_CELL_4K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_4K)
                .unlockedBy("has_cell_component_4k", has(AEItems.CELL_COMPONENT_4K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_4k_storage"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ITEM_CELL_16K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ded")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_16K)
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_16k", has(AEItems.CELL_COMPONENT_16K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_16k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.ITEM_CELL_16K)
                .requires(AEItems.CELL_COMPONENT_16K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .unlockedBy("has_cell_component_16k", has(AEItems.CELL_COMPONENT_16K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_16k_storage"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ITEM_CELL_64K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ded")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_64K)
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_64k", has(AEItems.CELL_COMPONENT_64K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_64k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.ITEM_CELL_64K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_64K)
                .unlockedBy("has_cell_component_64k", has(AEItems.CELL_COMPONENT_64K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_64k_storage"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.ITEM_CELL_256K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ded")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_256K)
                .define('d', ConventionTags.IRON_INGOT)
                .define('e', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_256k", has(AEItems.CELL_COMPONENT_256K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_256k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.ITEM_CELL_256K)
                .requires(AEItems.ITEM_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_256K)
                .unlockedBy("has_cell_component_256k", has(AEItems.CELL_COMPONENT_256K))
                .save(consumer, AppEng.makeId("network/cells/item_storage_cell_256k_storage"));
    }

    private void addFluidCells(RecipeOutput consumer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.FLUID_CELL_1K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_1K)
                .define('d', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_1k", has(AEItems.CELL_COMPONENT_1K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_1k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.FLUID_CELL_1K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_1K)
                .unlockedBy("has_item_cell_housing", has(AEItems.FLUID_CELL_HOUSING))
                .unlockedBy("has_cell_component_1k", has(AEItems.CELL_COMPONENT_1K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_1k_storage"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.FLUID_CELL_4K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_4K)
                .define('d', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_4k", has(AEItems.CELL_COMPONENT_4K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_4k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.FLUID_CELL_4K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_4K)
                .unlockedBy("has_cell_component_4k", has(AEItems.CELL_COMPONENT_4K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_4k_storage"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.FLUID_CELL_16K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_16K)
                .define('d', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_16k", has(AEItems.CELL_COMPONENT_16K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_16k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.FLUID_CELL_16K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_16K)
                .unlockedBy("has_cell_component_16k", has(AEItems.CELL_COMPONENT_16K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_16k_storage"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.FLUID_CELL_64K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_64K)
                .define('d', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_64k", has(AEItems.CELL_COMPONENT_64K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_64k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.FLUID_CELL_64K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_64K)
                .unlockedBy("has_cell_component_64k", has(AEItems.CELL_COMPONENT_64K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_64k_storage"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.FLUID_CELL_256K)
                .pattern("aba")
                .pattern("bcb")
                .pattern("ddd")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', AEItems.CELL_COMPONENT_256K)
                .define('d', ConventionTags.COPPER_INGOT)
                .unlockedBy("has_cell_component_256k", has(AEItems.CELL_COMPONENT_256K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_256k"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.FLUID_CELL_256K)
                .requires(AEItems.FLUID_CELL_HOUSING)
                .requires(AEItems.CELL_COMPONENT_256K)
                .unlockedBy("has_cell_component_256k", has(AEItems.CELL_COMPONENT_256K))
                .save(consumer, AppEng.makeId("network/cells/fluid_storage_cell_256k_storage"));
    }

    private void addQuartzTools(RecipeOutput consumer) {
        // Certus Quartz Vanilla-Like Tools
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_AXE)
                .pattern("aa")
                .pattern("ab")
                .pattern(" b")
                .define('a', ConventionTags.CERTUS_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_certus_quartz", has(ConventionTags.CERTUS_QUARTZ))
                .save(consumer, AppEng.makeId("tools/certus_quartz_axe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_HOE)
                .pattern("aa")
                .pattern(" b")
                .pattern(" b")
                .define('a', ConventionTags.CERTUS_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_certus_quartz", has(ConventionTags.CERTUS_QUARTZ))
                .save(consumer, AppEng.makeId("tools/certus_quartz_hoe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_PICK)
                .pattern("aaa")
                .pattern(" b ")
                .pattern(" b ")
                .define('a', ConventionTags.CERTUS_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_certus_quartz", has(ConventionTags.CERTUS_QUARTZ))
                .save(consumer, AppEng.makeId("tools/certus_quartz_pickaxe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_SHOVEL)
                .pattern("a")
                .pattern("b")
                .pattern("b")
                .define('a', ConventionTags.CERTUS_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_certus_quartz", has(ConventionTags.CERTUS_QUARTZ))
                .save(consumer, AppEng.makeId("tools/certus_quartz_spade"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_SWORD)
                .pattern("a")
                .pattern("a")
                .pattern("b")
                .define('a', ConventionTags.CERTUS_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_certus_quartz", has(ConventionTags.CERTUS_QUARTZ))
                .save(consumer, AppEng.makeId("tools/certus_quartz_sword"));

        // Nether Quartz Vanilla-Like Tools
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.NETHER_QUARTZ_AXE)
                .pattern("aa")
                .pattern("ab")
                .pattern(" b")
                .define('a', ConventionTags.NETHER_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_nether_quartz", has(ConventionTags.NETHER_QUARTZ))
                .save(consumer, AppEng.makeId("tools/nether_quartz_axe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.NETHER_QUARTZ_HOE)
                .pattern("aa")
                .pattern(" b")
                .pattern(" b")
                .define('a', ConventionTags.NETHER_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_nether_quartz", has(ConventionTags.NETHER_QUARTZ))
                .save(consumer, AppEng.makeId("tools/nether_quartz_hoe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.NETHER_QUARTZ_PICK)
                .pattern("aaa")
                .pattern(" b ")
                .pattern(" b ")
                .define('a', ConventionTags.NETHER_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_nether_quartz", has(ConventionTags.NETHER_QUARTZ))
                .save(consumer, AppEng.makeId("tools/nether_quartz_pickaxe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.NETHER_QUARTZ_SHOVEL)
                .pattern("a")
                .pattern("b")
                .pattern("b")
                .define('a', ConventionTags.NETHER_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_nether_quartz", has(ConventionTags.NETHER_QUARTZ))
                .save(consumer, AppEng.makeId("tools/nether_quartz_spade"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.NETHER_QUARTZ_SWORD)
                .pattern("a")
                .pattern("a")
                .pattern("b")
                .define('a', ConventionTags.NETHER_QUARTZ)
                .define('b', ConventionTags.WOOD_STICK)
                .unlockedBy("has_nether_quartz", has(ConventionTags.NETHER_QUARTZ))
                .save(consumer, AppEng.makeId("tools/nether_quartz_sword"));

        // Knives
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_KNIFE)
                .pattern("  a")
                .pattern("ba ")
                .pattern("cc ")
                .define('a', ConventionTags.WOOD_STICK)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', ConventionTags.CERTUS_QUARTZ)
                .unlockedBy("has_certus_quartz", has(ConventionTags.CERTUS_QUARTZ))
                .save(consumer, AppEng.makeId("tools/certus_quartz_cutting_knife"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.NETHER_QUARTZ_KNIFE)
                .pattern("  a")
                .pattern("ba ")
                .pattern("cc ")
                .define('a', ConventionTags.WOOD_STICK)
                .define('b', ConventionTags.IRON_INGOT)
                .define('c', ConventionTags.NETHER_QUARTZ)
                .unlockedBy("has_nether_quartz", has(ConventionTags.NETHER_QUARTZ))
                .save(consumer, AppEng.makeId("tools/nether_quartz_cutting_knife"));

        // Wrenches
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.CERTUS_QUARTZ_WRENCH)
                .pattern("a a")
                .pattern(" a ")
                .pattern("a a")
                .define('a', ConventionTags.CERTUS_QUARTZ)
                .unlockedBy("has_certus_quartz", has(ConventionTags.CERTUS_QUARTZ))
                .save(consumer, AppEng.makeId("tools/certus_quartz_wrench"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.NETHER_QUARTZ_WRENCH)
                .pattern("a a")
                .pattern(" a ")
                .pattern("a a")
                .define('a', ConventionTags.NETHER_QUARTZ)
                .unlockedBy("has_nether_quartz", has(ConventionTags.NETHER_QUARTZ))
                .save(consumer, AppEng.makeId("tools/nether_quartz_wrench"));

        // Smithing pattern for fluix tools
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEItems.FLUIX_UPGRADE_SMITHING_TEMPLATE)
                .requires(Items.PAPER)
                .requires(ConventionTags.FLUIX_CRYSTAL)
                .unlockedBy("has_fluix_crystal", has(ConventionTags.FLUIX_CRYSTAL))
                .save(consumer, AppEng.makeId("tools/fluix_upgrade_smithing_template"));
    }

    // ====================================================
    // recipes/network/cables
    // ====================================================
    private static void addCables(RecipeOutput consumer) {
        for (var color : AEColor.VALID_COLORS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.COVERED_CABLE.item(color), 8)
                    .pattern("aaa")
                    .pattern("aba")
                    .pattern("aaa")
                    .define('a', AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT))
                    .define('b', ConventionTags.dye(color.dye))
                    .unlockedBy("has_fluix_covered_cable", has(AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT)))
                    .save(consumer, AppEng.makeId("network/cables/covered_" + color.registryPrefix));
        }
        // Remove color from any colored cable
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT))
                .requires(tagExcept(ConventionTags.COVERED_CABLE, AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT)))
                .requires(ConventionTags.CAN_REMOVE_COLOR)
                .unlockedBy("has_covered_cable", has(ConventionTags.COVERED_CABLE))
                .save(consumer, AppEng.makeId("network/cables/covered_fluix_clean"));
        // Craft the actual colored cable initially
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT))
                .requires(ItemTags.WOOL)
                .requires(AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .unlockedBy("has_glass_cable", has(AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT)))
                .save(consumer, AppEng.makeId("network/cables/covered_fluix"));

        for (var color : AEColor.VALID_COLORS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.COVERED_DENSE_CABLE.item(color), 8)
                    .pattern("aaa")
                    .pattern("aba")
                    .pattern("aaa")
                    .define('a', AEParts.COVERED_DENSE_CABLE.item(AEColor.TRANSPARENT))
                    .define('b', ConventionTags.dye(color.dye))
                    .unlockedBy("has_fluix_covered_dense_cable",
                            has(AEParts.COVERED_DENSE_CABLE.item(AEColor.TRANSPARENT)))
                    .unlockedBy("has_dyes/black", has(ConventionTags.dye(color.dye)))
                    .save(consumer, AppEng.makeId("network/cables/dense_covered_" + color.registryPrefix));
        }
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.COVERED_DENSE_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT))
                .unlockedBy("has_fluix_covered_cable", has(AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT)))
                .save(consumer, AppEng.makeId("network/cables/dense_covered_fluix"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.COVERED_DENSE_CABLE.item(AEColor.TRANSPARENT))
                .requires(tagExcept(ConventionTags.COVERED_DENSE_CABLE,
                        AEParts.COVERED_DENSE_CABLE.item(AEColor.TRANSPARENT)))
                .requires(ConventionTags.CAN_REMOVE_COLOR)
                .unlockedBy("has_covered_dense_cable", has(ConventionTags.COVERED_DENSE_CABLE))
                .save(consumer, AppEng.makeId("network/cables/dense_covered_fluix_clean"));

        for (var color : AEColor.VALID_COLORS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.SMART_DENSE_CABLE.item(color), 8)
                    .pattern("aaa")
                    .pattern("aba")
                    .pattern("aaa")
                    .define('a', AEParts.SMART_DENSE_CABLE.item(AEColor.TRANSPARENT))
                    .define('b', ConventionTags.dye(color.dye))
                    .unlockedBy("has_dyes/black", has(ConventionTags.dye(color.dye)))
                    .unlockedBy("has_fluix_smart_dense_cable", has(AEParts.SMART_DENSE_CABLE.item(AEColor.TRANSPARENT)))
                    .save(consumer, AppEng.makeId("network/cables/dense_smart_" + color.registryPrefix));
        }
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.SMART_DENSE_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.COVERED_DENSE_CABLE.item(AEColor.TRANSPARENT))
                .requires(ConventionTags.REDSTONE)
                .requires(ConventionTags.GLOWSTONE)
                .unlockedBy("has_fluix_covered_dense_cable", has(AEParts.COVERED_DENSE_CABLE.item(AEColor.TRANSPARENT)))
                .unlockedBy("has_dusts/glowstone", has(ConventionTags.GLOWSTONE))
                .unlockedBy("has_dusts/redstone", has(ConventionTags.REDSTONE))
                .save(consumer, AppEng.makeId("network/cables/dense_smart_fluix"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.SMART_DENSE_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.SMART_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.SMART_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.SMART_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.SMART_CABLE.item(AEColor.TRANSPARENT))
                .unlockedBy("has_fluix_smart_cable", has(AEParts.SMART_CABLE.item(AEColor.TRANSPARENT)))
                .save(consumer, AppEng.makeId("network/cables/dense_smart_from_smart"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.SMART_DENSE_CABLE.item(AEColor.TRANSPARENT))
                .requires(tagExcept(ConventionTags.SMART_DENSE_CABLE,
                        AEParts.SMART_DENSE_CABLE.item(AEColor.TRANSPARENT)))
                .requires(ConventionTags.CAN_REMOVE_COLOR)
                .unlockedBy("has_smart_dense_cable", has(ConventionTags.SMART_DENSE_CABLE))
                .save(consumer, AppEng.makeId("network/cables/dense_smart_fluix_clean"));

        for (var color : AEColor.VALID_COLORS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.GLASS_CABLE.item(color), 8)
                    .pattern("aaa")
                    .pattern("aba")
                    .pattern("aaa")
                    .define('a', AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                    .define('b', ConventionTags.dye(color.dye))
                    .unlockedBy("has_dyes/black", has(ConventionTags.dye(color.dye)))
                    .unlockedBy("has_fluix_glass_cable", has(AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT)))
                    .save(consumer, AppEng.makeId("network/cables/glass_" + color.registryPrefix));
        }

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT), 4)
                .requires(AEParts.QUARTZ_FIBER)
                .requires(ConventionTags.ALL_FLUIX)
                .requires(ConventionTags.ALL_FLUIX)
                .unlockedBy("has_quartz_fiber", has(AEParts.QUARTZ_FIBER))
                .unlockedBy("has_crystals/fluix", has(ConventionTags.ALL_FLUIX))
                .save(consumer, AppEng.makeId("network/cables/glass_fluix"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT))
                .requires(tagExcept(ConventionTags.GLASS_CABLE, AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT)))
                .requires(ConventionTags.CAN_REMOVE_COLOR)
                .unlockedBy("has_glass_cable", has(ConventionTags.GLASS_CABLE))
                .save(consumer, AppEng.makeId("network/cables/glass_fluix_clean"));

        for (var color : AEColor.VALID_COLORS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEParts.SMART_CABLE.item(color), 8)
                    .pattern("aaa")
                    .pattern("aba")
                    .pattern("aaa")
                    .define('a', AEParts.SMART_CABLE.item(AEColor.TRANSPARENT))
                    .define('b', ConventionTags.dye(color.dye))
                    .unlockedBy("has_dyes/black", has(ConventionTags.dye(color.dye)))
                    .unlockedBy("has_fluix_smart_cable", has(AEParts.SMART_CABLE.item(AEColor.TRANSPARENT)))
                    .save(consumer, AppEng.makeId("network/cables/smart_" + color.registryPrefix));
        }

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.SMART_CABLE.item(AEColor.TRANSPARENT))
                .requires(AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT))
                .requires(ConventionTags.REDSTONE)
                .requires(ConventionTags.GLOWSTONE)
                .unlockedBy("has_dusts/redstone", has(ConventionTags.REDSTONE))
                .unlockedBy("has_dusts/glowstone", has(ConventionTags.GLOWSTONE))
                .unlockedBy("has_fluix_covered_cable", has(AEParts.COVERED_CABLE.item(AEColor.TRANSPARENT)))
                .save(consumer, AppEng.makeId("network/cables/smart_fluix"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AEParts.SMART_CABLE.item(AEColor.TRANSPARENT))
                .requires(tagExcept(ConventionTags.SMART_CABLE, AEParts.SMART_CABLE.item(AEColor.TRANSPARENT)))
                .requires(ConventionTags.CAN_REMOVE_COLOR)
                .unlockedBy("has_smart_cable", has(ConventionTags.SMART_CABLE))
                .save(consumer, AppEng.makeId("network/cables/smart_fluix_clean"));

        addTieredCable(consumer, AEParts.SUPER_DENSE_CABLE, ConventionTags.SUPER_DENSE_CABLE,
                AEParts.SMART_DENSE_CABLE, 4);
        addTieredCable(consumer, AEParts.HYPER_DENSE_CABLE, ConventionTags.HYPER_DENSE_CABLE,
                AEParts.SUPER_DENSE_CABLE, 2);
        addTieredCable(consumer, AEParts.ULTRA_DENSE_CABLE, ConventionTags.ULTRA_DENSE_CABLE,
                AEParts.HYPER_DENSE_CABLE, 2);
        addTieredCable(consumer, AEParts.SUPER_SMART_CABLE, ConventionTags.SUPER_SMART_CABLE,
                AEParts.SMART_CABLE, 2);
        addTieredCable(consumer, AEParts.HYPER_SMART_CABLE, ConventionTags.HYPER_SMART_CABLE,
                AEParts.SUPER_SMART_CABLE, 2);
        addTieredCable(consumer, AEParts.ULTRA_SMART_CABLE, ConventionTags.ULTRA_SMART_CABLE,
                AEParts.HYPER_SMART_CABLE, 2);
    }

    /**
     * Recipes of an upgraded cable: the fluix one is crafted from several cables of the previous tier, and it can be
     * dyed and cleaned like any other cable.
     */
    private static void addTieredCable(RecipeOutput consumer, ColoredItemDefinition<?> cable, TagKey<Item> tag,
            ColoredItemDefinition<?> ingredient, int ingredientCount) {
        var fluix = cable.item(AEColor.TRANSPARENT);
        var name = cable.id(AEColor.TRANSPARENT).getPath().substring(AEColor.TRANSPARENT.registryPrefix.length() + 1);

        for (var color : AEColor.VALID_COLORS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, cable.item(color), 8)
                    .pattern("aaa")
                    .pattern("aba")
                    .pattern("aaa")
                    .define('a', fluix)
                    .define('b', ConventionTags.dye(color.dye))
                    .unlockedBy("has_fluix_" + name, has(fluix))
                    .save(consumer, AppEng.makeId("network/cables/" + name + "_" + color.registryPrefix));
        }

        var upgrade = ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, fluix);
        for (int i = 0; i < ingredientCount; i++) {
            upgrade.requires(ingredient.item(AEColor.TRANSPARENT));
        }
        upgrade.unlockedBy("has_ingredient", has(ingredient.item(AEColor.TRANSPARENT)))
                .save(consumer, AppEng.makeId("network/cables/" + name + "_fluix"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, fluix)
                .requires(tagExcept(tag, fluix))
                .requires(ConventionTags.CAN_REMOVE_COLOR)
                .unlockedBy("has_" + name, has(tag))
                .save(consumer, AppEng.makeId("network/cables/" + name + "_fluix_clean"));
    }

    private void addPaintBalls(RecipeOutput consumer) {
        for (var color : AEColor.VALID_COLORS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.COLORED_PAINT_BALL.item(color), 8)
                    .pattern("aaa")
                    .pattern("aba")
                    .pattern("aaa")
                    .define('a', AEItems.MATTER_BALL)
                    .define('b', ConventionTags.dye(color.dye))
                    .unlockedBy("has_matter_ball", has(AEItems.MATTER_BALL))
                    .save(consumer, AppEng.makeId("tools/paintballs_" + color.registryPrefix));

            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AEItems.COLORED_LUMEN_PAINT_BALL.item(color), 8)
                    .pattern("aaa")
                    .pattern("aba")
                    .pattern("aaa")
                    .define('a', AEItems.COLORED_PAINT_BALL.item(color))
                    .define('b', ConventionTags.GLOWSTONE)
                    .unlockedBy("has_paint_ball", has(ConventionTags.PAINT_BALLS))
                    .save(consumer, AppEng.makeId("tools/paintballs_lumen_" + color.registryPrefix));
        }
    }

    private static Ingredient tagExcept(TagKey<Item> tag, ItemLike exception) {
        return DifferenceIngredient.of(Ingredient.of(tag), Ingredient.of(exception));
    }
}
