package appeng.server.testplots;

import java.util.List;
import java.util.UUID;

import com.mojang.authlib.GameProfile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import appeng.api.config.Actionable;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.blockentity.tiers.TieredProviderBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.core.definitions.tiers.ExtraTiers;
import appeng.menu.locator.MenuLocators;
import appeng.menu.me.items.PatternEncodingTermMenu;
import appeng.parts.encoding.PatternEncodingTerminalPart;
import appeng.platform.LoaderHooks;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * Uploading patterns from the pattern encoding terminal, and its blank patterns.
 */
@TestPlotClass
public final class PatternUploadTestPlots {
    private static final BlockPos TERMINAL = new BlockPos(0, 1, 0);
    private static final int BLANKS_IN_NETWORK = 100;

    private PatternUploadTestPlots() {
    }

    private static ItemStack pattern(int number) {
        return PatternDetailsHelper.encodeProcessingPattern(
                List.of(new GenericStack(AEItemKey.of(Items.RAW_IRON), number)),
                List.of(new GenericStack(AEItemKey.of(Items.IRON_INGOT), number)));
    }

    /**
     * Only providers that are shown in the pattern access terminal and have space are offered. Also to look at: the
     * terminal has an encoded pattern to upload.
     */
    @TestPlot("pattern_upload")
    public static void upload(PlotBuilder plot) {
        var full = new BlockPos(1, 1, 0);
        var hidden = new BlockPos(2, 1, 0);
        var furnaces = new BlockPos(3, 1, 0);

        plot.creativeEnergyCell("0 -1 0");
        plot.cable("[0,4] 0 0");
        plot.cable("0 1 0").part(Direction.NORTH, AEParts.PATTERN_ENCODING_TERMINAL,
                term -> term.getLogic().getEncodedPatternInv().setItemDirect(0, pattern(1)));
        plot.blockEntity(full, AEBlocks.PATTERN_PROVIDER, provider -> {
            provider.setName("Full");
            var patterns = provider.getLogic().getPatternInv();
            for (int i = 0; i < patterns.size(); i++) {
                patterns.setItemDirect(i, pattern(10 + i));
            }
        });
        plot.blockEntity(hidden, AEBlocks.PATTERN_PROVIDER, provider -> {
            provider.setName("Hidden");
            provider.getConfigManager().putSetting(Settings.PATTERN_ACCESS_TERMINAL, YesNo.NO);
        });
        plot.blockEntity(furnaces, AEBlocks.PATTERN_PROVIDER, provider -> provider.setName("Furnaces"));

        plot.test(helper -> withMenu(helper, (menu, terminal) -> {
            var encoded = terminal.getLogic().getEncodedPatternInv();
            var target = ((PatternProviderBlockEntity) helper.getBlockEntity(furnaces)).getLogic().getPatternInv();

            menu.uploadPattern(0);
            helper.check(target.isEmpty() && !encoded.isEmpty(), "uploaded without asking for the providers");

            menu.requestPatternProviders();
            menu.uploadPattern(1);
            helper.check(!encoded.isEmpty(), "a full or hidden provider was offered");

            menu.uploadPattern(0);
            helper.check(encoded.isEmpty(), "the pattern is still in the terminal");
            helper.check(ItemStack.isSameItemSameComponents(target.getStackInSlot(0), pattern(1)),
                    "the pattern is not in the provider");

            // A provider that filled up after the list was sent
            encoded.setItemDirect(0, pattern(2));
            menu.requestPatternProviders();
            for (int i = 0; i < target.size(); i++) {
                target.setItemDirect(i, pattern(10 + i));
            }
            menu.uploadPattern(0);
            helper.check(ItemStack.isSameItemSameComponents(encoded.getStackInSlot(0), pattern(2)),
                    "the pattern was lost");
        }));
    }

