/*
 * Draconic fusion autocrafting, ported from AE2 Draconic Fusion Autocrafter.
 * Copyright (c) 2026 Franchino961, MIT License (META-INF/licenses/AE2DraconicFusionAutocrafter.txt).
 */
package appeng.api.integrations.draconicevolution;

import net.minecraft.server.level.ServerLevel;

import appeng.api.config.LockCraftingMode;
import appeng.api.crafting.IPatternDetails;
import appeng.api.networking.IManagedGridNode;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.KeyCounter;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;

/**
 * Pattern provider logic that sends its processing patterns into a Draconic Evolution fusion crafting setup and starts
 * the craft. A pattern is only accepted if every one of its inputs can be placed and the fusion core starts crafting.
 */
public class FusionPatternProviderLogic extends PatternProviderLogic {
    private final IManagedGridNode mainNode;
    private final PatternProviderLogicHost host;

    public FusionPatternProviderLogic(IManagedGridNode mainNode, PatternProviderLogicHost host) {
        super(mainNode, host);
        this.mainNode = mainNode;
        this.host = host;
    }

    @Override
    public boolean pushPattern(IPatternDetails pattern, KeyCounter[] inputHolder) {
        if (isBusy() || !mainNode.isActive() || !getAvailablePatterns().contains(pattern)
                || getCraftingLockedReason() != LockCraftingMode.NONE
                || !pattern.supportsPushInputsToExternalInventory()) {
            return false;
        }

        var blockEntity = host.getBlockEntity();
        if (!(blockEntity.getLevel() instanceof ServerLevel level)
                || !(pattern.getPrimaryOutput().what() instanceof AEItemKey output)) {
            return false;
        }

        var inputs = new KeyCounter();
        for (var counter : inputHolder) {
            for (var entry : counter) {
                // Fusion crafting only takes items, anything else would be lost
                if (!(entry.getKey() instanceof AEItemKey)) {
                    return false;
                }
                inputs.add(entry.getKey(), entry.getLongValue());
            }
        }

        if (!FusionCrafting.start(level, blockEntity.getBlockPos(), host.getTargets(), inputs, output)) {
            return false;
        }

        onPushPatternSuccess(pattern);
        return true;
    }
}
