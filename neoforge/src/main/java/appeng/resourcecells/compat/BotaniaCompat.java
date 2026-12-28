package appeng.resourcecells.compat;

import java.util.Arrays;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.mana.ManaReceiver;
import velrondevs.botania.api.recipe.ManaInfusionRecipe;
import velrondevs.botania.api.recipe.RunicAltarRecipe;
import velrondevs.botania.api.recipe.TerrestrialAgglomerationRecipe;
import velrondevs.botania.common.integration.corporea.CorporeaNodeDetectors;

import appeng.api.AECapabilities;
import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.client.StorageCellModels;
import appeng.api.parts.RegisterPartCapabilitiesEvent;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.StorageCells;
import appeng.core.AppEng;
import appeng.core.definitions.ResourceCells;
import appeng.core.definitions.ResourceContent;
import appeng.integration.modules.igtooltip.ExtraBaseClasses;
import appeng.integration.modules.itemlists.ExtraPatternInputs;
import appeng.parts.p2p.ManaP2PTunnelPart;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SimpleKey;
import appeng.resourcecells.SingleResourceFacade;
import appeng.resourcecells.SingleResourceStrategy;

/**
 * Only load this class if Botania Revived is installed.
 */
public final class BotaniaCompat {
    /**
     * Applied Botanics connects Botania to interfaces and corporea on its own.
     */
    private static final boolean HAS_APPLIED_BOTANICS = ModList.get().isLoaded("appbot");

    private BotaniaCompat() {
    }

    public static void init() {
        SingleResourceStrategy.register(ResourceType.MANA, BotaniaCapabilities.MANA_RECEIVER, ManaFacade::new);
        ContainerItemStrategy.register(ResourceType.MANA.keyType(), SimpleKey.Mana.class,
                new ManaContainerStrategy());
        ExtraPatternInputs.register(BotaniaCompat::addPatternInputs);
        ExtraBaseClasses.add(registration -> registration.addBaseBlockEntity(FluixManaPoolBlockEntity.class,
                FluixManaPoolBlock.class));
        StorageCells.addCellHandler(CreativeManaCellItem.HANDLER);
        StorageCellModels.registerModel(ResourceContent.CREATIVE_MANA_CELL,
                AppEng.makeId("block/drive/cells/creative_cell"));
    }

    /**
     * Has to run after Botania is set up: corporea asks the last one that was registered first, and would otherwise
     * treat an interface as an empty inventory.
     */
    public static void registerCorporea() {
        if (!HAS_APPLIED_BOTANICS) {
            CorporeaNodeDetectors.register(NetworkCorporeaNode::find);
        }
    }

    /**
     * Recipe viewers show the mana as a bar, and not all of them the livingrock as an ingredient.
     */
    private static void addPatternInputs(Recipe<?> recipe, List<List<GenericStack>> inputs) {
        if (recipe instanceof RunicAltarRecipe altar) {
            var reagents = Arrays.stream(altar.getReagent().getItems()).map(GenericStack::fromItemStack).toList();
            if (!reagents.isEmpty() && inputs.stream().flatMap(List::stream)
                    .noneMatch(stack -> reagents.stream().anyMatch(reagent -> reagent.what().equals(stack.what())))) {
                inputs.add(reagents);
            }
        }
        var mana = switch (recipe) {
            case RunicAltarRecipe altar -> altar.getManaUsage();
            case TerrestrialAgglomerationRecipe plate -> plate.getMana();
            case ManaInfusionRecipe infusion -> infusion.getManaToConsume();
            default -> 0;
        };
        if (mana > 0) {
            inputs.add(List.of(new GenericStack(ResourceType.MANA.key(), mana)));
        }
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        var pool = ResourceContent.Mana.FLUIX_MANA_POOL_ENTITY.get();
        event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST, pool, (be, context) -> be);
        event.registerBlockEntity(BotaniaCapabilities.MANA_RECEIVER, pool, (be, side) -> be);
        event.registerBlockEntity(BotaniaCapabilities.SPARK_ATTACHABLE, pool, (be, side) -> be);
        event.registerBlockEntity(BotaniaCapabilities.WANDABLE, pool, (be, context) -> be);

        for (var portable : ResourceCells.PORTABLES) {
            if (portable.resource() == ResourceType.MANA) {
                event.registerItem(BotaniaCapabilities.MANA_ITEM, (stack, context) -> ManaCellItem.of(stack),
                        portable.cell());
            }
        }
    }

    public static void registerPartCapabilities(RegisterPartCapabilitiesEvent event) {
        event.register(BotaniaCapabilities.MANA_RECEIVER, (part, side) -> part.getExposedApi(),
                ManaP2PTunnelPart.class);
        event.register(BotaniaCapabilities.SPARK_ATTACHABLE, (part, side) -> part.getSparkAttachable(),
                ManaP2PTunnelPart.class);
    }

    /**
     * Makes a block with an interface or pattern provider pass as a mana pool.
     */
    public static void registerGenericInvAdapter(RegisterCapabilitiesEvent event, Block block) {
        if (HAS_APPLIED_BOTANICS) {
            return;
        }
        event.registerBlock(BotaniaCapabilities.MANA_RECEIVER,
                (level, pos, state, blockEntity, side) -> adapt(level, pos, state, blockEntity, side), block);
        // Sparks sit on top
        event.registerBlock(BotaniaCapabilities.SPARK_ATTACHABLE,
                (level, pos, state, blockEntity, side) -> adapt(level, pos, state, blockEntity, Direction.UP), block);
    }

    @Nullable
    private static GenericStackMana adapt(Level level, BlockPos pos, BlockState state,
            @Nullable BlockEntity blockEntity, @Nullable Direction side) {
        var inventory = level.getCapability(AECapabilities.GENERIC_INTERNAL_INV, pos, state, blockEntity, side);
        return inventory != null ? new GenericStackMana(inventory, level, pos) : null;
    }

    private static class ManaFacade extends SingleResourceFacade {
        private final ManaReceiver receiver;

        ManaFacade(ManaReceiver receiver) {
            super(ResourceType.MANA);
            this.receiver = receiver;
        }

        @Override
        protected long getStored() {
            return ManaAccess.canExtract(receiver) ? receiver.getCurrentMana() : 0;
        }

        @Override
        protected boolean canExtractAny() {
            return ManaAccess.canExtract(receiver);
        }

        @Override
        protected int insertAmount(int amount, boolean simulate) {
            return ManaAccess.insert(receiver, amount, simulate);
        }

        @Override
        protected int extractAmount(int amount, boolean simulate) {
            return ManaAccess.extract(receiver, amount, simulate);
        }
    }
}
