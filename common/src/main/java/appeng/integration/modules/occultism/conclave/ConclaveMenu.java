package appeng.integration.modules.occultism.conclave;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.api.stacks.GenericStack;
import appeng.integration.modules.occultism.OccultismText;
import appeng.menu.AEBaseMenu;
import appeng.menu.guisync.GuiSync;
import appeng.menu.guisync.PacketWritable;
import appeng.menu.implementations.MenuTypeBuilder;

public class ConclaveMenu extends AEBaseMenu {
    public static final MenuType<ConclaveMenu> TYPE = MenuTypeBuilder
            .create(ConclaveMenu::new, ConclaveThroneBlockEntity.class)
            .build("conclave");

    private static final String ACTION_SUMMON = "summon";
    private static final String ACTION_DISMISS = "dismiss";
    private static final String ACTION_TAKE_SIGIL = "takeSigil";
    private static final int REFRESH_TICKS = 10;

    /**
     * @param lines What the demon does and wants
     */
    public record State(boolean ready, List<ConclaveThroneBlockEntity.Requirement> requirements,
            Optional<Component> problem,
            List<Component> lines) implements PacketWritable {

        private static final State EMPTY = new State(false, List.of(), Optional.empty(), List.of());

        public State(RegistryFriendlyByteBuf data) {
            this(data.readBoolean(),
                    data.readList(b -> new ConclaveThroneBlockEntity.Requirement(GenericStack.STREAM_CODEC.decode(data),
                            data.readVarLong())),
                    ComponentSerialization.TRUSTED_OPTIONAL_STREAM_CODEC.decode(data),
                    data.readList(b -> ComponentSerialization.TRUSTED_STREAM_CODEC.decode(data)));
        }

        @Override
        public void writeToPacket(RegistryFriendlyByteBuf data) {
            data.writeBoolean(ready);
            data.writeCollection(requirements, (b, requirement) -> {
                GenericStack.STREAM_CODEC.encode(data, requirement.stack());
                data.writeVarLong(requirement.stored());
            });
            ComponentSerialization.TRUSTED_OPTIONAL_STREAM_CODEC.encode(data, problem);
            data.writeCollection(lines, (b, line) -> ComponentSerialization.TRUSTED_STREAM_CODEC.encode(data, line));
        }
    }

    @GuiSync(20)
    public State state = State.EMPTY;

    private final ConclaveThroneBlockEntity host;
    private int ticksUntilRefresh;

    public ConclaveMenu(MenuType<ConclaveMenu> type, int id, Inventory playerInventory,
            ConclaveThroneBlockEntity host) {
        super(type, id, playerInventory, host);
        this.host = host;
        registerClientAction(ACTION_SUMMON, this::summon);
        registerClientAction(ACTION_DISMISS, this::dismiss);
        registerClientAction(ACTION_TAKE_SIGIL, this::takeSigil);
    }

    public ConclaveThroneBlockEntity getHost() {
        return host;
    }

    public void summon() {
        if (isClientSide()) {
            sendClientAction(ACTION_SUMMON);
        } else {
            host.summon();
            ticksUntilRefresh = 0;
        }
    }

    public void dismiss() {
        if (isClientSide()) {
            sendClientAction(ACTION_DISMISS);
        } else {
            host.dismiss();
            ticksUntilRefresh = 0;
        }
    }

    public void takeSigil() {
        if (isClientSide()) {
            sendClientAction(ACTION_TAKE_SIGIL);
        } else if (!host.getSigil().isEmpty()) {
            getPlayer().getInventory().placeItemBackInInventory(host.takeSigil());
            ticksUntilRefresh = 0;
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide() && --ticksUntilRefresh <= 0) {
            ticksUntilRefresh = REFRESH_TICKS;
            state = createState();
        }
        super.broadcastChanges();
    }

    private State createState() {
        var pact = host.getPact();
        if (pact == null) {
            var problem = host.findProblem();
            return new State(problem == null, host.getRequirements(),
                    Optional.ofNullable(host.getEnding() != null ? host.getEnding() : problem), List.of());
        }
        var lines = new ArrayList<Component>();
        var whim = host.getWhim();
        if (whim != null) {
            lines.add(OccultismText.ConclaveTribute.text(host.getTicksUntilTribute() / 20, pact.getTribute(),
                    whim.getDescription()));
        }
        lines.add(OccultismText.ConclaveTributeTheme.text(2 * pact.getTribute(),
                ComponentUtils.formatList(pact.getTheme(),
                        type -> type.getDescription())));
        if (pact == Demon.MARBAS) {
            lines.add(OccultismText.ConclaveWorkshop.text(host.getSpedUpMachines()));
        }
        var vault = pact == Demon.BUNE ? host.getVault() : null;
        if (vault != null) {
            lines.add(OccultismText.ConclaveVaultTypes.text(vault.getTypes()));
        }
        var online = host.getMainNode().isActive();
        return new State(false, List.of(), online ? Optional.empty() : Optional.of(OccultismText.AltarOffline.text()),
                lines);
    }
}
