package appeng.integration.modules.occultism.machine;

import java.util.List;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import appeng.menu.AEBaseMenu;
import appeng.menu.guisync.GuiSync;
import appeng.menu.guisync.PacketWritable;
import appeng.menu.implementations.MenuTypeBuilder;

public class LampWardenMenu extends AEBaseMenu {
    public static final MenuType<LampWardenMenu> TYPE = MenuTypeBuilder
            .create(LampWardenMenu::new, LampWardenBlockEntity.class)
            .build("lamp_warden");

    private static final String ACTION_SET_BEST = "setBest";
    private static final int REFRESH_TICKS = 10;

    /**
     * @param wear In percent
     */
    public record Lamp(ItemStack stack, int wear) {
    }

    /** One for each mineshaft. */
    public record Lamps(List<Lamp> list) implements PacketWritable {
        public Lamps(RegistryFriendlyByteBuf data) {
            this(data.readList(b -> new Lamp(ItemStack.OPTIONAL_STREAM_CODEC.decode(data), data.readVarInt())));
        }

        @Override
        public void writeToPacket(RegistryFriendlyByteBuf data) {
            data.writeCollection(list, (b, lamp) -> {
                ItemStack.OPTIONAL_STREAM_CODEC.encode(data, lamp.stack);
                data.writeVarInt(lamp.wear);
            });
        }
    }

    @GuiSync(20)
    public Lamps lamps = new Lamps(List.of());
    @GuiSync(21)
    public boolean best;
    @GuiSync(22)
    public long swaps;
    @GuiSync(23)
    public int ordered;
    @GuiSync(24)
    public boolean online;

    private final LampWardenBlockEntity host;
    private int ticksUntilRefresh;

    public LampWardenMenu(MenuType<LampWardenMenu> type, int id, Inventory playerInventory,
            LampWardenBlockEntity host) {
        super(type, id, playerInventory, host);
        this.host = host;
        registerClientAction(ACTION_SET_BEST, Boolean.class, this::setBest);
    }

    public void setBest(boolean best) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_BEST, best);
        } else {
            host.setUsingBest(best);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            best = host.isUsingBest();
            swaps = host.getSwaps();
            ordered = host.getOrdered();
            online = host.getMainNode().isActive();
            if (--ticksUntilRefresh <= 0) {
                ticksUntilRefresh = REFRESH_TICKS;
                lamps = new Lamps(host.getLamps().stream().map(LampWardenMenu::describe).toList());
            }
        }
        super.broadcastChanges();
    }

    /**
     * Without its exact wear, which would be sent again all the time.
     */
    private static Lamp describe(ItemStack lamp) {
        var stack = lamp.copy();
        var wear = lamp.isDamageableItem() ? 100 * lamp.getDamageValue() / lamp.getMaxDamage() : 0;
        if (lamp.isDamageableItem()) {
            stack.setDamageValue(lamp.getMaxDamage() * wear / 100);
        }
        return new Lamp(stack, wear);
    }
}
