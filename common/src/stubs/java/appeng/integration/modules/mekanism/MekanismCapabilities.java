package appeng.integration.modules.mekanism;

import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;

import mekanism.api.chemical.IChemicalHandler;

import appeng.platform.BlockLookup;

public final class MekanismCapabilities {
    public static final BlockLookup<IChemicalHandler, Direction> CHEMICAL_BLOCK = null;

    public static Supplier<@Nullable IChemicalHandler> adjacent(ServerLevel level, BlockPos pos, Direction side) {
        throw new AssertionError();
    }

    @Nullable
    public static IChemicalHandler find(ItemStack stack) {
        throw new AssertionError();
    }
}
