package appeng.parts.automation;

import net.minecraft.world.item.enchantment.ItemEnchantments;

import appeng.api.networking.IGridNode;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.IPartItem;
import appeng.api.util.AECableType;
import appeng.parts.AEBasePart;

public class AnnihilationPlanePart extends AEBasePart implements IGridTickable {

    public AnnihilationPlanePart(IPartItem<?> partItem) {
        super(partItem);
    }

    public ItemEnchantments getEnchantments() {
        throw new AssertionError();
    }

    public void getBoxes(IPartCollisionHelper bch) {
    }

    public float getCableConnectionLength(AECableType cable) {
        throw new AssertionError();
    }

    public TickingRequest getTickingRequest(IGridNode node) {
        throw new AssertionError();
    }

    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        throw new AssertionError();
    }

}
