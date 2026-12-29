package appeng.server.testplots;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;

import appeng.api.config.Actionable;
import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEItemKey;
import appeng.blockentity.storage.DriveBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.wireless.FeedingCard;
import appeng.wireless.WirelessFlag;
import appeng.wireless.WirelessTerminals;

@TestPlotClass
public final class FeedingCardTestPlots {
    private static final BlockPos ACCESS_POINT = new BlockPos(0, 1, 0);

    private FeedingCardTestPlots() {
    }

    /**
     * A hungry player eats what fits from the network, gives the bowl back and leaves food with effects alone.
     */
    @TestPlot("feeding_card")
    public static void feedingCard(PlotBuilder plot) {
        plot.creativeEnergyCell("0 0 0");
        plot.blockEntity("1 0 0", AEBlocks.DRIVE,
                drive -> drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack()));
        // Its back is towards the energy cell
        plot.blockState("0 1 0", AEBlocks.WIRELESS_ACCESS_POINT.block().defaultBlockState()
                .setValue(BlockStateProperties.FACING, Direction.UP));

        plot.test(helper -> {
            var player = helper.makeMockPlayer(GameType.SURVIVAL);
            player.setPos(Vec3.atBottomCenterOf(helper.absolutePos(ACCESS_POINT)));
            var terminal = AEItems.WIRELESS_TERMINAL.stack();
            AEItems.WIRELESS_TERMINAL.get().injectAEPower(terminal, Double.MAX_VALUE, Actionable.MODULATE);
            terminal.set(AEComponents.WIRELESS_LINK_TARGET,
                    GlobalPos.of(helper.getLevel().dimension(), helper.absolutePos(ACCESS_POINT)));
            player.getInventory().setItem(3, terminal);

            helper.startSequence()
                    .thenWaitUntil(helper::checkAllInitialized)
                    .thenWaitUntil(() -> {
                        var drive = (DriveBlockEntity) helper.getBlockEntity(new BlockPos(1, 0, 0));
                        helper.check(drive.getMainNode().isActive(), "drive is off");
                    })
                    .thenExecute(() -> {
                        for (var food : List.of(Items.SUSPICIOUS_STEW, Items.CHORUS_FRUIT, Items.ROTTEN_FLESH,
                                Items.GOLDEN_APPLE, Items.DIAMOND)) {
                            store(helper, food, 5);
                        }
                    })
                    .thenWaitUntil(() -> check(helper, Items.DIAMOND, 5))
                    .thenExecute(() -> {
                        checkFed(helper, player, 10, 10, "without a card");
                        AEItems.WIRELESS_TERMINAL.get().getUpgrades(player.getInventory().getItem(3))
                                .addItems(AEItems.FEEDING_CARD.stack());
                        checkFed(helper, player, 10, 10, "with effects");
                        store(helper, Items.COOKED_BEEF, 1);
                        store(helper, Items.BREAD, 1);
                        store(helper, Items.RABBIT_STEW, 1);
                    })
                    .thenWaitUntil(() -> check(helper, Items.RABBIT_STEW, 1))
                    .thenExecute(() -> {
                        checkFed(helper, player, 17, 17, "wasted food");
                        checkFed(helper, player, 15, 20, "bread");
                        var stack = player.getInventory().getItem(3);
                        WirelessFlag.FEEDING.set(stack, false);
                        checkFed(helper, player, 10, 10, "turned off");
                        WirelessFlag.FEEDING.set(stack, true);
                    })
                    .thenWaitUntil(() -> check(helper, Items.BREAD, 0))
                    // Rabbit stew gives more than cooked beef, and its bowl goes back
                    .thenExecute(() -> checkFed(helper, player, 5, 15, "stew"))
                    .thenWaitUntil(() -> {
                        check(helper, Items.RABBIT_STEW, 0);
                        check(helper, Items.BOWL, 1);
                    })
                    // Really hungry: also what is partly wasted
                    .thenExecute(() -> checkFed(helper, player, 14, 20, "partly wasted beef"))
                    .thenWaitUntil(() -> {
                        check(helper, Items.COOKED_BEEF, 0);
                        for (var food : List.of(Items.SUSPICIOUS_STEW, Items.CHORUS_FRUIT, Items.ROTTEN_FLESH,
                                Items.GOLDEN_APPLE)) {
                            check(helper, food, 5);
                        }
                    })
                    .thenSucceed();
        });
    }

    private static void checkFed(PlotTestHelper helper, Player player, int before, int after, String what) {
        player.getFoodData().setFoodLevel(before);
        FeedingCard.feed(player, WirelessTerminals.find(player), stack -> stack.get(DataComponents.FOOD));
        var level = player.getFoodData().getFoodLevel();
        helper.check(level == after, what + ": food level " + level + " instead of " + after);
    }

    private static void store(PlotTestHelper helper, ItemLike item, int amount) {
        helper.getGrid(BlockPos.ZERO).getStorageService().getInventory().insert(AEItemKey.of(item), amount,
                Actionable.MODULATE, new BaseActionSource());
    }

    private static void check(PlotTestHelper helper, ItemLike item, int amount) {
        var stored = helper.getGrid(BlockPos.ZERO).getStorageService().getCachedInventory().get(AEItemKey.of(item));
        helper.check(stored == amount, stored + " " + item + " instead of " + amount);
    }
}
