package appeng.integration.modules.occultism;

import net.minecraft.core.Registry;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.behaviors.GenericSlotCapacities;
import appeng.api.client.StorageCellModels;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.Upgrades;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;

/**
 * Souls of mobs as a resource of the network, and the Soul Altar that harvests them. Comes from Occult AE (MIT,
 * dyvehn). Only call this if {@link #isActive()}, as the other classes here need Occultism.
 */
public final class OccultismCompat {
    private OccultismCompat() {
    }

    /**
     * Occult AE itself adds the same, so it goes first.
     */
    public static boolean isActive() {
        return ModList.get().isLoaded("occultism") && !ModList.get().isLoaded("occultae");
    }

    public static void init(IEventBus modEventBus) {
        OccultismContent.init();
        modEventBus.addListener((RegisterCapabilitiesEvent event) -> event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK, OccultismContent.SOUL_ALTAR_ENTITY.get(),
                (altar, side) -> altar.getContainerInput()));
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, (LivingDeathEvent event) -> SoulAltarBlockEntity
                .onDeath(event.getEntity()));
        NeoForge.EVENT_BUS.addListener(OccultismCompat::onEntityInteract);
    }

    // Before the mob reacts to the click, such as a villager opening its trades.
    private static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getItemStack().getItem() instanceof SoulDesignatorItem
                && event.getTarget() instanceof LivingEntity target) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide()));
            if (!event.getLevel().isClientSide()) {
                SoulDesignatorItem.designate(event.getEntity(), event.getItemStack(), target.getType());
            }
        }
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
