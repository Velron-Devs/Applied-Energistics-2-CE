package appeng.resourcecells;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.capabilities.Capabilities;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.behaviors.GenericSlotCapacities;
import appeng.api.client.StorageCellModels;
import appeng.api.integrations.botania.BotaniaMod;
import appeng.api.integrations.botania.ManaContainerStrategy;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ResourceCells;
import appeng.core.localization.GuiText;
import appeng.resourcecells.compat.ArsNouveauCompat;
import appeng.resourcecells.compat.BotaniaCompat;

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
            // Placeholder: the fluid cell models are used until these cells get their own
            var tier = cell.tier().index() <= 5 ? cell.tier().idSuffix() : "256k";
            StorageCellModels.registerModel(cell.cell(),
                    ResourceLocation.parse("ae2:block/drive/cells/" + tier + "_fluid_cell"));
            Upgrades.add(AEItems.VOID_CARD, cell.cell(), 1, GuiText.StorageCells.getTranslationKey());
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
            registerMarker(ResourceType.SOURCE, SimpleKey.Source.class);
        }
        if (ResourceType.MANA.isModLoaded()) {
            BotaniaCompat.init();
            if (BotaniaMod.isActive()) {
                ContainerItemStrategy.register(ResourceType.MANA.keyType(), SimpleKey.Mana.class,
                        new ManaContainerStrategy());
            } else {
                registerMarker(ResourceType.MANA, SimpleKey.Mana.class);
            }
        }
        if (ResourceType.BLOOD.isModLoaded()) {
            FluidResourceStrategy.registerBlood();
            registerMarker(ResourceType.BLOOD, SimpleKey.Blood.class);
        }
    }

    private static <T extends SimpleKey> void registerMarker(ResourceType resource, Class<T> keyClass) {
        ContainerItemStrategy.register(resource.keyType(), keyClass, new ResourceContainerStrategy<T>(resource));
    }
}
