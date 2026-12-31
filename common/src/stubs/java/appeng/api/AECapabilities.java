package appeng.api;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Direction;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.implementations.blockentities.ICraftingMachine;
import appeng.api.implementations.blockentities.ICrankable;
import appeng.api.networking.IInWorldGridNodeHost;
import appeng.api.storage.MEStorage;
import appeng.platform.BlockLookup;

public final class AECapabilities {
    public static BlockLookup<MEStorage, @Nullable Direction> ME_STORAGE;
    public static BlockLookup<GenericInternalInventory, @Nullable Direction> GENERIC_INTERNAL_INV;
    public static BlockLookup<ICraftingMachine, @Nullable Direction> CRAFTING_MACHINE;

    public static BlockLookup<IInWorldGridNodeHost, Void> IN_WORLD_GRID_NODE_HOST;
    public static BlockLookup<ICrankable, @Nullable Direction> CRANKABLE;
}
