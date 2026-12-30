package appeng.integration.modules.occultism;

import com.klikli_dev.occultism.common.ritual.RitualFactory;
import com.klikli_dev.occultism.registry.OccultismRituals;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.registries.RegisterEvent;

import appeng.integration.modules.occultism.infusion.InfusionRitual;
import appeng.integration.modules.occultism.infusion.RitualInfusions;
import appeng.integration.modules.occultism.machine.SpiritMachineItem;

/**
 * Only load this class if the integration is active.
 */
public final class OccultismEvents {
    private OccultismEvents() {
    }

    public static void init(IEventBus modEventBus) {
        OccultismContent.init();
        modEventBus.addListener((RegisterCapabilitiesEvent event) -> event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK, OccultismContent.SOUL_ALTAR_ENTITY.get(),
                (altar, side) -> new ContainerInput(altar)));
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, (LivingDeathEvent event) -> {
            if (!event.getEntity().level().isClientSide()) {
                RitualInfusions.onDeath(event.getEntity(), event.getSource());
            }
            SoulAltarBlockEntity.onDeath(event.getEntity());
        });
        modEventBus.addListener((RegisterEvent event) -> event.register(OccultismRituals.RITUAL_FACTORIES_KEY,
                InfusionRitual.ID, () -> new RitualFactory(InfusionRitual::new)));
        NeoForge.EVENT_BUS.addListener((PlayerTickEvent.Post event) -> {
            if (event.getEntity() instanceof ServerPlayer player) {
                RitualInfusions.tick(player);
            }
        });
        NeoForge.EVENT_BUS.addListener(EventPriority.HIGHEST, OccultismEvents::onDrops);
        NeoForge.EVENT_BUS.addListener(OccultismEvents::onUseOnBlock);
        NeoForge.EVENT_BUS.addListener(OccultismEvents::onItemPickup);
        NeoForge.EVENT_BUS.addListener(OccultismEvents::onEntityInteract);
    }

    /**
     * Mobs made from a soul only drop what they were given, and nothing that other mods add here.
     */
    private static void onDrops(LivingDropsEvent event) {
        var mob = event.getEntity();
        if (SoulMobs.isFromSoul(mob)) {
            event.getDrops().forEach(mob.level()::addFreshEntity);
            event.setCanceled(true);
        }
    }

    private static void onUseOnBlock(PlayerInteractEvent.RightClickBlock event) {
        var result = RitualInfusions.link(event.getEntity(), event.getItemStack(), event.getPos());
        if (result != InteractionResult.PASS) {
            event.setCanceled(true);
            event.setCancellationResult(result);
        }
    }

    private static void onItemPickup(ItemEntityPickupEvent.Pre event) {
        var entity = event.getItemEntity();
        var allowed = event.canPickup().isTrue() || event.canPickup().isDefault() && !entity.hasPickUpDelay()
                && (entity.getTarget() == null || entity.getTarget().equals(event.getPlayer().getUUID()));
        if (allowed && event.getPlayer() instanceof ServerPlayer player && RitualInfusions.pickUp(player, entity)) {
            event.setCanPickup(TriState.FALSE);
        }
    }

    // Before the mob reacts to the click, such as a villager opening its trades.
    private static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        var caught = SpiritMachineItem.catchSpirit(event.getEntity(), event.getHand(), event.getTarget());
        if (caught != InteractionResult.PASS) {
            event.setCanceled(true);
            event.setCancellationResult(caught);
            return;
        }
        if (event.getItemStack().getItem() instanceof SoulDesignatorItem
                && event.getTarget() instanceof LivingEntity target) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide()));
            if (!event.getLevel().isClientSide()) {
                SoulDesignatorItem.designate(event.getEntity(), event.getItemStack(), target.getType());
            }
        }
    }

    /**
     * Takes one filled container at a time.
     */
    private record ContainerInput(SoulAltarBlockEntity altar) implements IItemHandler {
        @Override
        public int getSlots() {
            return 1;
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            return ItemStack.EMPTY;
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            var absorbed = simulate ? altar.canAbsorb(stack) : altar.absorb(stack);
            return absorbed ? stack.copyWithCount(stack.getCount() - 1) : stack;
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return ItemStack.EMPTY;
        }

        @Override
        public int getSlotLimit(int slot) {
            return 1;
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return MobSouls.getContents(stack) != null;
        }
    }
}
