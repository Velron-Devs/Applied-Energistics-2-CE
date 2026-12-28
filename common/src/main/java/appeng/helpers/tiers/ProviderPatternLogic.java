package appeng.helpers.tiers;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.ids.AEComponents;
import appeng.api.networking.IManagedGridNode;
import appeng.core.definitions.AEItems;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.items.tiers.PatternPackageItem;

public class ProviderPatternLogic extends PatternProviderLogic {
    private static final int MEMORY_CARD_LIMIT = 256;
    private static final Set<ProviderPatternLogic> DIRTY = new LinkedHashSet<>();

    public ProviderPatternLogic(IManagedGridNode mainNode, PatternProviderLogicHost host, int size) {
        super(mainNode, host, size);
    }

    @Override
    public void updatePatterns() {
        if (!isClientSide()) {
            DIRTY.add(this);
        }
    }

    private void decodePatterns() {
        super.updatePatterns();
    }

    public static void flush() {
        if (!DIRTY.isEmpty()) {
            var batch = List.copyOf(DIRTY);
            DIRTY.clear();
            batch.forEach(ProviderPatternLogic::decodePatterns);
        }
    }

    public static void discardPending() {
        DIRTY.clear();
    }

    @Override
    public void addDrops(List<ItemStack> drops) {
        List<ItemStack> all = new ArrayList<>();
        super.addDrops(all);
        List<ItemStack> patterns = new ArrayList<>();
        for (var stack : all) {
            if (PatternDetailsHelper.isEncodedPattern(stack)) {
                patterns.add(stack);
            } else if (!stack.isEmpty()) {
                drops.add(stack);
            }
        }
        drops.addAll(PatternPackageItem.packIfMany(patterns));
    }

    @Override
    public void exportSettings(DataComponentMap.Builder builder) {
        List<ItemStack> patterns = new ArrayList<>();
        for (var stack : getPatternInv()) {
            if (!stack.isEmpty()) {
                patterns.add(stack);
            }
        }
        if (patterns.size() <= MEMORY_CARD_LIMIT) {
            builder.set(AEComponents.EXPORTED_PATTERNS, ItemContainerContents.fromItems(patterns));
        }
    }

    @Override
    public void importSettings(DataComponentMap input, @Nullable Player player) {
        if (input.has(AEComponents.EXPORTED_PATTERNS)) {
            if (player != null && !player.level().isClientSide() && !player.getAbilities().instabuild) {
                returnPatterns(player);
            }
            super.importSettings(input, player);
        }
    }

    private void returnPatterns(Player player) {
        var patterns = getPatternInv();
        var playerInventory = player.getInventory();
        int blanks = 0;
        for (int i = 0; i < patterns.size(); i++) {
            var stack = patterns.getStackInSlot(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (AEItems.CRAFTING_PATTERN.is(stack) || AEItems.PROCESSING_PATTERN.is(stack)
                    || AEItems.SMITHING_TABLE_PATTERN.is(stack) || AEItems.STONECUTTING_PATTERN.is(stack)
                    || AEItems.BLANK_PATTERN.is(stack)) {
                blanks += stack.getCount();
            } else {
                playerInventory.placeItemBackInInventory(stack);
            }
            patterns.setItemDirect(i, ItemStack.EMPTY);
        }
        while (blanks > 0) {
            var stack = AEItems.BLANK_PATTERN.stack(Math.min(blanks, AEItems.BLANK_PATTERN.stack().getMaxStackSize()));
            blanks -= stack.getCount();
            playerInventory.placeItemBackInInventory(stack);
        }
    }
}
