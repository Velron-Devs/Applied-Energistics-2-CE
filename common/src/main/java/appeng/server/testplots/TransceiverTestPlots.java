package appeng.server.testplots;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

import appeng.api.ids.AEComponents;
import appeng.blockentity.networking.WirelessTransceiverBlockEntity;
import appeng.blockentity.networking.WirelessTransceiverBlockEntity.Status;
import appeng.blockentity.storage.DriveBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.util.SettingsFrom;

@TestPlotClass
public final class TransceiverTestPlots {
    private static final BlockPos SENDER = BlockPos.ZERO;
    private static final BlockPos RECEIVER = new BlockPos(4, 0, 0);
    private static final BlockPos OTHER = new BlockPos(8, 0, 0);

    private TransceiverTestPlots() {
    }

    /**
     * Receivers get power and channels from the network of the sender with the same name and owner, until either
     * changes or is gone.
     */
    @TestPlot("wireless_transceiver")
    public static void link(PlotBuilder plot) {
        // Right below, so that the sender is the only way to the receivers
        plot.creativeEnergyCell(SENDER.below());
        plot.block(SENDER.west(), AEBlocks.CONTROLLER);
        for (var pos : new BlockPos[] { SENDER, RECEIVER, OTHER }) {
            plot.block(pos, AEBlocks.WIRELESS_TRANSCEIVER);
        }
        plot.block(RECEIVER.east(), AEBlocks.DRIVE);
        plot.block(OTHER.east(), AEBlocks.DRIVE);

        plot.test(helper -> {
            var owner = helper.makeMockPlayer(GameType.SURVIVAL);
            var stranger = helper.makeMockPlayer(GameType.SURVIVAL);
            helper.startSequence()
                    .thenExecuteAfter(5, () -> {
                        configure(helper, SENDER, owner, true, "base");
                        configure(helper, RECEIVER, owner, false, " base ");
                        configure(helper, OTHER, stranger, false, "base");
                        helper.check(!get(helper, SENDER).canConfigure(stranger), "a stranger may configure it");
                    })
                    .thenWaitUntil(() -> {
                        helper.check(helper.getGrid(SENDER) == helper.getGrid(RECEIVER), "not linked", RECEIVER);
                        helper.check(get(helper, RECEIVER).getStatus() == Status.LINKED, "wrong status", RECEIVER);
                        helper.check(get(helper, SENDER).getLinkedReceivers() == 1, "wrong receivers", SENDER);
                        helper.check(get(helper, RECEIVER).getUsedChannels() == 1, "wrong channels", RECEIVER);
                        helper.check(get(helper, SENDER).getUsedChannels() == 1, "wrong channels", SENDER);
                        var drive = helper.getGrid(RECEIVER).getMachineNodes(
                                DriveBlockEntity.class).iterator().next();
                        helper.check(drive.isActive(), "drive without power or channel", RECEIVER);
                    })
                    // The frequency of someone else is another one, even with the same name
                    .thenWaitUntil(() -> {
                        helper.check(get(helper, OTHER).getStatus() == Status.NO_SENDER, "linked to a stranger", OTHER);
                        helper.check(helper.getGrid(OTHER) != helper.getGrid(SENDER), "grid of a stranger", OTHER);
                    })
                    .thenExecute(() -> {
                        get(helper, SENDER).configure(true, "elsewhere");
                        helper.check(helper.getGrid(SENDER) != helper.getGrid(RECEIVER), "still linked", RECEIVER);
                    })
                    // The memory card sets the frequency, only for the owner, and always makes a receiver
                    .thenExecute(() -> {
                        var card = DataComponentMap.builder();
                        get(helper, SENDER).exportSettings(SettingsFrom.MEMORY_CARD, card, owner);
                        var settings = card.build();
                        helper.check(settings.has(AEComponents.EXPORTED_TRANSCEIVER_LINK), "nothing on the card");
                        get(helper, OTHER).importSettings(SettingsFrom.MEMORY_CARD, settings, stranger);
                        helper.check(get(helper, OTHER).getFrequency().equals("base"), "card of someone else", OTHER);
                        get(helper, RECEIVER).importSettings(SettingsFrom.MEMORY_CARD, settings, owner);
                    })
                    .thenWaitUntil(() -> helper.check(helper.getGrid(SENDER) == helper.getGrid(RECEIVER),
                            "not linked by the card", RECEIVER))
                    // A second sender is told about it, and takes over once the first is gone
                    .thenExecute(() -> configure(helper, OTHER, owner, true, "elsewhere"))
                    .thenWaitUntil(() -> helper.check(get(helper, OTHER).getStatus() == Status.DUPLICATE_SENDER,
                            "no warning about the second sender", OTHER))
                    .thenExecute(() -> helper.setBlock(SENDER, Blocks.AIR))
                    .thenWaitUntil(() -> helper.check(helper.getGrid(OTHER) == helper.getGrid(RECEIVER),
                            "second sender not used", RECEIVER))
                    .thenSucceed();
        });
    }

    /**
     * The same, with the receiver in the Nether. Its chunk may have to be generated first, which takes a while.
     */
    @TestPlot("wireless_transceiver_dimensions")
    public static void dimensions(PlotBuilder plot) {
        plot.creativeEnergyCell(SENDER.below());
        plot.block(SENDER, AEBlocks.WIRELESS_TRANSCEIVER);

        plot.test(helper -> {
            var owner = helper.makeMockPlayer(GameType.SURVIVAL);
            var nether = helper.getLevel().getServer().getLevel(Level.NETHER);
            var pos = new BlockPos(8, 100, 8);
            helper.startSequence()
                    .thenExecuteAfter(5, () -> {
                        helper.check(nether != null, "no Nether here");
                        nether.setChunkForced(0, 0, true);
                        nether.setBlockAndUpdate(pos, AEBlocks.WIRELESS_TRANSCEIVER.block().defaultBlockState());
                        configure(helper, SENDER, owner, true, "nether");
                        configure(get(nether, pos), owner, false, "nether");
                    })
                    .thenWaitUntil(() -> {
                        var receiver = get(nether, pos);
                        helper.check(receiver.getStatus() == Status.LINKED, "wrong status: " + receiver.getStatus());
                        helper.check(receiver.getMainNode().getGrid() == helper.getGrid(SENDER), "not linked");
                        helper.check(receiver.getMainNode().isPowered(), "no power");
                    })
                    .thenExecute(() -> {
                        nether.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                        nether.setChunkForced(0, 0, false);
                    })
                    .thenWaitUntil(() -> helper.check(get(helper, SENDER).getStatus() == Status.NO_RECEIVERS,
                            "receiver still counted"))
                    .thenSucceed();
        }).maxTicks(60 * 20);
    }

    private static void configure(PlotTestHelper helper, BlockPos pos, Player owner, boolean sender,
            String frequency) {
        configure(get(helper, pos), owner, sender, frequency);
    }

    private static void configure(WirelessTransceiverBlockEntity transceiver, Player owner, boolean sender,
            String frequency) {
        transceiver.setOwner(owner);
        transceiver.configure(sender, frequency);
    }

    private static WirelessTransceiverBlockEntity get(PlotTestHelper helper, BlockPos pos) {
        return (WirelessTransceiverBlockEntity) helper.getBlockEntity(pos);
    }

    private static WirelessTransceiverBlockEntity get(ServerLevel level, BlockPos pos) {
        return (WirelessTransceiverBlockEntity) level.getBlockEntity(pos);
    }
}
