package appeng.integration.modules.occultism;

import java.util.Collections;
import java.util.Iterator;

import com.klikli_dev.occultism.common.ritual.RitualFactory;
import com.klikli_dev.occultism.registry.OccultismRituals;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.storage.base.InsertionOnlyStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.fabric.api.transfer.v1.transaction.base.SnapshotParticipant;
import net.minecraft.core.Registry;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;

import appeng.integration.modules.occultism.infusion.InfusionRitual;
import appeng.integration.modules.occultism.infusion.RitualInfusions;
import appeng.integration.modules.occultism.machine.SpiritMachineItem;

/**
 * Only load this class if the integration is active.
 */
public final class OccultismEvents {
    private OccultismEvents() {
    }

    public static void init() {
        ItemStorage.SIDED.registerForBlockEntity((altar, side) -> new ContainerInput(altar),
                OccultismContent.SOUL_ALTAR_ENTITY.get());
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
            RitualInfusions.onDeath(entity, source);
            SoulAltarBlockEntity.onDeath(entity);
        });
        Registry.register(OccultismRituals.REGISTRY, InfusionRitual.ID, new RitualFactory(InfusionRitual::new));
        ServerTickEvents.END_SERVER_TICK.register(
                server -> server.getPlayerList().getPlayers().forEach(RitualInfusions::tick));
        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> RitualInfusions.link(player,
                player.getItemInHand(hand), hitResult.getBlockPos()));
        // Before the mob reacts to the click, such as a villager opening its trades.
        UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            var caught = SpiritMachineItem.catchSpirit(player, hand, entity);
            if (caught != InteractionResult.PASS) {
                return caught;
            }
            var stack = player.getItemInHand(hand);
            if (player.isSpectator() || !(stack.getItem() instanceof SoulDesignatorItem)
                    || !(entity instanceof LivingEntity target)) {
                return InteractionResult.PASS;
            }
            if (!level.isClientSide()) {
                SoulDesignatorItem.designate(player, stack, target.getType());
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        });
    }

    /**
     * Takes one filled container per transaction, once that is final, as the network can't undo it.
     */
    private static class ContainerInput extends SnapshotParticipant<ItemVariant>
            implements InsertionOnlyStorage<ItemVariant> {
        private final SoulAltarBlockEntity altar;
        private ItemVariant pending = ItemVariant.blank();

        private ContainerInput(SoulAltarBlockEntity altar) {
            this.altar = altar;
        }

        @Override
        public long insert(ItemVariant resource, long maxAmount, TransactionContext transaction) {
            if (maxAmount < 1 || resource.isBlank() || !pending.isBlank() || !altar.canAbsorb(resource.toStack())) {
                return 0;
            }
            updateSnapshots(transaction);
            pending = resource;
            return 1;
        }

        @Override
        public Iterator<StorageView<ItemVariant>> iterator() {
            return Collections.emptyIterator();
        }

        @Override
        protected ItemVariant createSnapshot() {
            return pending;
        }

        @Override
        protected void readSnapshot(ItemVariant snapshot) {
            pending = snapshot;
        }

        @Override
        protected void onFinalCommit() {
            var stack = pending.toStack();
            pending = ItemVariant.blank();
            // Something else in the same transaction may have filled the network
            if (!altar.absorb(stack)) {
                Block.popResource(altar.getLevel(), altar.getBlockPos(), stack);
            }
        }
    }
}
