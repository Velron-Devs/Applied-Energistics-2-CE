package appeng.core.definitions;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.stacks.AEItemKey;
import appeng.api.upgrades.Upgrades;
import appeng.block.crafting.CraftingAssemblerBlock;
import appeng.block.crafting.CraftingAssemblerType;
import appeng.blockentity.crafting.CraftingAssemblerBlockEntity;
import appeng.core.AppEng;
import appeng.core.localization.CraftingAssemblerText;
import appeng.helpers.crafting.CraftResult;
import appeng.integration.modules.extendedcrafting.CompressorPatternInputs;
import appeng.integration.modules.extendedcrafting.ExtendedRecipes;
import appeng.integration.modules.itemlists.ExtraPatternInputs;
import appeng.menu.crafting.CraftingAssemblerMenu;
import appeng.platform.LoaderInfo;

/**
 * Molecular assembler versions of the crafting tables and compressors of other mods. A machine whose mod is missing has
 * no block, except during data generation.
 */
public final class CraftingAssemblers {
    private static final Map<CraftingAssemblerType, BlockDefinition<CraftingAssemblerBlock>> BLOCKS = new EnumMap<>(
            CraftingAssemblerType.class);
    private static final Map<String, RecipeSolver> SOLVERS = new HashMap<>();

    @Nullable
    private static DeferredBlockEntityType<CraftingAssemblerBlockEntity> blockEntity;

    private CraftingAssemblers() {
    }

    /** Finds the recipe of a mod that a job stands for. */
    @FunctionalInterface
    public interface RecipeSolver {
        Optional<CraftResult> solve(Level level, CraftingAssemblerType machine, Map<AEItemKey, Long> inputs,
                ItemStack catalyst, AEItemKey output, long count);
    }

    /**
     * Adds the machines of an installed mod. Only before {@link #init()}.
     *
     * @param patternInputs see {@link ExtraPatternInputs#register}
     */
    public static void addMod(String modId, RecipeSolver solver,
            ExtraPatternInputs.Provider patternInputs) {
        SOLVERS.put(modId, solver);
        ExtraPatternInputs.register(patternInputs);
    }

    public static RecipeSolver solver(CraftingAssemblerType machine) {
        return SOLVERS.get(machine.modId());
    }

    public static Map<CraftingAssemblerType, BlockDefinition<CraftingAssemblerBlock>> blocks() {
        return BLOCKS;
    }

    /** Only if there are {@link #blocks()}. */
    public static DeferredBlockEntityType<CraftingAssemblerBlockEntity> blockEntity() {
        return Objects.requireNonNull(blockEntity);
    }

    @SuppressWarnings("unchecked")
    public static void init() {
        if (LoaderInfo.isModLoaded("extendedcrafting")) {
            addMod("extendedcrafting", ExtendedRecipes::solve, CompressorPatternInputs::replace);
        }
        for (var type : CraftingAssemblerType.values()) {
            if (LoaderInfo.isDataGeneration() || SOLVERS.containsKey(type.modId())) {
                BLOCKS.put(type, AEBlocks.block(type.englishName(), AppEng.makeId(type.id()),
                        () -> new CraftingAssemblerBlock(type)));
            }
        }
        if (BLOCKS.isEmpty()) {
            return;
        }

        blockEntity = AEBlockEntities.create("crafting_assembler", CraftingAssemblerBlockEntity.class,
                CraftingAssemblerBlockEntity::new, BLOCKS.values().toArray(BlockDefinition[]::new));

        // Loads the class, which queues the menu type for registration
        Objects.requireNonNull(CraftingAssemblerMenu.TYPE);
    }

    /** Once the items are registered. */
    public static void setup() {
        BLOCKS.values().forEach(block -> Upgrades.add(AEItems.SPEED_CARD, block, 5,
                CraftingAssemblerText.UpgradeGroup.getTranslationKey()));
    }
}