    @TestPlot("pattern_upload_tiered")
    public static void uploadToTiers(PlotBuilder plot) {
        var tier = CraftingTier.values()[0];
        var provider = new BlockPos(1, 1, 0);
        plot.creativeEnergyCell("0 -1 0");
        plot.cable("[0,1] 0 0");
        plot.cable("0 1 0").part(Direction.NORTH, AEParts.PATTERN_ENCODING_TERMINAL,
                term -> term.getLogic().getEncodedPatternInv().setItemDirect(0, pattern(1)));
        plot.block(provider, ExtraTiers.PROVIDERS.get(tier));

        plot.test(helper -> withMenu(helper, (menu, terminal) -> {
            menu.requestPatternProviders();
            menu.uploadPattern(0);
            helper.check(terminal.getLogic().getEncodedPatternInv().isEmpty(), "the pattern is still in the terminal");
            var patterns = ((TieredProviderBlockEntity) helper.getBlockEntity(provider)).getLogic().getPatternInv();
            helper.check(ItemStack.isSameItemSameComponents(patterns.getStackInSlot(0), pattern(1)),
                    "the pattern is not in the provider");
        }));
    }

    /**
     * Blank patterns are pulled by the stack or one by one, and encoded patterns can be turned back into blank ones.
     */
    @TestPlot("pattern_blank_restock")
    public static void restock(PlotBuilder plot) {
        plot.creativeEnergyCell("0 -1 0");
        plot.storageDrive(BlockPos.ZERO);
        plot.cable("0 1 0").part(Direction.NORTH, AEParts.PATTERN_ENCODING_TERMINAL);

        plot.test(helper -> withMenu(helper, (menu, terminal) -> {
            var blank = AEItemKey.of(AEItems.BLANK_PATTERN);
            var storage = helper.getGrid(BlockPos.ZERO).getStorageService().getInventory();
            var source = IActionSource.empty();
            storage.insert(blank, BLANKS_IN_NETWORK, Actionable.MODULATE, source);
            var blanks = terminal.getLogic().getBlankPatternInv();
            var encoded = terminal.getLogic().getEncodedPatternInv();

            menu.refillBlank();
            helper.check(blanks.getStackInSlot(0).getCount() == 64, "not a stack: " + blanks.getStackInSlot(0));

            // The slot is full, so it goes into the network
            encoded.setItemDirect(0, pattern(1));
            menu.returnEncodedPattern();
            helper.check(encoded.isEmpty(), "the encoded pattern is still there");
            var stored = storage.getAvailableStacks().get(blank);
            helper.check(stored == BLANKS_IN_NETWORK - 64 + 1, "blank patterns in the network: " + stored);

            blanks.setItemDirect(0, ItemStack.EMPTY);
            menu.setRestockBlanks(false);
            menu.refillBlank();
            helper.check(blanks.getStackInSlot(0).getCount() == 1, "not one: " + blanks.getStackInSlot(0));

            encoded.setItemDirect(0, pattern(1));
            menu.returnEncodedPattern();
            helper.check(blanks.getStackInSlot(0).getCount() == 2, "not back in the slot");
        }));
    }

    private interface MenuTest {
        void run(PatternEncodingTermMenu menu, PatternEncodingTerminalPart terminal);
    }

    private static void withMenu(PlotTestHelper helper, MenuTest test) {
        helper.startSequence()
                .thenExecute(() -> helper.getGrid(TERMINAL)) // Wait for grid init
                .thenWaitUntil(() -> helper.check(
                        helper.getPart(TERMINAL, Direction.NORTH, PatternEncodingTerminalPart.class).isActive(),
                        "terminal is not active"))
                .thenExecuteAfter(5, () -> {
                    var terminal = helper.getPart(TERMINAL, Direction.NORTH, PatternEncodingTerminalPart.class);
                    var player = LoaderHooks.createFakePlayer(helper.getLevel(),
                            new GameProfile(UUID.randomUUID(), "test-pattern-upload"));
                    try {
                        var menu = new PatternEncodingTermMenu(1, player.getInventory(), terminal);
                        menu.setLocator(MenuLocators.forPart(terminal));
                        player.containerMenu = menu;
                        // Required to update the link status
                        menu.broadcastChanges();
                        test.run(menu, terminal);
                    } finally {
                        player.closeContainer();
                    }
                })
                .thenSucceed();
    }
}
