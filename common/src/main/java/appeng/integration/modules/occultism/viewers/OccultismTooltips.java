package appeng.integration.modules.occultism.viewers;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.api.integrations.igtooltip.ClientRegistration;
import appeng.api.integrations.igtooltip.CommonRegistration;
import appeng.api.integrations.igtooltip.TooltipBuilder;
import appeng.api.integrations.igtooltip.TooltipContext;
import appeng.api.integrations.igtooltip.providers.BodyProvider;
import appeng.api.integrations.igtooltip.providers.ServerDataProvider;
import appeng.block.AEBaseEntityBlock;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.core.AppEng;
import appeng.core.localization.InGameTooltip;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.SoulAltarBlock;
import appeng.integration.modules.occultism.SoulAltarBlockEntity;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.cable.EtherealCableBlock;
import appeng.integration.modules.occultism.cable.EtherealCableBlockEntity;
import appeng.integration.modules.occultism.chamber.RitualChamberBlock;
import appeng.integration.modules.occultism.chamber.RitualChamberBlockEntity;
import appeng.integration.modules.occultism.conclave.ConclaveThroneBlock;
import appeng.integration.modules.occultism.conclave.ConclaveThroneBlockEntity;
import appeng.integration.modules.occultism.machine.LampWardenBlock;
import appeng.integration.modules.occultism.machine.LampWardenBlockEntity;
import appeng.integration.modules.occultism.machine.SpiritMachineBlock;
import appeng.integration.modules.occultism.machine.SpiritMachineBlockEntity;
import appeng.integration.modules.occultism.summoner.SummonerBlock;
import appeng.integration.modules.occultism.summoner.SummonerBlockEntity;

/**
 * Lines for Jade, WTHIT and The One Probe. Whether a machine is online is already there, as for all others. Only call
 * this with Occultism.
 */
public final class OccultismTooltips {
    private static final String TAG = "occultismLines";

    /**
     * The server makes the lines, as the client doesn't know most of this.
     */
    @FunctionalInterface
    interface Lines<T> {
        void add(T machine, List<Component> lines);
    }

    private record Provider<T extends BlockEntity>(Lines<T> lines) implements BodyProvider<T>, ServerDataProvider<T> {
        @Override
        public void provideServerData(Player player, T machine, CompoundTag serverData) {
            var added = new ArrayList<Component>();
            lines.add(machine, added);
            var list = new ListTag();
            for (var line : added) {
                list.add(StringTag.valueOf(Component.Serializer.toJson(line, player.registryAccess())));
            }
            serverData.put(TAG, list);
        }

        @Override
        public void buildTooltip(T machine, TooltipContext context, TooltipBuilder tooltip) {
            for (var line : context.serverData().getList(TAG, Tag.TAG_STRING)) {
                var text = Component.Serializer.fromJson(line.getAsString(), context.player().registryAccess());
                if (text != null) {
                    tooltip.addLine(text);
                }
            }
        }
    }

    private OccultismTooltips() {
    }

    public static void registerCommon(CommonRegistration registration) {
        addData(registration, "soul_altar", SoulAltarBlockEntity.class, OccultismTooltips::addAltar);
        addData(registration, "ritual_chamber", RitualChamberBlockEntity.class, OccultismTooltips::addChamber);
        addData(registration, "summoner", SummonerBlockEntity.class, OccultismTooltips::addSummoner);
        addData(registration, "spirit_machine", SpiritMachineBlockEntity.class, OccultismTooltips::addSpiritMachine);
        addData(registration, "lamp_warden", LampWardenBlockEntity.class, OccultismTooltips::addWarden);
        addData(registration, "conclave_throne", ConclaveThroneBlockEntity.class, OccultismTooltips::addThrone);
        addData(registration, "ethereal_cable", EtherealCableBlockEntity.class, OccultismTooltips::addCable);
    }

