package appeng.resourcecells;

import net.minecraft.core.Registry;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.behaviors.GenericSlotCapacities;
import appeng.api.client.StorageCellModels;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ResourceCells;
import appeng.core.localization.GuiText;

public final class ResourceCellsSetup {
    private ResourceCellsSetup() {
    }

    public static void registerKeyTypes(Registry<AEKeyType> registry) {
        for (var resource : ResourceType.values()) {
            if (resource.isAvailable()) {
                Registry.register(registry, resource.keyType().getId(), resource.keyType());
            }
        }
    }

    /**
     * Runs once all registries are filled.
     */
    public static void init() {
        for (var cell : ResourceCells.CELLS) {
            StorageCellModels.registerModel(cell.cell(), ResourceCells.driveModel(cell.resource(), cell.tier()));
            Upgrades.add(AEItems.VOID_CARD, cell.cell(), 1, GuiText.StorageCells.getTranslationKey());
        }

        for (var resource : ResourceType.values()) {
            if (resource.isAvailable()) {
                GenericSlotCapacities.register(resource.keyType(), resource.interfaceCapacity());
            }
        }

        EnergyStrategies.register();
        ContainerItemStrategy.register(ResourceType.ENERGY.keyType(), SimpleKey.Energy.class,
                new EnergyContainerStrategy());

        ExperienceConversion.register();
        ContainerItemStrategy.register(ResourceType.XP.keyType(), SimpleKey.Xp.class, new XpContainerStrategy());
    }
}
