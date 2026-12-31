package appeng.integration.modules.mekanism;

import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;
import net.neoforged.neoforge.capabilities.ItemCapability;

import mekanism.api.chemical.IChemicalHandler;

/**
 * Mekanism only declares its capabilities in its main jar. Creating a capability with the same name returns the same
 * instance.
 */
public final class MekanismCapabilities {
    private static final ResourceLocation CHEMICAL_HANDLER = ResourceLocation
            .fromNamespaceAndPath(MekanismSupport.MOD_ID, "chemical_handler");

    public static final BlockCapability<IChemicalHandler, @Nullable Direction> CHEMICAL_BLOCK = BlockCapability
            .createSided(CHEMICAL_HANDLER, IChemicalHandler.class);

    public static final ItemCapability<IChemicalHandler, @Nullable Void> CHEMICAL_ITEM = ItemCapability
            .createVoid(CHEMICAL_HANDLER, IChemicalHandler.class);

    private MekanismCapabilities() {
    }

    /** Looks up the block next to a bus. */
    static Supplier<@Nullable IChemicalHandler> adjacent(ServerLevel level, BlockPos pos, Direction side) {
        return BlockCapabilityCache.create(CHEMICAL_BLOCK, level, pos, side)::getCapability;
    }

    /** What an item, like a chemical tank, holds. */
    @Nullable
    static IChemicalHandler find(ItemStack stack) {
        return stack.getCapability(CHEMICAL_ITEM);
    }
}
