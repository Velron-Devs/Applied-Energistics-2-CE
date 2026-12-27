package appeng.items.tools;

import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.implementations.menuobjects.IMenuItem;
import appeng.items.AEBaseItem;
import appeng.items.contents.PortableCellWorkbenchMenuHost;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.CellWorkbenchMenu;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.locator.MenuLocators;

public class PortableCellWorkbenchItem extends AEBaseItem implements IMenuItem {
    public PortableCellWorkbenchItem(Properties properties) {
        super(properties);
    }

    @Override
    public PortableCellWorkbenchMenuHost getMenuHost(Player player, ItemMenuHostLocator locator,
            @Nullable BlockHitResult hitResult) {
        return new PortableCellWorkbenchMenuHost(this, player, locator);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            MenuOpener.open(CellWorkbenchMenu.PORTABLE_TYPE, player, MenuLocators.forHand(player, hand));
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }

    private static ItemStack getCell(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).copyOne();
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines,
            TooltipFlag advancedTooltips) {
        var cell = getCell(stack);
        if (!cell.isEmpty()) {
            lines.add(cell.getHoverName().copy().withStyle(ChatFormatting.GRAY));
        }
    }

    /**
     * Shows what is in the cell.
     */
    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        return getCell(stack).getTooltipImage();
    }
}
