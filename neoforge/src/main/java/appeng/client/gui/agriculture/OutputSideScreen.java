package appeng.client.gui.agriculture;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.ActionItems;
import appeng.api.orientation.RelativeSide;
import appeng.blockentity.networking.CableBusBlockEntity;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.ActionButton;
import appeng.client.gui.widgets.TabButton;
import appeng.core.localization.AgricultureText;
import appeng.menu.SlotSemantics;
import appeng.menu.agriculture.ChamberMenu;

/**
 * Picks the sides the products are pushed to. Each button shows the neighbor on that side.
 */
public class OutputSideScreen<M extends ChamberMenu<?>> extends AESubScreen<M, ChamberScreen<M>> {
    private final Map<Direction, TabButton> buttons = new EnumMap<>(Direction.class);
    private final Map<Direction, AgricultureText> names = new EnumMap<>(Direction.class);

    public OutputSideScreen(ChamberScreen<M> parent) {
        super(parent, "/screens/agriculture_output_sides.json");
        var host = menu.getHost();

        widgets.add("return", new TabButton(Icon.BACK,
                new ItemStack(host.getBlockState().getBlock()).getHoverName(), button -> returnToParent()));
        var clear = new ActionButton(ActionItems.S_CLOSE, action -> menu.setOutputSides(0));
        clear.setHalfSize(true);
        clear.setDisableBackground(true);
        clear.setMessage(AgricultureText.ClearOutputSides.text());
        widgets.add("clear", clear);

        for (var relative : RelativeSide.values()) {
            var side = host.getOrientation().getSide(relative);
            var button = new TabButton(neighbor(side), AgricultureText.OutputSides.text(), pressed -> {
                menu.setOutputSides(menu.outputSides ^ 1 << side.get3DDataValue());
                pressed.setFocused(false);
            });
            button.setStyle(TabButton.Style.HORIZONTAL);
            buttons.put(side, button);
            names.put(side, switch (relative) {
                case FRONT -> AgricultureText.Front;
                case BACK -> AgricultureText.Back;
                case TOP -> AgricultureText.Top;
                case BOTTOM -> AgricultureText.Bottom;
                case LEFT -> AgricultureText.Left;
                case RIGHT -> AgricultureText.Right;
            });
            widgets.add(relative.name().toLowerCase(Locale.ROOT), button);
        }
    }

    private ItemStack neighbor(Direction side) {
        var host = menu.getHost();
        var level = host.getLevel();
        var pos = host.getBlockPos().relative(side);
        if (level.getBlockEntity(pos) instanceof CableBusBlockEntity cable) {
            var part = cable.getPart(side.getOpposite());
            if (part != null) {
                return new ItemStack(part.getPartItem());
            }
        }
        return new ItemStack(level.getBlockState(pos).getBlock());
    }

    @Override
    protected void init() {
        super.init();
        setSlotsHidden(SlotSemantics.TOOLBOX, true);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        buttons.forEach((side, button) -> {
            boolean enabled = (menu.outputSides & 1 << side.get3DDataValue()) != 0;
            var text = enabled ? AgricultureText.SideEnabled : AgricultureText.SideDisabled;
            button.setSelected(enabled);
            button.setMessage(text.text(names.get(side).text()));
        });
    }
}
