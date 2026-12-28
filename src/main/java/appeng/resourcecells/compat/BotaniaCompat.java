package appeng.resourcecells.compat;

import appeng.api.integrations.botania.BotaniaMod;
import appeng.api.integrations.botania.ManaSpace;
import appeng.api.integrations.botania.NetworkManaPool;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SingleResourceFacade;
import appeng.resourcecells.SingleResourceStrategy;
import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.api.mana.ManaReceiver;

/**
 * Only load this class if Botania Revived is installed.
 * <p>
 * Mana can only be taken from mana pools. It can be put into pools and into the receivers that tell how much mana they
 * can still take, such as spreaders and altars. Pools that show the mana of an ME network are left alone.
 */
public final class BotaniaCompat {
    private BotaniaCompat() {
    }

    public static void init() {
        SingleResourceStrategy.register(ResourceType.MANA, BotaniaCapabilities.MANA_RECEIVER, ManaFacade::new);
    }

    private static class ManaFacade extends SingleResourceFacade {
        private final ManaReceiver receiver;

        ManaFacade(ManaReceiver receiver) {
            super(ResourceType.MANA);
            this.receiver = receiver;
        }

        @Override
        protected long getStored() {
            return canExtractAny() ? ((ManaPool) receiver).getCurrentMana() : 0;
        }

        @Override
        protected boolean canExtractAny() {
            return receiver instanceof ManaPool && !(receiver instanceof NetworkManaPool);
        }

        @Override
        protected int insertAmount(int amount, boolean simulate) {
            if (receiver instanceof NetworkManaPool || !(receiver instanceof ManaPool) && !BotaniaMod.isActive()) {
                return 0;
            }
            var accepted = Math.max(0, Math.min(amount, ManaSpace.of(receiver)));
            if (accepted > 0 && !simulate) {
                receiver.receiveMana(accepted);
            }
            return accepted;
        }

        @Override
        protected int extractAmount(int amount, boolean simulate) {
            if (!canExtractAny()) {
                return 0;
            }
            var pool = (ManaPool) receiver;
            var extracted = Math.max(0, Math.min(amount, pool.getCurrentMana()));
            if (extracted > 0 && !simulate) {
                pool.receiveMana(-extracted);
            }
            return extracted;
        }
    }
}
