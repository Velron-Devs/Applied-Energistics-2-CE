package appeng.menu.astral;

import java.util.function.BooleanSupplier;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.core.definitions.astral.AstralContent;
import appeng.helpers.astral.MachineUpgrades;
import appeng.parts.AEBasePart;

/** Shared by machines and cable parts without an inventory screen of their own. */
public final class UpgradeMenu extends UpgradableMenu {
    private final Player owner;
    private final BooleanSupplier valid;

    public UpgradeMenu(int id, Inventory inventory) {
        this(id, inventory, null, () -> inventory.player.level().isClientSide());
    }

    private UpgradeMenu(int id, Inventory inventory, MachineUpgrades cards, BooleanSupplier valid) {
        super(AstralContent.UPGRADE_MENU.get(), id);
        this.owner = inventory.player;
        this.valid = valid;
        addInventory(inventory, 19, 97, 0, cards, 94, 49);
    }

    public static InteractionResult open(Player player, BlockEntity tile, MachineUpgrades cards) {
        return open(player, tile, tile.getBlockState().getBlock().getName(), cards, () -> true);
    }

    public static boolean openPart(Player player, AEBasePart part, MachineUpgrades cards) {
        var host = part.getHost();
        var side = part.getSide();
        return open(player, part.getBlockEntity(), part.getPartItem().asItem().getDescription(), cards,
                () -> host.getPart(side) == part).consumesAction();
    }

    private static InteractionResult open(Player player, BlockEntity tile, Component title,
            MachineUpgrades cards, BooleanSupplier attached) {
        if (player.isSpectator())
            return InteractionResult.PASS;
        var level = player.level();
        var pos = tile.getBlockPos();
        if (!level.isClientSide()) {
            player.openMenu(new SimpleMenuProvider((id, inventory, owner) -> new UpgradeMenu(id, inventory, cards,
                    () -> owner.level() == level && !tile.isRemoved() && level.getBlockEntity(pos) == tile
                            && attached.getAsBoolean() && owner.distanceToSqr(pos.getCenter()) <= 64),
                    title));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public boolean stillValid(Player player) {
        return player == owner && !player.isSpectator() && valid.getAsBoolean();
    }
}
