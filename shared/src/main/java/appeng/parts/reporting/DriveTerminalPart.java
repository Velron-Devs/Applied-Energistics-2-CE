package appeng.parts.reporting;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.api.storage.ILinkStatus;
import appeng.helpers.INetworkTerminalHost;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.DriveTerminalMenu;
import appeng.menu.locator.MenuLocators;
import appeng.parts.PartModel;

/**
 * Terminal to inspect and swap the storage cells of all drives on the network.
 */
public class DriveTerminalPart extends AbstractDisplayPart implements INetworkTerminalHost {

    // TODO: Reuses the pattern access terminal models until the drive terminal has its own textures
    public static final IPartModel MODELS_OFF = new PartModel(MODEL_BASE, PatternAccessTerminalPart.MODEL_OFF,
            MODEL_STATUS_OFF);
    public static final IPartModel MODELS_ON = new PartModel(MODEL_BASE, PatternAccessTerminalPart.MODEL_ON,
            MODEL_STATUS_ON);
    public static final IPartModel MODELS_HAS_CHANNEL = new PartModel(MODEL_BASE, PatternAccessTerminalPart.MODEL_ON,
            MODEL_STATUS_HAS_CHANNEL);

    public DriveTerminalPart(IPartItem<?> partItem) {
        super(partItem, true);
    }

    @Override
    public boolean onUseWithoutItem(Player player, Vec3 pos) {
        if (!super.onUseWithoutItem(player, pos) && !isClientSide()) {
            MenuOpener.open(DriveTerminalMenu.TYPE, player, MenuLocators.forPart(this));
        }
        return true;
    }

    @Override
    public ILinkStatus getLinkStatus() {
        return ILinkStatus.ofManagedNode(getMainNode());
    }

    @Override
    public IPartModel getStaticModels() {
        return this.selectModel(MODELS_OFF, MODELS_ON, MODELS_HAS_CHANNEL);
    }
}
