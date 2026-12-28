package appeng.core.definitions;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import appeng.block.oritech.MECoreBlock;
import appeng.block.oritech.MEDockBlock;
import appeng.block.oritech.MEInterfaceAddonBlock;
import appeng.block.oritech.MEPatternProviderAddonBlock;
import appeng.blockentity.oritech.MEDockBlockEntity;
import appeng.blockentity.oritech.MEInterfaceAddonBlockEntity;
import appeng.blockentity.oritech.MEInterfaceCoreBlockEntity;
import appeng.blockentity.oritech.MEPatternCoreBlockEntity;
import appeng.blockentity.oritech.MEPatternProviderAddonBlockEntity;
import appeng.core.AppEng;

/**
 * Blocks and block entities which extend classes of Oritech. Only load this class while Oritech is installed.
 * <p>
 * The block entities cannot extend AE2's base classes, so they have their own register.
 */
public final class AEOritechBlocks {
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister
            .create(Registries.BLOCK_ENTITY_TYPE, AppEng.MOD_ID);

    public static final BlockDefinition<MEDockBlock> ME_DOCK = block(OritechBlockType.ME_DOCK,
            () -> new MEDockBlock(addonProperties()));
    public static final BlockDefinition<MEPatternProviderAddonBlock> ME_PATTERN_PROVIDER_ADDON = block(
            OritechBlockType.ME_PATTERN_PROVIDER_ADDON, () -> new MEPatternProviderAddonBlock(addonProperties()));
    public static final BlockDefinition<MEInterfaceAddonBlock> ME_INTERFACE_ADDON = block(
            OritechBlockType.ME_INTERFACE_ADDON, () -> new MEInterfaceAddonBlock(addonProperties()));
    public static final BlockDefinition<MECoreBlock> ME_PATTERN_CORE = block(OritechBlockType.ME_PATTERN_CORE,
            () -> new MECoreBlock(coreProperties(), () -> AEOritechBlocks.ME_PATTERN_CORE_ENTITY.get()));
    public static final BlockDefinition<MECoreBlock> ME_INTERFACE_CORE = block(OritechBlockType.ME_INTERFACE_CORE,
            () -> new MECoreBlock(coreProperties(), () -> AEOritechBlocks.ME_INTERFACE_CORE_ENTITY.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MEDockBlockEntity>> ME_DOCK_ENTITY = entity(
            OritechBlockType.ME_DOCK, MEDockBlockEntity::new, ME_DOCK);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MEPatternProviderAddonBlockEntity>> ME_PATTERN_PROVIDER_ADDON_ENTITY = entity(
            OritechBlockType.ME_PATTERN_PROVIDER_ADDON, MEPatternProviderAddonBlockEntity::new,
            ME_PATTERN_PROVIDER_ADDON);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MEInterfaceAddonBlockEntity>> ME_INTERFACE_ADDON_ENTITY = entity(
            OritechBlockType.ME_INTERFACE_ADDON, MEInterfaceAddonBlockEntity::new, ME_INTERFACE_ADDON);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MEPatternCoreBlockEntity>> ME_PATTERN_CORE_ENTITY = entity(
            OritechBlockType.ME_PATTERN_CORE, MEPatternCoreBlockEntity::new, ME_PATTERN_CORE);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MEInterfaceCoreBlockEntity>> ME_INTERFACE_CORE_ENTITY = entity(
            OritechBlockType.ME_INTERFACE_CORE, MEInterfaceCoreBlockEntity::new, ME_INTERFACE_CORE);

    private AEOritechBlocks() {
    }

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITIES.register(modEventBus);
    }

    private static <T extends Block> BlockDefinition<T> block(OritechBlockType type, Supplier<T> supplier) {
        return AEBlocks.block(type.englishName(), AppEng.makeId(type.id()), supplier);
    }

    private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> entity(
            OritechBlockType type, BlockEntityType.BlockEntitySupplier<T> factory, BlockDefinition<?> block) {
        return BLOCK_ENTITIES.register(type.id(),
                () -> BlockEntityType.Builder.of(factory, block.block()).build(null));
    }

    private static BlockBehaviour.Properties addonProperties() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(2.0F)
                .requiresCorrectToolForDrops().sound(SoundType.METAL);
    }

    private static BlockBehaviour.Properties coreProperties() {
        return BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion();
    }
}
