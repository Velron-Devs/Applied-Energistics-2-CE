package appeng.integration.modules.mekanism;

import net.minecraft.core.Registry;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.behaviors.GenericSlotCapacities;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKeyType;
import appeng.parts.automation.StackWorldBehaviors;

/**
 * Only load this class if {@link MekanismSupport#isModLoaded()}.
 */
public final class MekanismIntegration {
    private MekanismIntegration() {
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
        // As many buckets as of fluids
        GenericSlotCapacities.register(ChemicalKeyType.TYPE, GenericSlotCapacities.getMap().get(AEKeyType.fluids())
                / AEFluidKey.AMOUNT_BUCKET * ChemicalKeyType.BUCKET);
    }
}
