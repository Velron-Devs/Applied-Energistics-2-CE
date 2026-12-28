package appeng.client.gui.spawner;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.stacks.GenericStack;
import appeng.client.gui.Icon;
import appeng.client.gui.style.ScreenStyle;
import appeng.blockentity.spawner.ExperienceLiquefierBlockEntity;
import appeng.core.localization.SpawnerText;
import appeng.menu.spawner.ExperienceLiquefierMenu;

public class ExperienceLiquefierScreen extends SpawnerMachineScreen<ExperienceLiquefierMenu> {
    private final SpawnerButton targetFluid;

    public ExperienceLiquefierScreen(ExperienceLiquefierMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);

        targetFluid = new SpawnerButton(() -> Icon.TYPE_FILTER_FLUIDS, menu::cycleFluid)
                .tooltip(() -> List.of(SpawnerText.TargetFluid.text(menu.targetFluid)));
        addToLeftToolbar(targetFluid);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        setStatus();
        setTextContent("tank",
                SpawnerText.TankAmount.text(menu.tankAmount, ExperienceLiquefierBlockEntity.CAPACITY));
        targetFluid.setVisibility(menu.hasDifferentiationCard);
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int x, int y) {
        var slot = this.hoveredSlot;
        if (menu.getCarried().isEmpty() && slot != null && menu.isTank(slot) && slot.hasItem()) {
            var lines = new ArrayList<Component>();
            var stack = GenericStack.fromItemStack(slot.getItem());
            if (stack != null) {
                lines.add(stack.what().getDisplayName());
                lines.add(SpawnerText.TankAmount.text(stack.amount(), ExperienceLiquefierBlockEntity.CAPACITY));
            }
            drawTooltip(guiGraphics, x, y, lines);
        } else {
            super.renderTooltip(guiGraphics, x, y);
        }
    }
}