    public static void registerClient(ClientRegistration registration) {
        addBody(registration, "soul_altar", SoulAltarBlockEntity.class, SoulAltarBlock.class);
        addBody(registration, "ritual_chamber", RitualChamberBlockEntity.class, RitualChamberBlock.class);
        addBody(registration, "summoner", SummonerBlockEntity.class, SummonerBlock.class);
        addBody(registration, "spirit_machine", SpiritMachineBlockEntity.class, SpiritMachineBlock.class);
        addBody(registration, "lamp_warden", LampWardenBlockEntity.class, LampWardenBlock.class);
        addBody(registration, "conclave_throne", ConclaveThroneBlockEntity.class, ConclaveThroneBlock.class);
        addBody(registration, "ethereal_cable", EtherealCableBlockEntity.class, EtherealCableBlock.class);
    }

    private static <T extends BlockEntity> void addData(CommonRegistration registration, String id, Class<T> type,
            Lines<T> lines) {
        registration.addBlockEntityData(AppEng.makeId("occultism_" + id), type, new Provider<>(lines));
    }

    private static <T extends AEBaseBlockEntity> void addBody(ClientRegistration registration, String id,
            Class<T> type, Class<? extends AEBaseEntityBlock<?>> block) {
        registration.addBlockEntityBody(type, block, AppEng.makeId("occultism_" + id),
                new Provider<T>((machine, lines) -> {
                }));
    }

    private static void addTier(AEBaseBlockEntity machine, List<Component> lines) {
        lines.add(OccultismText.AscensionTier.text(Ascension.getName(Ascension.of(machine.getBlockState()))));
    }

    public static void addAltar(SoulAltarBlockEntity altar, List<Component> lines) {
        addTier(altar, lines);
        var side = 2 * altar.getRadius() + 1;
        lines.add(OccultismText.AltarArea.text(side, side, side));
        lines.add(OccultismText.AltarHarvested.text(altar.getHarvested()));
    }

    public static void addChamber(RitualChamberBlockEntity chamber, List<Component> lines) {
        if (chamber.isEvolving()) {
            lines.add(OccultismText.ChamberEvolving.text());
        }
        lines.add(OccultismText.ChamberRituals.text(chamber.getRunning(), chamber.getCapacity()));
        if (chamber.isOutOfEnergy()) {
            lines.add(OccultismText.ChamberNoEnergy.text());
        }
    }

    public static void addSummoner(SummonerBlockEntity summoner, List<Component> lines) {
        addTier(summoner, lines);
        var current = summoner.getCurrent();
        if (current != null) {
            lines.add(OccultismText.SummonerWorking.text(current.getDisplayName(), summoner.getProgressPercent()));
        }
        if (summoner.getQueued() > 0) {
            lines.add(OccultismText.SummonerQueue.text(summoner.getQueued()));
        }
        var problem = summoner.getProblem();
        if (problem != null) {
            lines.add(problem);
        }
    }

    public static void addSpiritMachine(SpiritMachineBlockEntity machine, List<Component> lines) {
        // Its state already says that it is offline
        if (machine.getStatus() != SpiritMachineBlockEntity.Status.OFFLINE) {
            lines.add(machine.getStatus().getText().text());
        }
        if (machine.getSpirit() != null) {
            lines.add(OccultismText.MachineProcessed.text(machine.getProcessed()));
        }
    }

    public static void addWarden(LampWardenBlockEntity warden, List<Component> lines) {
        addTier(warden, lines);
        lines.add(OccultismText.WardenStats.text(warden.getSwaps(), warden.getOrdered()));
    }

    public static void addThrone(ConclaveThroneBlockEntity throne, List<Component> lines) {
        var demon = throne.getPact();
        if (demon == null) {
            return;
        }
        lines.add(demon.getDisplayName().copy().withStyle(ChatFormatting.GOLD));
        var whim = throne.getWhim();
        if (whim != null) {
            lines.add(OccultismText.ConclaveTribute.text(throne.getTicksUntilTribute() / 20, demon.getTribute(),
                    whim.getDescription()));
        }
    }

    public static void addCable(EtherealCableBlockEntity cable, List<Component> lines) {
        var node = cable.getMainNode().getNode();
        if (node != null) {
            lines.add(node.getMaxChannels() <= 0 || node.getMaxChannels() == Integer.MAX_VALUE
                    ? InGameTooltip.Channels.text(node.getUsedChannels())
                    : InGameTooltip.ChannelsOf.text(node.getUsedChannels(), node.getMaxChannels()));
        }
    }
}
