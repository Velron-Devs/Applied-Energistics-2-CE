package appeng.client.gui.spawner;

import java.util.List;
import java.util.Locale;

import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.ActionItems;
import appeng.api.orientation.RelativeSide;
import appeng.api.parts.IPartHost;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.ActionButton;
import appeng.client.gui.widgets.TabButton;
import appeng.core.localization.SpawnerText;
import appeng.menu.spawner.SpawnerMachineMenu;
import appeng.menu.SlotSemantics;

/**
 * Picks the sides the machine outputs to. Every button shows the block on its side.
 */
class OutputSidesScreen<C extends SpawnerMachineMenu<?>, P extends AEBaseScreen<C>> extends AESubScreen<C, P> {
    OutputSidesScreen(P parent) {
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
                    () -> menu.isSideEnabled(side) ? Icon.VALID : Icon.INVALID,
                    () -> menu.toggleSide(side.get3DDataValue()))
                            .item(() -> menu.isSideEnabled(side) && shown != net.minecraft.world.item.Items.AIR
                                    ? shown
                                    : null)
                            .tooltip(() -> List.of(
                                    net.minecraft.network.chat.Component.literal(name(side)),
                                    menu.isSideEnabled(side) ? SpawnerText.SideEnabled.text()
                                            : SpawnerText.SideDisabled.text()));
            widgets.add(relative.name().toLowerCase(Locale.ROOT), button);
        }
    }

    private static String name(Direction side) {
        return side.getName().substring(0, 1).toUpperCase(Locale.ROOT) + side.getName().substring(1);
    }

    @Override
    protected void init() {
        super.init();
        setSlotsHidden(SlotSemantics.TOOLBOX, true);
    }
}
