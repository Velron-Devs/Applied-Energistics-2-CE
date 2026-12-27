package appeng.parts.p2p;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.api.mana.ManaReceiver;
import velrondevs.botania.api.mana.spark.ManaSpark;
import velrondevs.botania.api.mana.spark.SparkAttachable;

import appeng.api.networking.IGridNode;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.core.AppEng;
import appeng.items.parts.PartModels;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.compat.ExactManaReceiver;
import appeng.resourcecells.compat.ManaAccess;

/**
 * Carries mana one way. To Botania, its input is like a mana pool: spreaders shoot at it, and a spark can sit on top.
 * Since nothing pushes mana out of a pool by itself, the input also takes it out of what it faces.
 * <p>
 * Taken from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593), adapted from Applied Botanics (LGPL-3.0, ramidzkh).
 */
public class ManaP2PTunnelPart extends CapabilityP2PTunnelPart<ManaP2PTunnelPart, ManaReceiver>
        implements IGridTickable {
    private static final P2PModels MODELS = new P2PModels(AppEng.makeId("part/p2p/p2p_tunnel_mana"));

    private final InputHandler input = new InputHandler();

    public ManaP2PTunnelPart(IPartItem<?> partItem) {
        super(partItem, BotaniaCapabilities.MANA_RECEIVER);
        inputHandler = input;
        outputHandler = null;
        emptyHandler = new EmptyHandler();
        getMainNode().addService(IGridTickable.class, this);
    }

    @PartModels
    public static List<IPartModel> getModels() {
        return MODELS.getModels();
    }

    @Override
    public IPartModel getStaticModels() {
        return MODELS.getModel(this.isPowered(), this.isActive());
    }

    @Nullable
    public SparkAttachable getSparkAttachable() {
        return isOutput() ? null : input;
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 20, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        return !isOutput() && getMainNode().isActive() && takeFromAdjacent() > 0
                ? TickRateModulation.URGENT
                : TickRateModulation.SLOWER;
    }

    private int takeFromAdjacent() {
        try (var guard = getAdjacentCapability()) {
            var source = guard.get();
            var fits = input.insert(ManaAccess.extract(source, Integer.MAX_VALUE, true), true);
            var taken = ManaAccess.extract(source, fits, false);
            var sent = input.insert(taken, false);
            if (sent < taken) {
                ManaAccess.insert(source, taken - sent, false);
            }
            return sent;
        }
    }

    private class InputHandler implements ManaPool, SparkAttachable, ExactManaReceiver {
        /**
         * Everyone gets the same share, and what one can't take goes to the others.
         */
        @Override
        public int insert(int amount, boolean simulate) {
            var outputs = new ArrayList<>(getOutputs());
            Collections.shuffle(outputs);
            var room = new int[outputs.size()];
            for (int i = 0; i < room.length; i++) {
                room[i] = give(outputs.get(i), amount, true);
            }
            int inserted = 0;
            for (int i = 0; i < room.length; i++) {
                // What the outputs after this one can't take
                long others = 0;
                for (int j = i + 1; j < room.length; j++) {
                    others += room[j];
                }
                int left = amount - inserted;
                int share = (int) Math.max(left / (room.length - i), left - others);
                share = Math.min(share, room[i]);
                inserted += simulate ? share : give(outputs.get(i), share, false);
            }
            if (inserted > 0 && !simulate) {
                deductTransportCost(inserted, ResourceType.MANA.keyType());
            }
            return inserted;
        }

        private static int give(ManaP2PTunnelPart output, int amount, boolean simulate) {
            try (var guard = output.getAdjacentCapability()) {
                return ManaAccess.insert(guard.get(), amount, simulate);
            }
        }

        @Override
        public int extract(int amount, boolean simulate) {
            return 0;
        }

        @Override
        public Level getManaReceiverLevel() {
            return getLevel();
        }

        @Override
        public BlockPos getManaReceiverPos() {
            return getBlockEntity().getBlockPos();
        }

        @Override
        public int getCurrentMana() {
            return 0;
        }

        @Override
        public int getMaxMana() {
            return getAvailableSpaceForMana();
        }

        @Override
        public boolean isFull() {
            return insert(1, true) == 0;
        }

        @Override
        public void receiveMana(int mana) {
            if (mana > 0) {
                insert(mana, false);
            }
        }

        @Override
        public boolean canReceiveManaFromBursts() {
            return !isFull();
        }

        @Override
        public boolean isOutputtingPower() {
            return false;
        }

        @Override
        public Optional<DyeColor> getColor() {
            return Optional.empty();
        }

        @Override
        public void setColor(Optional<DyeColor> color) {
        }

        @Override
        public boolean canAttachSpark(ItemStack stack) {
            return true;
        }

        @Nullable
        @Override
        public ManaSpark getAttachedSpark() {
            return ManaAccess.findSpark(getLevel(), getManaReceiverPos());
        }

        @Override
        public int getAvailableSpaceForMana() {
            return insert(Integer.MAX_VALUE, true);
        }

        @Override
        public boolean areIncomingTranfersDone() {
            return isFull();
        }
    }

    private class EmptyHandler implements ExactManaReceiver, ManaReceiver {
        @Override
        public int insert(int amount, boolean simulate) {
            return 0;
        }

        @Override
        public int extract(int amount, boolean simulate) {
            return 0;
        }

        @Override
        public Level getManaReceiverLevel() {
            return getLevel();
        }

        @Override
        public BlockPos getManaReceiverPos() {
            return getBlockEntity().getBlockPos();
        }

        @Override
        public int getCurrentMana() {
            return 0;
        }

        @Override
        public boolean isFull() {
            return true;
        }

        @Override
        public void receiveMana(int mana) {
        }

        @Override
        public boolean canReceiveManaFromBursts() {
            return false;
        }
    }
}
