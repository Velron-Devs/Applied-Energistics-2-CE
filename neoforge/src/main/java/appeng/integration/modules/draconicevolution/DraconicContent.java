package appeng.integration.modules.draconicevolution;

import org.jetbrains.annotations.Nullable;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

import appeng.api.AECapabilities;
import appeng.api.parts.PartModels;
import appeng.api.parts.RegisterPartCapabilitiesEvent;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.definitions.ItemDefinition;
import appeng.items.parts.PartItem;
import appeng.items.parts.PartModelsHelper;

/**
 * The pattern providers for Draconic Evolution fusion crafting. They only exist while Draconic Evolution is installed,
 * except during data generation.
 */
public final class DraconicContent {
    private static final String ENGLISH_NAME = "ME Draconic Pattern Provider";

    @Nullable
    private static BlockDefinition<DraconicPatternProviderBlock> block;
    @Nullable
    private static ItemDefinition<PartItem<DraconicPatternProviderPart>> part;
    @Nullable
    private static DeferredBlockEntityType<DraconicPatternProviderBlockEntity> blockEntity;

    private DraconicContent() {
    }

    /** Null without Draconic Evolution. */
    @Nullable
    public static BlockDefinition<DraconicPatternProviderBlock> block() {
        return block;
    }

    /** Null without Draconic Evolution. */
    @Nullable
    public static ItemDefinition<PartItem<DraconicPatternProviderPart>> part() {
        return part;
    }

    /** Data generation always registers them. */
    public static boolean isAvailable() {
        return DatagenModLoader.isRunningDataGen()
                || ModList.get().isLoaded("draconicevolution") && ModList.get().isLoaded("brandonscore");
    }

    public static void init(IEventBus modEventBus) {
        block = AEBlocks.block(ENGLISH_NAME, AppEng.makeId("draconic_pattern_provider"),
                DraconicPatternProviderBlock::new);
        PartModels.registerModels(PartModelsHelper.createModels(DraconicPatternProviderPart.class));
        part = AEItems.item(ENGLISH_NAME + " Panel", AppEng.makeId("cable_draconic_pattern_provider"),
                properties -> new PartItem<>(properties, DraconicPatternProviderPart.class,
                        DraconicPatternProviderPart::new));
        blockEntity = AEBlockEntities.create("draconic_pattern_provider", DraconicPatternProviderBlockEntity.class,
                DraconicPatternProviderBlockEntity::new, block);

        modEventBus.addListener((RegisterCapabilitiesEvent event) -> event.registerBlockEntity(
                AECapabilities.GENERIC_INTERNAL_INV, blockEntity.get(),
                (be, context) -> be.getLogic().getReturnInv()));
        modEventBus.addListener((RegisterPartCapabilitiesEvent event) -> event.register(
                AECapabilities.GENERIC_INTERNAL_INV, (part, context) -> part.getLogic().getReturnInv(),
                DraconicPatternProviderPart.class));
    }
}
