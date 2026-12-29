package appeng.integration.modules.occultism;

import net.minecraft.core.Registry;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.behaviors.GenericSlotCapacities;
import appeng.api.client.StorageCellModels;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.Upgrades;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import appeng.platform.LoaderInfo;

/**
 * Souls of mobs as a resource of the network, and the Soul Altar that harvests them. Comes from Occult AE (MIT,
 * dyvehn). What listens to events is in each loader's OccultismEvents. Only call this if {@link #isActive()}, as the
 * other classes here need Occultism.
 */
public final class OccultismCompat {
    private OccultismCompat() {
    }

    /**
     * Occult AE itself adds the same, so it goes first.
     */
    public static boolean isActive() {
        return LoaderInfo.isModLoaded("occultism") && !LoaderInfo.isModLoaded("occultae");
    }

    public static void registerKeyType(Registry<AEKeyType> registry) {
        Registry.register(registry, MobSoulKeyType.INSTANCE.getId(), MobSoulKeyType.INSTANCE);
    }

    /**
     * Runs once all registries are filled.
     */
    public static void setup() {
        GenericSlotCapacities.register(MobSoulKeyType.INSTANCE, 64L);
        ContainerItemStrategy.register(MobSoulKeyType.INSTANCE, MobSoulKey.class, new SoulContainerStrategy());

        var cells = GuiText.StorageCells.getTranslationKey();
        OccultismContent.CELLS.forEach((size, cell) -> {
            StorageCellModels.registerModel(cell, AppEng.makeId("block/drive/cells/" + size + "_mob_soul_cell"));
            Upgrades.add(AEItems.INVERTER_CARD, cell, 1, cells);
            Upgrades.add(AEItems.EQUAL_DISTRIBUTION_CARD, cell, 1, cells);
            Upgrades.add(AEItems.VOID_CARD, cell, 1, cells);
        });
        Upgrades.add(OccultismContent.RANGE_CARD, OccultismContent.SOUL_ALTAR, SoulAltarBlockEntity.UPGRADE_SLOTS);
        Upgrades.add(OccultismContent.AMPLIFIER_CARD, OccultismContent.SOUL_ALTAR, SoulAltarBlockEntity.UPGRADE_SLOTS);
    }
}
