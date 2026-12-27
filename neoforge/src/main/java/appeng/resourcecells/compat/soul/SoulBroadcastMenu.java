package appeng.resourcecells.compat.soul;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.implementations.UpgradeableMenu;

/**
 * The Soul Broadcast's screen: its Range Card slots, how many machines it links and how many of them work (and so are
 * accelerated), how far it reaches (shown by {@code SoulBroadcastScreen}), and the list of its machines, read from the
 * broadcast itself, which syncs them to the client. A machine can be unlinked from there.
 */
public class SoulBroadcastMenu extends UpgradeableMenu<SoulBroadcastBlockEntity> {
    public static final MenuType<SoulBroadcastMenu> TYPE = MenuTypeBuilder
            .create(SoulBroadcastMenu::new, SoulBroadcastBlockEntity.class)
            .build("soul_broadcast");

    private static final String UNLINK = "unlinkMachine";

    @GuiSync(10)
    public int linkedMachines;
    @GuiSync(11)
    public int range;
    @GuiSync(12)
    public int acceleratedMachines;

    public SoulBroadcastMenu(MenuType<SoulBroadcastMenu> type, int id, Inventory playerInventory,
            SoulBroadcastBlockEntity host) {
        super(type, id, playerInventory, host);
        registerClientAction(UNLINK, Long.class, machine -> unlink(BlockPos.of(machine)));
    }

    /** Unlinks one of the broadcast's machines; from the client, asks the server to. */
    public void unlink(BlockPos machine) {
        if (isClientSide()) {
            sendClientAction(UNLINK, machine.asLong());
        } else {
            getHost().unlinkMachine(machine);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            var host = getHost();
            linkedMachines = host.getMachines().size();
            range = host.getRange();
            acceleratedMachines = host.getAcceleratedMachines();
        }
        super.broadcastChanges();
    }
}
