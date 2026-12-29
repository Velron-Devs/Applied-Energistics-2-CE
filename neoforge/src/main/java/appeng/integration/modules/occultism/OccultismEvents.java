package appeng.integration.modules.occultism;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.items.IItemHandler;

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
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, (LivingDeathEvent event) -> SoulAltarBlockEntity
                .onDeath(event.getEntity()));
        NeoForge.EVENT_BUS.addListener(OccultismEvents::onEntityInteract);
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
