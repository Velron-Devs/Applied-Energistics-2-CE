package appeng.integration.modules.occultism.summoner;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.api.stacks.AEItemKey;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.RitualChamberBlockEntity;
import appeng.menu.AEBaseMenu;
import appeng.menu.guisync.GuiSync;
import appeng.menu.guisync.PacketWritable;
import appeng.menu.implementations.MenuTypeBuilder;

public class RitualTerminalMenu extends AEBaseMenu {
    public static final MenuType<RitualTerminalMenu> TYPE = MenuTypeBuilder
            .create(RitualTerminalMenu::new, RitualTerminalBlockEntity.class)
            .build("ritual_terminal");

    private static final String ACTION_STOP = "stop";
    private static final int REFRESH_TICKS = 10;

    /**
     * @param busy Whether it is a Summoner with something to stop.
     */
    public record Machine(BlockPos pos, AEItemKey icon, Component status, Optional<Component> problem, boolean busy) {
        private static final StreamCodec<RegistryFriendlyByteBuf, Machine> STREAM_CODEC = StreamCodec.composite(
                BlockPos.STREAM_CODEC, Machine::pos,
                StreamCodec.of((data, key) -> key.writeToPacket(data), AEItemKey::fromPacket), Machine::icon,
                ComponentSerialization.TRUSTED_STREAM_CODEC, Machine::status,
                ComponentSerialization.TRUSTED_OPTIONAL_STREAM_CODEC, Machine::problem,
                ByteBufCodecs.BOOL, Machine::busy,
                Machine::new);
    }

    public record Machines(List<Machine> list) implements PacketWritable {
        public Machines(RegistryFriendlyByteBuf data) {
            this(data.readList(b -> Machine.STREAM_CODEC.decode(data)));
        }

        @Override
        public void writeToPacket(RegistryFriendlyByteBuf data) {
            data.writeCollection(list, (b, machine) -> Machine.STREAM_CODEC.encode(data, machine));
        }
    }

    @GuiSync(20)
    public Machines machines = new Machines(List.of());
    @GuiSync(21)
    public boolean online;

    private final RitualTerminalBlockEntity host;
    private int ticksUntilRefresh;

    public RitualTerminalMenu(MenuType<RitualTerminalMenu> type, int id, Inventory playerInventory,
            RitualTerminalBlockEntity host) {
        super(type, id, playerInventory, host);
        this.host = host;
        registerClientAction(ACTION_STOP, Long.class, this::stop);
    }

    public void stop(BlockPos summoner) {
        sendClientAction(ACTION_STOP, summoner.asLong());
    }

    private void stop(long pos) {
        var grid = host.getMainNode().getGrid();
        if (grid == null || !host.getMainNode().isActive()) {
            return;
        }
        for (var summoner : grid.getMachines(SummonerBlockEntity.class)) {
            if (summoner.getBlockPos().asLong() == pos) {
                summoner.stop();
                ticksUntilRefresh = 0;
                return;
            }
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide() && --ticksUntilRefresh <= 0) {
            ticksUntilRefresh = REFRESH_TICKS;
            online = host.getMainNode().isActive();
            machines = new Machines(online ? findMachines() : List.of());
        }
        super.broadcastChanges();
    }

    private List<Machine> findMachines() {
        var grid = host.getMainNode().getGrid();
        var found = new ArrayList<Machine>();
        for (var chamber : grid.getMachines(RitualChamberBlockEntity.class)) {
            var running = chamber.getRunning();
            found.add(new Machine(chamber.getBlockPos(), AEItemKey.of(chamber.getBlockState().getBlock()),
                    running == 0 ? OccultismText.ChamberRituals.text(0, chamber.getCapacity())
                            : OccultismText.ChamberRitualsTime.text(running, chamber.getCapacity(),
                                    (chamber.getRemainingTicks() + 19) / 20),
                    chamber.isOutOfEnergy() ? Optional.of(OccultismText.ChamberNoEnergy.text()) : Optional.empty(),
                    false));
        }
        for (var summoner : grid.getMachines(SummonerBlockEntity.class)) {
            var current = summoner.getCurrent();
            Component status;
            if (current != null) {
                status = OccultismText.SummonerWorking.text(current.getDisplayName(), summoner.getProgressPercent());
            } else if (summoner.getKeptTarget() != null) {
                status = OccultismText.SummonerKeeping.text(summoner.countKept(), summoner.getKeptCount());
            } else {
                status = OccultismText.SummonerIdle.text();
            }
            found.add(new Machine(summoner.getBlockPos(), AEItemKey.of(summoner.getBlockState().getBlock()), status,
                    Optional.ofNullable(summoner.getProblem()),
                    current != null || summoner.getQueued() > 0 || summoner.getKeptTarget() != null));
        }
        found.sort(Comparator.comparing(Machine::pos));
        return found;
    }
}
