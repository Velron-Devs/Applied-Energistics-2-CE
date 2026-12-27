package appeng.parts.automation;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.IPartItem;
import appeng.api.storage.IStorageMounts;
import appeng.api.storage.IStorageProvider;
import appeng.api.util.AECableType;
import appeng.helpers.IConfigInvHost;
import appeng.helpers.IPriorityHost;
import appeng.menu.ISubMenu;
import appeng.util.ConfigInventory;

public class FormationPlanePart extends UpgradeablePart implements IStorageProvider, IPriorityHost, IConfigInvHost {
    public FormationPlanePart(IPartItem<?> partItem) {
        super(partItem);
    }

    public void getBoxes(IPartCollisionHelper bch) {
    }

    public float getCableConnectionLength(AECableType cable) {
        throw new AssertionError();
    }

    public int getPriority() {
        throw new AssertionError();
    }

    public void setPriority(int newValue) {
    }

    public void mountInventories(IStorageMounts mounts) {
    }

    public void returnToMainMenu(Player player, ISubMenu subMenu) {
    }

    public ItemStack getMainMenuIcon() {
        throw new AssertionError();
    }

    public ConfigInventory getConfig() {
        throw new AssertionError();
    }

}
