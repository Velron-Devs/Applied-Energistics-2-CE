/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.integration.modules.mekanism.multiplier;

import static appeng.block.AEBaseBlock.metalProps;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.mojang.serialization.MapCodec;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

import appeng.api.upgrades.Upgrades;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.localization.MultiplierText;
import appeng.platform.LoaderInfo;
import appeng.recipes.AERecipeSerializers;
import appeng.recipes.AERecipeTypes;

/**
 * The Crystal Multiplier, the Crystal Processing Machine and the Crystal Crafting Machine. Only registered with
 * Mekanism, whose materials they are built from (and during data generation). No Mekanism classes are used.
 */
public final class MultiplierModule {
    public static final String MEKANISM = "mekanism";

    private static RecipeType<MultiplicationRecipe> multiplicationType;
    private static RecipeType<ProcessingRecipe> processingType;
    private static RecipeSerializer<MultiplicationRecipe> multiplicationSerializer;
    private static RecipeSerializer<ProcessingRecipe> processingSerializer;

    private static final List<BlockDefinition<MachineBlock<CrystalMultiplierBlockEntity>>> MULTIPLIERS = new ArrayList<>();
    private static final List<BlockDefinition<MachineBlock<CrystalProcessingBlockEntity>>> PROCESSORS = new ArrayList<>();
    private static final List<DeferredBlockEntityType<CrystalMultiplierBlockEntity>> MULTIPLIER_ENTITIES = new ArrayList<>();
    private static final List<DeferredBlockEntityType<CrystalProcessingBlockEntity>> PROCESSOR_ENTITIES = new ArrayList<>();
    private static BlockDefinition<MachineBlock<CrystalCraftingBlockEntity>> crafter;

    private MultiplierModule() {
    }

    public static boolean isActive() {
        return LoaderInfo.isDataGeneration() || LoaderInfo.isModLoaded(MEKANISM);
    }

    public static void init() {
        if (!isActive()) {
            return;
        }

        multiplicationType = type("crystal_multiplication");
        processingType = type("crystal_processing");
        multiplicationSerializer = serializer("crystal_multiplication", MultiplicationRecipe.CODEC,
                MultiplicationRecipe.STREAM_CODEC);
        processingSerializer = serializer("crystal_processing", ProcessingRecipe.CODEC,
                ProcessingRecipe.STREAM_CODEC);

        for (var tier : MultiplierTier.values()) {
            var id = "crystal_multiplier" + tier.idSuffix;
            var block = AEBlocks.block(tier.namePrefix + "Crystal Multiplier", AppEng.makeId(id),
                    () -> new MachineBlock<CrystalMultiplierBlockEntity>(metalProps(), tier,
                            () -> CrystalMultiplierMenu.TYPE, () -> next(MULTIPLIERS, tier)));
            MULTIPLIERS.add(block);
            MULTIPLIER_ENTITIES.add(AEBlockEntities.create(id, CrystalMultiplierBlockEntity.class,
                    CrystalMultiplierBlockEntity::new, block));
        }
        for (var tier : MultiplierTier.values()) {
            var id = "crystal_processing_machine" + tier.idSuffix;
            var block = AEBlocks.block(tier.namePrefix + "Crystal Processing Machine", AppEng.makeId(id),
                    () -> new MachineBlock<CrystalProcessingBlockEntity>(metalProps(), tier,
                            () -> CrystalProcessingMenu.TYPE, () -> next(PROCESSORS, tier)));
            PROCESSORS.add(block);
            PROCESSOR_ENTITIES.add(AEBlockEntities.create(id, CrystalProcessingBlockEntity.class,
                    CrystalProcessingBlockEntity::new, block));
        }
        crafter = AEBlocks.block("Crystal Crafting Machine", AppEng.makeId("crystal_crafting_machine"),
                () -> new MachineBlock<CrystalCraftingBlockEntity>(metalProps(), MultiplierTier.BASIC,
                        () -> CrystalCraftingMenu.TYPE, () -> null));
        AEBlockEntities.create("crystal_crafting_machine", CrystalCraftingBlockEntity.class,
                CrystalCraftingBlockEntity::new, crafter);

        // Loads the classes, which queues the menu types for registration
        Objects.requireNonNull(CrystalMultiplierMenu.TYPE);
        Objects.requireNonNull(CrystalProcessingMenu.TYPE);
        Objects.requireNonNull(CrystalCraftingMenu.TYPE);
    }

    private static <T extends Recipe<?>> RecipeType<T> type(String id) {
        var typeId = AppEng.makeId(id);
        var type = new RecipeType<T>() {
            @Override
            public String toString() {
                return typeId.toString();
            }
        };
        AERecipeTypes.DR.register(id, () -> type);
        return type;
    }

    private static <T extends Recipe<?>> RecipeSerializer<T> serializer(String id,
            MapCodec<T> codec,
            StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) {
        var serializer = new RecipeSerializer<T>() {
            @Override
            public MapCodec<T> codec() {
                return codec;
            }

            @Override
            public StreamCodec<RegistryFriendlyByteBuf, T> streamCodec() {
                return streamCodec;
            }
        };
        AERecipeSerializers.DR.register(id, () -> serializer);
        return serializer;
    }

    private static <T extends PoweredMachineBlockEntity> MachineBlock<T> next(
            List<BlockDefinition<MachineBlock<T>>> blocks, MultiplierTier tier) {
        int next = tier.ordinal() + 1;
        return next < blocks.size() ? blocks.get(next).block() : null;
    }

    /**
     * Runs once all registries are filled.
     */
    public static void setup() {
        var multipliers = MultiplierText.UpgradeGroupMultiplier.getTranslationKey();
        for (var block : MULTIPLIERS) {
            Upgrades.add(AEItems.SPEED_CARD, block, 4, multipliers);
            Upgrades.add(AEItems.ENERGY_CARD, block, 4, multipliers);
            Upgrades.add(AEItems.REDSTONE_CARD, block, 1, multipliers);
        }
        var processors = MultiplierText.UpgradeGroupProcessing.getTranslationKey();
        for (var block : PROCESSORS) {
            Upgrades.add(AEItems.SPEED_CARD, block, 4, processors);
            Upgrades.add(AEItems.ENERGY_CARD, block, 4, processors);
            Upgrades.add(AEItems.REDSTONE_CARD, block, 1, processors);
        }
    }

    public static RecipeType<MultiplicationRecipe> multiplicationType() {
        return multiplicationType;
    }

    public static RecipeType<ProcessingRecipe> processingType() {
        return processingType;
    }

    public static RecipeSerializer<MultiplicationRecipe> multiplicationSerializer() {
        return multiplicationSerializer;
    }

    public static RecipeSerializer<ProcessingRecipe> processingSerializer() {
        return processingSerializer;
    }

    public static List<BlockDefinition<MachineBlock<CrystalMultiplierBlockEntity>>> multipliers() {
        return MULTIPLIERS;
    }

    public static List<BlockDefinition<MachineBlock<CrystalProcessingBlockEntity>>> processors() {
        return PROCESSORS;
    }

    public static BlockDefinition<MachineBlock<CrystalCraftingBlockEntity>> crafter() {
        return Objects.requireNonNull(crafter);
    }
}
