package appeng.resourcecells;

import net.minecraft.core.Registry;
import net.neoforged.neoforge.capabilities.Capabilities;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.behaviors.GenericSlotCapacities;
import appeng.api.client.StorageCellModels;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ResourceCells;
import appeng.core.localization.GuiText;
import appeng.resourcecells.compat.ArsNouveauCompat;
import appeng.resourcecells.compat.BotaniaCompat;
import appeng.resourcecells.compat.NeoVitaeCompat;
import appeng.resourcecells.compat.soul.SoulCompat;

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

        for (var portable : ResourceCells.PORTABLES) {
            StorageCellModels.registerModel(portable.cell(),
                    ResourceCells.driveModel(portable.resource(), portable.tier()));
            Upgrades.add(AEItems.VOID_CARD, portable.cell(), 1, GuiText.PortableCells.getTranslationKey());
            Upgrades.add(AEItems.ENERGY_CARD, portable.cell(), 2, GuiText.PortableCells.getTranslationKey());
            Upgrades.add(AEItems.GREATER_ENERGY_CARD, portable.cell(), 2, GuiText.PortableCells.getTranslationKey());
        }

        for (var resource : ResourceType.values()) {
            if (resource.isAvailable()) {
                GenericSlotCapacities.register(resource.keyType(), resource.interfaceCapacity());
            }
        }

        SingleResourceStrategy.register(ResourceType.ENERGY, Capabilities.EnergyStorage.BLOCK, EnergyFacade::new);
        ContainerItemStrategy.register(ResourceType.ENERGY.keyType(), SimpleKey.Energy.class,
                new EnergyContainerStrategy());

        FluidResourceStrategy.registerExperience();
        ContainerItemStrategy.register(ResourceType.XP.keyType(), SimpleKey.Xp.class, new XpContainerStrategy());

        if (ResourceType.SOURCE.isModLoaded()) {
            ArsNouveauCompat.init();
        }
        if (ResourceType.MANA.isModLoaded()) {
            BotaniaCompat.init();
        }
        if (ResourceType.SOUL.isModLoaded()) {
            SoulCompat.init();
        }
        if (ResourceType.BLOOD.isModLoaded()) {
            FluidResourceStrategy.registerBlood();
            NeoVitaeCompat.init();
        }
    }
}
