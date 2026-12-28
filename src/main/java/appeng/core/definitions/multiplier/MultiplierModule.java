/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.core.definitions.multiplier;

import static appeng.block.AEBaseBlock.metalProps;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import appeng.api.upgrades.Upgrades;
import appeng.block.multiplier.MachineBlock;
import appeng.block.multiplier.MultiplierTier;
import appeng.blockentity.multiplier.CrystalCraftingBlockEntity;
import appeng.blockentity.multiplier.CrystalMultiplierBlockEntity;
import appeng.blockentity.multiplier.CrystalProcessingBlockEntity;
import appeng.blockentity.multiplier.PoweredMachineBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.localization.MultiplierText;
import appeng.init.client.multiplier.MultiplierClient;
import appeng.menu.multiplier.CrystalCraftingMenu;
import appeng.menu.multiplier.CrystalMultiplierMenu;
import appeng.menu.multiplier.CrystalProcessingMenu;
import appeng.recipes.multiplier.MultiplicationRecipe;
import appeng.recipes.multiplier.ProcessingRecipe;

/**
 * The Crystal Multiplier, the Crystal Processing Machine and the Crystal Crafting Machine. Only registered with
 * Mekanism, whose materials they are built from (and during data generation). No Mekanism classes are used.
 */
public final class MultiplierModule {
    public static final String MEKANISM = "mekanism";

    private static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister
            .create(Registries.RECIPE_TYPE, AppEng.MOD_ID);
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister
            .create(Registries.RECIPE_SERIALIZER, AppEng.MOD_ID);

    private static DeferredHolder<RecipeType<?>, RecipeType<MultiplicationRecipe>> multiplicationType;
    private static DeferredHolder<RecipeType<?>, RecipeType<ProcessingRecipe>> processingType;
    private static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<MultiplicationRecipe>> multiplicationSerializer;
    private static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ProcessingRecipe>> processingSerializer;

    /** Indexed by tier, empty if the module is not active. */
    private static final List<BlockDefinition<MachineBlock<CrystalMultiplierBlockEntity>>> MULTIPLIERS = new ArrayList<>();
    private static final List<BlockDefinition<MachineBlock<CrystalProcessingBlockEntity>>> PROCESSORS = new ArrayList<>();
    private static final List<DeferredBlockEntityType<CrystalMultiplierBlockEntity>> MULTIPLIER_ENTITIES = new ArrayList<>();
    private static final List<DeferredBlockEntityType<CrystalProcessingBlockEntity>> PROCESSOR_ENTITIES = new ArrayList<>();
    private static BlockDefinition<MachineBlock<CrystalCraftingBlockEntity>> crafter;

    private MultiplierModule() {
    }

    public static boolean isActive() {
        return DatagenModLoader.isRunningDataGen() || ModList.get().isLoaded(MEKANISM);
    }

    public static void init(IEventBus modBus) {
        if (!isActive()) {
            return;
        }

        multiplicationType = RECIPE_TYPES.register("crystal_multiplication",
                () -> RecipeType.simple(AppEng.makeId("crystal_multiplication")));
        processingType = RECIPE_TYPES.register("crystal_processing",
                () -> RecipeType.simple(AppEng.makeId("crystal_processing")));
        multiplicationSerializer = SERIALIZERS.register("crystal_multiplication",
                () -> serializer(MultiplicationRecipe.CODEC, MultiplicationRecipe.STREAM_CODEC));
        processingSerializer = SERIALIZERS.register("crystal_processing",
                () -> serializer(ProcessingRecipe.CODEC, ProcessingRecipe.STREAM_CODEC));
        RECIPE_TYPES.register(modBus);
        SERIALIZERS.register(modBus);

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

        modBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(MultiplierModule::initUpgrades));
        if (FMLEnvironment.dist.isClient()) {
            MultiplierClient.register(modBus);
        }
    }

    private static <T extends net.minecraft.world.item.crafting.Recipe<?>> RecipeSerializer<T> serializer(
            com.mojang.serialization.MapCodec<T> codec,
            net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, T> streamCodec) {
        return new RecipeSerializer<T>() {
            @Override
            public com.mojang.serialization.MapCodec<T> codec() {
                return codec;
            }

            @Override
            public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, T> streamCodec() {
                return streamCodec;
            }
        };
    }

    private static <T extends PoweredMachineBlockEntity> MachineBlock<T> next(
            List<BlockDefinition<MachineBlock<T>>> blocks, MultiplierTier tier) {
        int next = tier.ordinal() + 1;
        return next < blocks.size() ? blocks.get(next).block() : null;
    }

    private static void initUpgrades() {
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
        return multiplicationType.get();
    }

    public static RecipeType<ProcessingRecipe> processingType() {
        return processingType.get();
    }

    public static RecipeSerializer<MultiplicationRecipe> multiplicationSerializer() {
        return multiplicationSerializer.get();
    }

    public static RecipeSerializer<ProcessingRecipe> processingSerializer() {
        return processingSerializer.get();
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
