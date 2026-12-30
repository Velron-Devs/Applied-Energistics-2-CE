package appeng.integration.modules.mekanism;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.capabilities.BlockCapability;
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
}
