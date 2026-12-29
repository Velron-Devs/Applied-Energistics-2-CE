package appeng.client.gui.spawner;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Items;

import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AmountFormat;
import appeng.api.stacks.GenericStack;
import appeng.blockentity.spawner.ExperienceLiquefierBlockEntity;
import appeng.client.gui.style.ScreenStyle;
import appeng.core.localization.SpawnerText;
import appeng.menu.spawner.ExperienceLiquefierMenu;
import appeng.util.Platform;

public class ExperienceLiquefierScreen extends SpawnerMachineScreen<ExperienceLiquefierMenu> {
    private final SpawnerButton targetFluid;

    public ExperienceLiquefierScreen(ExperienceLiquefierMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);

        targetFluid = new SpawnerButton(() -> null, menu::cycleFluid)
                .item(() -> Items.BUCKET)
                .tooltip(() -> List.of(SpawnerText.TargetFluid.text(Platform.getFluidDisplayName(
                        BuiltInRegistries.FLUID.get(ResourceLocation.parse(menu.targetFluid))))));
        addToLeftToolbar(targetFluid);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        setStatus();
        setTextContent("tank", getTankText(menu.tankAmount));
        targetFluid.setVisibility(menu.hasDifferentiationCard);
    }

    private static Component getTankText(long amount) {
        var type = AEKeyType.fluids();
        return SpawnerText.TankAmount.text(type.formatAmount(amount, AmountFormat.FULL),
                type.formatAmount(ExperienceLiquefierBlockEntity.getTankCapacity(), AmountFormat.FULL));
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int x, int y) {
        var slot = this.hoveredSlot;
        if (menu.getCarried().isEmpty() && slot != null && menu.isTank(slot) && slot.hasItem()) {
            var lines = new ArrayList<Component>();
            var stack = GenericStack.fromItemStack(slot.getItem());
            if (stack != null) {
                lines.add(stack.what().getDisplayName());
                lines.add(getTankText(stack.amount()));
            }
            drawTooltip(guiGraphics, x, y, lines);
        } else {
            super.renderTooltip(guiGraphics, x, y);
        }
    }
}
