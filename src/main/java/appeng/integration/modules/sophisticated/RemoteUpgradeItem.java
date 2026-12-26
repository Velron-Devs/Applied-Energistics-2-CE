package appeng.integration.modules.sophisticated;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;

import net.p3pp3rf1y.sophisticatedcore.upgrades.IUpgradeCountLimitConfig;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeGroup;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeItemBase;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeType;

import appeng.api.ids.AEComponents;
import appeng.api.implementations.blockentities.IWirelessAccessPoint;
import appeng.api.networking.GridHelper;
import appeng.core.localization.GuiText;
import appeng.core.localization.Tooltips;

public class RemoteUpgradeItem extends UpgradeItemBase<RemoteUpgradeWrapper> {
    private final RemoteKind kind;
    private final UpgradeType<RemoteUpgradeWrapper> type;

    public RemoteUpgradeItem(RemoteKind kind) {
        super(limit(kind));
        this.kind = kind;
        this.type = new UpgradeType<>((storage, upgrade, saveHandler) -> kind == RemoteKind.PICKUP
                ? new RemotePickupWrapper(storage, upgrade, saveHandler)
                : new RemoteUpgradeWrapper(storage, upgrade, saveHandler));
    }

    private static IUpgradeCountLimitConfig limit(RemoteKind kind) {
        return new IUpgradeCountLimitConfig() {
            @Override
            public int getMaxUpgradesPerStorage(String storageType, net.minecraft.resources.ResourceLocation id) {
                return !kind.backpackOnly() || "backpack".equals(storageType) ? 1 : 0;
            }

            @Override
            public int getMaxUpgradesInGroupPerStorage(String storageType, UpgradeGroup group) {
                return Integer.MAX_VALUE;
            }
        };
    }

    public RemoteKind kind() {
        return kind;
    }

    @Override
    public UpgradeType<RemoteUpgradeWrapper> getType() {
        return type;
    }

    @Override
    public List<UpgradeConflictDefinition> getUpgradeConflicts() {
        return List.of();
    }

    /**
     * Shift + right click on a wireless access point, or any other block of a network, links the upgrade.
     */
    @Override
    public InteractionResult useOn(UseOnContext context) {
        var player = context.getPlayer();
        var level = context.getLevel();
        var pos = context.getClickedPos();
        if (player == null || !player.isSecondaryUseActive() || !isNetworkBlock(level, pos)) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            if (!level.mayInteract(player, pos) || !player.mayBuild()) {
                return InteractionResult.FAIL;
            }
            context.getItemInHand().set(AEComponents.WIRELESS_LINK_TARGET, GlobalPos.of(level.dimension(), pos));
            player.displayClientMessage(Component.translatable("ae2remote.linked"), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    private static boolean isNetworkBlock(net.minecraft.world.level.Level level, BlockPos pos) {
        if (level.getBlockEntity(pos) instanceof IWirelessAccessPoint) {
            return true;
        }
        var host = GridHelper.getNodeHost(level, pos);
        if (host != null) {
            for (var side : Direction.values()) {
                if (host.getGridNode(side) != null) {
                    return true;
                }
            }
        }
        // Grid nodes only exist on the server, the client predicts based on the block entity
        return level.isClientSide() && host != null;
    }

    public static boolean isLinked(ItemStack stack) {
        return stack.has(AEComponents.WIRELESS_LINK_TARGET);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip,
            TooltipFlag flag) {
        tooltip.add(Component.translatable("ae2remote.tooltip." + kind.itemId()));
        if (kind.backpackOnly()) {
            tooltip.add(Component.translatable("ae2remote.backpack_only"));
        }
        tooltip.add(isLinked(stack) ? Tooltips.of(GuiText.Linked, Tooltips.GREEN)
                : Tooltips.of(GuiText.Unlinked, Tooltips.RED));
    }
}
