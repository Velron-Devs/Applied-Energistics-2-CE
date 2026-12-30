package appeng.integration.modules.occultism;

import net.minecraft.core.Registry;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.behaviors.GenericSlotCapacities;
import appeng.api.client.StorageCellModels;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.Upgrades;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import appeng.integration.modules.occultism.chamber.RitualPattern;
import appeng.integration.modules.occultism.conclave.PaimonPattern;
import appeng.integration.modules.occultism.summoner.SummonKeyType;
import appeng.integration.modules.occultism.summoner.SummonPattern;
import appeng.platform.LoaderInfo;

/**
 * Souls of mobs as a resource of the network, the Soul Altar that harvests them, and the Ritual Chamber and Summoner
 * that use them. Comes from Occult AE (MIT, dyvehn). What listens to events is in each loader's OccultismEvents. Only
 * call this if {@link #isActive()}, as the other classes here need Occultism.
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

    public static void registerKeyTypes(Registry<AEKeyType> registry) {
        Registry.register(registry, MobSoulKeyType.INSTANCE.getId(), MobSoulKeyType.INSTANCE);
        Registry.register(registry, SummonKeyType.INSTANCE.getId(), SummonKeyType.INSTANCE);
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
        for (var chamber : OccultismContent.RITUAL_CHAMBERS.values()) {
            Upgrades.add(OccultismContent.CELERITY_CARD, chamber, 1, "block.ae2.ritual_chamber");
            Upgrades.add(OccultismContent.EPIPHANY_CARD, chamber, 1, "block.ae2.ritual_chamber");
        }
        Upgrades.add(OccultismContent.CELERITY_CARD, OccultismContent.SUMMONER, 1);
        Upgrades.add(OccultismContent.EPIPHANY_CARD, OccultismContent.SUMMONER, 1);
        for (var machine : OccultismContent.SPIRIT_MACHINES.values()) {
            Upgrades.add(OccultismContent.CELERITY_CARD, machine, 1);
            Upgrades.add(OccultismContent.EPIPHANY_CARD, machine, 1);
        }
        PatternDetailsHelper.registerDecoder(new RitualPattern.Decoder());
        PatternDetailsHelper.registerDecoder(new SummonPattern.Decoder());
        PatternDetailsHelper.registerDecoder(new PaimonPattern.Decoder());
    }
}
