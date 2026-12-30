package appeng.integration.modules.mekanism;

import java.util.function.Function;

import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import appeng.api.AECapabilities;
import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.behaviors.GenericSlotCapacities;
import appeng.api.stacks.AEKeyType;
import appeng.parts.automation.StackWorldBehaviors;

/**
 * Only load this class if {@link MekanismSupport#isModLoaded()}.
 */
public final class MekanismIntegration {
    private MekanismIntegration() {
    }

    public static void init(IEventBus modEventBus) {
        modEventBus.addListener(EventPriority.LOWEST, MekanismIntegration::registerGenericAdapters);
        modEventBus.addListener((RegisterCapabilitiesEvent event) -> QioStorageAdapter.registerCapability(event));
    }

    public static void registerKeyType(Registry<AEKeyType> registry) {
        Registry.register(registry, ChemicalKeyType.TYPE.getId(), ChemicalKeyType.TYPE);
    }

    /**
     * Runs once all registries are filled.
     */
    public static void setup() {
        ChemicalCells.setup();
        StackWorldBehaviors.registerImportStrategy(ChemicalKeyType.TYPE, ChemicalImportStrategy::new);
        StackWorldBehaviors.registerExportStrategy(ChemicalKeyType.TYPE, ChemicalExportStrategy::new);
        StackWorldBehaviors.registerExternalStorageStrategy(ChemicalKeyType.TYPE,
                ChemicalExternalStorageStrategy::new);
        ContainerItemStrategy.register(ChemicalKeyType.TYPE, ChemicalKey.class, new ChemicalContainerItemStrategy());
        GenericSlotCapacities.register(ChemicalKeyType.TYPE, GenericSlotCapacities.getMap().get(AEKeyType.fluids()));
    }

    private static void registerGenericAdapters(RegisterCapabilitiesEvent event) {
        for (var block : BuiltInRegistries.BLOCK) {
            if (event.isBlockRegistered(AECapabilities.GENERIC_INTERNAL_INV, block)) {
                registerGenericInvAdapter(event, block, MekanismCapabilities.CHEMICAL_BLOCK,
                        GenericStackChemicalStorage::new);
            }
        }
    }

    private static <T> void registerGenericInvAdapter(RegisterCapabilitiesEvent event, Block block,
            BlockCapability<T, Direction> capability, Function<GenericInternalInventory, T> adapter) {
        event.registerBlock(capability, (level, pos, state, blockEntity, context) -> {
            var genericInv = level.getCapability(AECapabilities.GENERIC_INTERNAL_INV, pos, state,
                    blockEntity, context);
            return genericInv != null ? adapter.apply(genericInv) : null;
        }, block);
    }
}
