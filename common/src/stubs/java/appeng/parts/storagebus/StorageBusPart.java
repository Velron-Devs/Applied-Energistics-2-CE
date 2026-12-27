package appeng.parts.storagebus;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import appeng.api.networking.IGridNode;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.IPartItem;
import appeng.api.storage.IStorageMounts;
import appeng.api.storage.IStorageProvider;
import appeng.api.storage.MEStorage;
import appeng.api.util.AECableType;
import appeng.helpers.IConfigInvHost;
import appeng.helpers.IPriorityHost;
import appeng.menu.ISubMenu;
import appeng.parts.automation.UpgradeablePart;
import appeng.util.ConfigInventory;

public class StorageBusPart extends UpgradeablePart
        implements IGridTickable, IStorageProvider, IPriorityHost, IConfigInvHost {

    public StorageBusPart(IPartItem<?> partItem) {
        super(partItem);
    }

    public void returnToMainMenu(Player player, ISubMenu subMenu) {
    }

    public ItemStack getMainMenuIcon() {
        throw new AssertionError();
    }

    public final void getBoxes(IPartCollisionHelper bch) {
    }

    public final float getCableConnectionLength(AECableType cable) {
        throw new AssertionError();
    }

    public final TickingRequest getTickingRequest(IGridNode node) {
        throw new AssertionError();
    }

    public final TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        throw new AssertionError();
    }

    public MEStorage getInternalHandler() {
        throw new AssertionError();
    }

    public Component getConnectedToDescription() {
        throw new AssertionError();
    }

    public void mountInventories(IStorageMounts mounts) {
    }

    public final int getPriority() {
        throw new AssertionError();
    }

    public final void setPriority(int newValue) {
    }

    public ConfigInventory getConfig() {
        throw new AssertionError();
    }

}
