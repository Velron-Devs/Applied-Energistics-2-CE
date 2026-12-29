package appeng.menu.machines;

import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import appeng.blockentity.machines.EnchantingMachineBlockEntity;
import appeng.menu.AEBaseMenu;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.guisync.PacketWritable;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.AppEngSlot;

public class EnchantingMachineMenu extends AEBaseMenu {
    private static final String SET_TARGET = "enchantingSetTarget";
    private static final String START = "enchantingStart";

    public static final MenuType<EnchantingMachineMenu> TYPE = MenuTypeBuilder
            .create(EnchantingMachineMenu::new, EnchantingMachineBlockEntity.class)
            .build("ae_enchanting_table");

    /** The level that each chosen enchantment should have in the end. */
    public record Targets(Map<ResourceLocation, Integer> levels) implements PacketWritable {
        public Targets(RegistryFriendlyByteBuf data) {
            this(read(data));
        }

        private static Map<ResourceLocation, Integer> read(RegistryFriendlyByteBuf data) {
            var levels = new LinkedHashMap<ResourceLocation, Integer>();
            for (var i = data.readVarInt(); i > 0; i--) {
                levels.put(data.readResourceLocation(), data.readVarInt());
            }
            return levels;
        }

        @Override
        public void writeToPacket(RegistryFriendlyByteBuf data) {
            data.writeVarInt(levels.size());
            levels.forEach((id, level) -> {
                data.writeResourceLocation(id);
                data.writeVarInt(level);
            });
        }
    }

    private record Target(String id, int level) {
    }

    private final EnchantingMachineBlockEntity host;

    @GuiSync(20)
    public Targets targets = new Targets(Map.of());
    @GuiSync(21)
    public boolean working;
    @GuiSync(22)
    public long paid;
    @GuiSync(23)
    public long energy;
    @GuiSync(24)
    public boolean online;

    public EnchantingMachineMenu(int id, Inventory playerInventory, EnchantingMachineBlockEntity host) {
        super(TYPE, id, playerInventory, host);
        this.host = host;
        addSlot(new AppEngSlot(host.getInput(), 0), SlotSemantics.MACHINE_INPUT);
        createPlayerInventorySlots(playerInventory);
        registerClientAction(SET_TARGET, Target.class, target -> setTarget(ResourceLocation.tryParse(target.id),
                target.level));
        registerClientAction(START, this::start);
    }

    public ItemStack getInput() {
        return host.getInput().getStackInSlot(0);
    }

    public long getMaxEnergy() {
        return (long) host.getInternalMaxPower();
    }

    public void setTarget(ResourceLocation id, int level) {
        if (isClientSide()) {
            sendClientAction(SET_TARGET, new Target(id.toString(), level));
        } else if (id != null) {
            host.setTarget(id, level);
        }
    }

    public void start() {
        if (isClientSide()) {
            sendClientAction(START);
        } else {
            host.start();
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            if (!targets.levels.equals(host.getTargets())) {
                targets = new Targets(new LinkedHashMap<>(host.getTargets()));
            }
            working = host.isWorking();
            paid = (long) host.getPaid();
            energy = (long) host.getInternalCurrentPower();
            online = host.isOnline();
        }
        super.broadcastChanges();
    }
}
