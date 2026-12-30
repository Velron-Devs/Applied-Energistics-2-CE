package appeng.integration.modules.occultism.summoner;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.integration.modules.occultism.MobSoulKey;
import appeng.menu.guisync.GuiSync;
import appeng.menu.guisync.PacketWritable;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.implementations.UpgradeableMenu;

public class SummonerMenu extends UpgradeableMenu<SummonerBlockEntity> {
    public static final MenuType<SummonerMenu> TYPE = MenuTypeBuilder
            .create(SummonerMenu::new, SummonerBlockEntity.class)
            .build("summoner");

    private static final String ACTION_SUMMON = "summon";
    private static final String ACTION_STOP = "stop";
    private static final String ACTION_NEXT_ANCHOR = "nextAnchor";
    private static final int REFRESH_TICKS = 20;

    /**
     * @param stored  How many of the soul the network has. 0 for rituals.
     * @param missing A bit for each input of the pattern that the network lacks.
     */
    public record Entry(SummonTarget target, long stored, int missing, int energy) {

        private static final StreamCodec<RegistryFriendlyByteBuf, Entry> STREAM_CODEC = StreamCodec.composite(
                SummonTarget.STREAM_CODEC, Entry::target,
                ByteBufCodecs.VAR_LONG, Entry::stored,
                ByteBufCodecs.VAR_INT, Entry::missing,
                ByteBufCodecs.VAR_INT, Entry::energy,
                Entry::new);

        public boolean isMissing(int input) {
            return (missing & 1 << input) != 0;
        }
    }

    public record Entries(List<Entry> list) implements PacketWritable {
        public Entries(RegistryFriendlyByteBuf data) {
            this(data.readList(b -> Entry.STREAM_CODEC.decode(data)));
        }

        @Override
        public void writeToPacket(RegistryFriendlyByteBuf data) {
            data.writeCollection(list, (b, entry) -> Entry.STREAM_CODEC.encode(data, entry));
        }
    }

    /**
     * What it is doing.
     */
    public record Status(Optional<SummonTarget> current, Optional<SummonTarget> kept, Optional<Component> problem)
            implements
                PacketWritable {

        private static final StreamCodec<RegistryFriendlyByteBuf, Status> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.optional(SummonTarget.STREAM_CODEC), Status::current,
                ByteBufCodecs.optional(SummonTarget.STREAM_CODEC), Status::kept,
                ComponentSerialization.TRUSTED_OPTIONAL_STREAM_CODEC, Status::problem,
                Status::new);

        public Status(RegistryFriendlyByteBuf data) {
            this(STREAM_CODEC.decode(data));
        }

        private Status(Status other) {
            this(other.current, other.kept, other.problem);
        }

        @Override
        public void writeToPacket(RegistryFriendlyByteBuf data) {
            STREAM_CODEC.encode(data, this);
        }
    }

    private record Order(boolean soul, String id, int count, boolean keep) {
    }

    @GuiSync(20)
    public Entries entries = new Entries(List.of());
    @GuiSync(21)
    public Status status = new Status(Optional.empty(), Optional.empty(), Optional.empty());
    @GuiSync(22)
    public int progress;
    @GuiSync(23)
    public int queued;
    @GuiSync(24)
    public int keptCount;
    @GuiSync(25)
    public int alive;
    @GuiSync(26)
    public boolean online;
    /** The number of the anchor in use, or 0. */
    @GuiSync(27)
    public int anchor;
    @GuiSync(28)
    public int anchors;
    @GuiSync(29)
    public long anchorPos;

    private int ticksUntilRefresh;

    public SummonerMenu(MenuType<SummonerMenu> type, int id, Inventory playerInventory, SummonerBlockEntity host) {
        super(type, id, playerInventory, host);
        registerClientAction(ACTION_SUMMON, Order.class, this::handleOrder);
        registerClientAction(ACTION_STOP, this::stop);
        registerClientAction(ACTION_NEXT_ANCHOR, this::useNextAnchor);
    }

    /**
     * @param keep Whether to keep that many alive, instead of summoning them once.
     */
    public void summon(SummonTarget target, int count, boolean keep) {
        if (isClientSide()) {
            sendClientAction(ACTION_SUMMON, new Order(target.soul(), target.id().toString(), count, keep));
        } else {
            var player = getPlayer().getUUID();
            if (keep) {
                getHost().keep(target, count, player);
            } else {
                getHost().request(target, count, player);
            }
        }
    }

    private void handleOrder(Order order) {
        var id = order.id() == null ? null : ResourceLocation.tryParse(order.id());
        if (id != null) {
            summon(new SummonTarget(order.soul(), id), order.count(), order.keep());
        }
    }

    public void stop() {
        if (isClientSide()) {
            sendClientAction(ACTION_STOP);
        } else {
            getHost().stop();
        }
    }

    public void useNextAnchor() {
        if (isClientSide()) {
            sendClientAction(ACTION_NEXT_ANCHOR);
        } else {
            getHost().useNextAnchor();
        }
    }

    @Nullable
    public Entry getEntry(@Nullable SummonTarget target) {
        for (var entry : entries.list()) {
            if (entry.target().equals(target)) {
                return entry;
            }
        }
        return null;
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            var summoner = getHost();
            status = new Status(Optional.ofNullable(summoner.getCurrent()),
                    Optional.ofNullable(summoner.getKeptTarget()), Optional.ofNullable(summoner.getProblem()));
            progress = summoner.getProgressPercent();
            queued = summoner.getQueued();
            keptCount = summoner.getKeptCount();
            online = summoner.getMainNode().isActive();
            anchors = summoner.getAnchors().size();
            anchor = summoner.getAnchor() == null ? 0 : summoner.getAnchors().indexOf(summoner.getAnchor()) + 1;
            anchorPos = summoner.getAnchor() == null ? 0 : summoner.getAnchor().asLong();
            if (--ticksUntilRefresh <= 0) {
                ticksUntilRefresh = REFRESH_TICKS;
                entries = findEntries();
                alive = summoner.getKeptTarget() == null ? 0 : summoner.countKept();
            }
        }
        super.broadcastChanges();
    }

    private Entries findEntries() {
        var grid = getHost().getMainNode().getGrid();
        if (grid == null) {
            return new Entries(List.of());
        }
        var stored = grid.getStorageService().getCachedInventory();
        var found = new ArrayList<Entry>();
        for (var summon : getHost().getSummons()) {
            var target = summon.getTarget();
            var missing = 0;
            var inputs = summon.findInputs(stored, getHost().getLevel());
            for (var i = 0; i < inputs.size(); i++) {
                if (inputs.get(i) == null) {
                    missing |= 1 << i;
                }
            }
            var mob = target.getMob();
            found.add(new Entry(target, mob == null ? 0 : stored.get(MobSoulKey.of(mob)), missing,
                    (int) Math.round(getHost().getEnergyCost(target))));
        }
        return new Entries(found);
    }
}
