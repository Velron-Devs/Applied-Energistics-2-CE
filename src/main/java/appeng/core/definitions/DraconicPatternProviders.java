package appeng.core.definitions;

import org.jetbrains.annotations.Nullable;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

import appeng.api.AECapabilities;
import appeng.api.ids.AEBlockIds;
import appeng.api.ids.AEPartIds;
import appeng.api.parts.PartModels;
import appeng.api.parts.RegisterPartCapabilitiesEvent;
import appeng.block.crafting.DraconicPatternProviderBlock;
import appeng.blockentity.crafting.DraconicPatternProviderBlockEntity;
import appeng.items.parts.PartItem;
import appeng.items.parts.PartModelsHelper;
import appeng.parts.crafting.DraconicPatternProviderPart;

/**
 * The pattern providers for Draconic Evolution fusion crafting. They only exist while Draconic Evolution is installed,
 * except during data generation.
 */
public final class DraconicPatternProviders {
    private static final String ENGLISH_NAME = "ME Draconic Pattern Provider";

    @Nullable
    private static BlockDefinition<DraconicPatternProviderBlock> block;
    @Nullable
    private static ItemDefinition<PartItem<DraconicPatternProviderPart>> part;
    @Nullable
    private static DeferredBlockEntityType<DraconicPatternProviderBlockEntity> blockEntity;

    private DraconicPatternProviders() {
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

    public static void init(IEventBus modEventBus) {
        if (!DatagenModLoader.isRunningDataGen()
                && !(ModList.get().isLoaded("draconicevolution") && ModList.get().isLoaded("brandonscore"))) {
            return;
        }

        block = AEBlocks.block(ENGLISH_NAME, AEBlockIds.DRACONIC_PATTERN_PROVIDER, DraconicPatternProviderBlock::new);
        PartModels.registerModels(PartModelsHelper.createModels(DraconicPatternProviderPart.class));
        part = AEItems.item(ENGLISH_NAME + " Panel", AEPartIds.DRACONIC_PATTERN_PROVIDER,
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
