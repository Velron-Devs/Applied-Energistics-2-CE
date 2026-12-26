package appeng.resourcecells.compat;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.api.mana.ManaReceiver;

import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SingleResourceFacade;
import appeng.resourcecells.SingleResourceStrategy;

/**
 * Only load this class if Botania Revived is installed.
 * <p>
 * Only mana pools are supported: other mana receivers don't tell how much mana they can still take.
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
            return receiver instanceof ManaPool pool ? pool.getCurrentMana() : 0;
        }

        @Override
        protected boolean canExtractAny() {
            return receiver instanceof ManaPool;
        }

        @Override
        protected int insertAmount(int amount, boolean simulate) {
            if (!(receiver instanceof ManaPool pool)) {
                return 0;
            }
            var accepted = Math.max(0, Math.min(amount, pool.getMaxMana() - pool.getCurrentMana()));
            if (accepted > 0 && !simulate) {
                pool.receiveMana(accepted);
            }
            return accepted;
        }

        @Override
        protected int extractAmount(int amount, boolean simulate) {
            if (!(receiver instanceof ManaPool pool)) {
                return 0;
            }
            var extracted = Math.max(0, Math.min(amount, pool.getCurrentMana()));
            if (extracted > 0 && !simulate) {
                pool.receiveMana(-extracted);
            }
            return extracted;
        }
    }
}
