package appeng.integration.modules.mekanism;

import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.lookup.v1.block.BlockApiCache;
import net.fabricmc.fabric.api.lookup.v1.block.BlockApiLookup;
import net.fabricmc.fabric.api.lookup.v1.item.ItemApiLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;

import mekanism.api.chemical.IChemicalHandler;

/**
 * Mekanism Fabricated keeps its capabilities in lookups of the same name, which are shared by name.
 */
public final class MekanismCapabilities {
    private static final ResourceLocation CHEMICAL_HANDLER = ResourceLocation
            .fromNamespaceAndPath(MekanismSupport.MOD_ID, "chemical_handler");

    public static final BlockApiLookup<IChemicalHandler, @Nullable Direction> CHEMICAL_BLOCK = BlockApiLookup
            .get(CHEMICAL_HANDLER, IChemicalHandler.class, Direction.class);
    public static final ItemApiLookup<IChemicalHandler, @Nullable Void> CHEMICAL_ITEM = ItemApiLookup
            .get(CHEMICAL_HANDLER, IChemicalHandler.class, Void.class);

    private MekanismCapabilities() {
    }

    /** Looks up the block next to a bus. */
    static Supplier<@Nullable IChemicalHandler> adjacent(ServerLevel level, BlockPos pos, Direction side) {
        var cache = BlockApiCache.create(CHEMICAL_BLOCK, level, pos);
        return () -> cache.find(side);
    }

    /** What an item, like a chemical tank, holds. */
    @Nullable
    static IChemicalHandler find(ItemStack stack) {
        return stack.isEmpty() ? null : CHEMICAL_ITEM.find(stack, null);
    }
}
