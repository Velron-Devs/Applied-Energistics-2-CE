package appeng.core.definitions;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

import org.jetbrains.annotations.Nullable;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

import appeng.api.AECapabilities;
import appeng.api.upgrades.Upgrades;
import appeng.block.crafting.CraftingAssemblerBlock;
import appeng.block.crafting.CraftingAssemblerType;
import appeng.blockentity.crafting.CraftingAssemblerBlockEntity;
import appeng.core.AppEng;
import appeng.core.localization.CraftingAssemblerText;
import appeng.init.client.crafting.CraftingAssemblerClient;
import appeng.integration.modules.avaritia.NeutronCompressorPatternInputs;
import appeng.integration.modules.extendedcrafting.CompressorPatternInputs;
import appeng.integration.modules.itemlists.ExtraPatternInputs;
import appeng.menu.crafting.CraftingAssemblerMenu;

/**
 * Molecular assembler versions of the crafting tables and compressors of other mods. A machine whose mod is missing has
 * no block, except during data generation.
 */
public final class CraftingAssemblers {
    private static final Map<CraftingAssemblerType, BlockDefinition<CraftingAssemblerBlock>> BLOCKS = new EnumMap<>(
            CraftingAssemblerType.class);

    @Nullable
    private static DeferredBlockEntityType<CraftingAssemblerBlockEntity> blockEntity;

    private CraftingAssemblers() {
    }

    public static Map<CraftingAssemblerType, BlockDefinition<CraftingAssemblerBlock>> blocks() {
        return BLOCKS;
    }

    @SuppressWarnings("unchecked")
    public static void init(IEventBus modEventBus) {
        for (var type : CraftingAssemblerType.values()) {
            if (DatagenModLoader.isRunningDataGen() || ModList.get().isLoaded(type.modId())) {
                BLOCKS.put(type, AEBlocks.block(type.englishName(), AppEng.makeId(type.id()),
                        () -> new CraftingAssemblerBlock(type)));
            }
        }
        if (BLOCKS.isEmpty()) {
            return;
        }

        if (ModList.get().isLoaded("extendedcrafting")) {
            ExtraPatternInputs.register(CompressorPatternInputs::replace);
        }
        if (ModList.get().isLoaded("avaritia")) {
            ExtraPatternInputs.register(NeutronCompressorPatternInputs::replace);
        }

        blockEntity = AEBlockEntities.create("crafting_assembler", CraftingAssemblerBlockEntity.class,
                CraftingAssemblerBlockEntity::new, BLOCKS.values().toArray(BlockDefinition[]::new));

        // Loads the class, which queues the menu type for registration
        Objects.requireNonNull(CraftingAssemblerMenu.TYPE);

        modEventBus.addListener((RegisterCapabilitiesEvent event) -> event
                .registerBlockEntity(AECapabilities.CRAFTING_MACHINE, blockEntity.get(), (be, context) -> be));
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(
                () -> BLOCKS.values().forEach(block -> Upgrades.add(AEItems.SPEED_CARD, block, 5,
                        CraftingAssemblerText.UpgradeGroup.getTranslationKey()))));
        if (FMLEnvironment.dist.isClient()) {
            CraftingAssemblerClient.register(modEventBus);
        }
    }
}
