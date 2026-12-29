package appeng.client.gui.spawner;

import java.util.List;
import java.util.Locale;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import appeng.api.config.ActionItems;
import appeng.api.orientation.RelativeSide;
import appeng.api.parts.IPartHost;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.ActionButton;
import appeng.client.gui.widgets.TabButton;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.SpawnerText;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.UpgradeableMenu;
import appeng.menu.interfaces.IOutputSidesMenu;

/**
 * Picks the sides the machine outputs to. Every button shows the block on its side.
 */
public class OutputSidesScreen<C extends UpgradeableMenu<? extends AEBaseBlockEntity> & IOutputSidesMenu, P extends AEBaseScreen<C>>
        extends AESubScreen<C, P> {
    public OutputSidesScreen(P parent) {
        super(parent, "/screens/spawner_output_sides.json");
        var host = menu.getHost();

        widgets.add("return", new TabButton(new ItemStack(host.getBlockState().getBlock()),
                host.getBlockState().getBlock().getName(), button -> returnToParent()));

        var clear = new ActionButton(ActionItems.S_CLOSE, button -> menu.clearSides());
        clear.setHalfSize(true);
        clear.setDisableBackground(true);
        widgets.add("clear", clear);

        var level = host.getLevel();
        for (var relative : RelativeSide.values()) {
            var side = host.getOrientation().getSide(relative);
            var pos = host.getBlockPos().relative(side);

            var item = level.getBlockState(pos).getBlock().asItem();
            if (level.getBlockEntity(pos) instanceof IPartHost partHost
                    && partHost.getPart(side.getOpposite()) != null) {
                item = partHost.getPart(side.getOpposite()).getPartItem().asItem();
            }
            var shown = item;

            var button = new SpawnerButton(
                    () -> menu.isSideEnabled(side) ? Icon.AUTO_EXPORT_ON : Icon.INVALID,
                    () -> menu.toggleSide(side.get3DDataValue()))
                    .item(() -> menu.isSideEnabled(side) && shown != Items.AIR
                            ? shown
                            : null)
                    .tooltip(() -> List.of(
                            name(relative),
                            menu.isSideEnabled(side) ? SpawnerText.SideEnabled.text()
                                    : SpawnerText.SideDisabled.text()));
            widgets.add(relative.name().toLowerCase(Locale.ROOT), button);
        }
    }

    private static Component name(RelativeSide side) {
        return switch (side) {
            case FRONT -> ButtonToolTips.SideFront.text();
            case BACK -> ButtonToolTips.SideBack.text();
            case TOP -> ButtonToolTips.SideTop.text();
            case BOTTOM -> ButtonToolTips.SideBottom.text();
            case LEFT -> ButtonToolTips.SideLeft.text();
            case RIGHT -> ButtonToolTips.SideRight.text();
        };
    }

    @Override
    protected void init() {
        super.init();
        setSlotsHidden(SlotSemantics.TOOLBOX, true);
    }
}
