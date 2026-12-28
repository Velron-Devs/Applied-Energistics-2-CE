package appeng.api.integrations.botania;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.api.mana.ManaReceiver;
import velrondevs.botania.api.mana.spark.ManaSpark;
import velrondevs.botania.api.mana.spark.SparkAttachable;

import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.core.AppEng;
import appeng.items.parts.PartModels;
import appeng.parts.p2p.CapabilityP2PTunnelPart;
import appeng.parts.p2p.P2PModels;
import appeng.resourcecells.ResourceType;

/**
 * Carries mana from the input to the outputs. Ported from Applied Botanics.
 */
public class ManaP2PTunnelPart extends CapabilityP2PTunnelPart<ManaP2PTunnelPart, ManaReceiver> {
    private static final P2PModels MODELS = new P2PModels(AppEng.makeId("part/p2p/p2p_tunnel_mana"));

    private final SparkAttachable sparkAttachable = new InputSparkAttachable();

    public ManaP2PTunnelPart(IPartItem<?> partItem) {
        super(partItem, BotaniaCapabilities.MANA_RECEIVER);
        inputHandler = new InputHandler();
        emptyHandler = new EmptyHandler();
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
        return isOutput() ? null : sparkAttachable;
    }

    private int getOutputSpace() {
        long space = 0;
        for (var output : getOutputs()) {
            try (var guard = output.getAdjacentCapability()) {
                space += ManaSpace.of(guard.get());
            }
        }
        return (int) Math.min(Integer.MAX_VALUE, space);
    }

    /**
     * Splits the mana evenly; what one output cannot take goes to the others.
     */
    private void distribute(int mana) {
        var outputs = new ArrayList<>(getOutputStream().toList());
        Collections.shuffle(outputs);

        var remaining = mana;
        for (var pass = 0; pass < 2 && remaining > 0; pass++) {
            for (var i = 0; i < outputs.size() && remaining > 0; i++) {
                var left = outputs.size() - i;
                var share = remaining / left + (remaining % left == 0 ? 0 : 1);
                try (var guard = outputs.get(i).getAdjacentCapability()) {
                    var receiver = guard.get();
                    var accepted = Math.min(share, ManaSpace.of(receiver));
                    if (accepted > 0) {
                        receiver.receiveMana(accepted);
                        remaining -= accepted;
                    }
                }
            }
        }

        deductTransportCost(mana - remaining, ResourceType.MANA.keyType());
    }

    private class InputSparkAttachable implements SparkAttachable {
        @Override
        public boolean canAttachSpark(ItemStack stack) {
            return true;
        }

        @Override
        public int getAvailableSpaceForMana() {
            return getOutputSpace();
        }

        @Override
        public ManaSpark getAttachedSpark() {
            var above = Vec3.atLowerCornerOf(getBlockEntity().getBlockPos().above());
            var sparks = getLevel().getEntitiesOfClass(Entity.class, new AABB(above, above.add(1, 1, 1)),
                    entity -> entity instanceof ManaSpark);
            return sparks.size() == 1 ? (ManaSpark) sparks.getFirst() : null;
        }

        @Override
        public boolean areIncomingTranfersDone() {
            return getOutputSpace() == 0;
        }
    }

    /**
     * A pool that is always empty and has the room of all outputs, so that nothing can be drawn from the input.
     */
    private class InputHandler implements ManaPool {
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
            return getOutputSpace();
        }

        @Override
        public boolean isFull() {
            return getOutputSpace() == 0;
        }

        @Override
        public void receiveMana(int mana) {
            if (mana > 0) {
                distribute(mana);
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
    }

    private class EmptyHandler implements ManaReceiver {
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
