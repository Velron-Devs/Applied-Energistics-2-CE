/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.crafting.pattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.google.common.base.Preconditions;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsTooltip;
import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;

public class AEProcessingPattern implements IPatternDetails {
    public static final int MAX_INPUT_SLOTS = 9 * 9;
    public static final int MAX_OUTPUT_SLOTS = 3 * 9;

    private final AEItemKey definition;
    private final List<GenericStack> sparseInputs, sparseOutputs;
    private final Input[] inputs;
    private final List<GenericStack> condensedOutputs;
    private final Map<Integer, ResourceLocation> inputTags;
    /**
     * Maps every slot of {@link #sparseInputs} to its index in {@link #inputs}, or -1.
     */
    private final int[] sparseToInput;

    public AEProcessingPattern(AEItemKey definition) {
        this.definition = definition;

        var encodedPattern = definition.get(AEComponents.ENCODED_PROCESSING_PATTERN);
        if (encodedPattern == null) {
            throw new IllegalArgumentException("Given item does not encode a processing pattern: " + definition);
        } else if (encodedPattern.containsMissingContent()) {
            throw new IllegalArgumentException("Pattern references missing content");
        }

        this.sparseInputs = encodedPattern.sparseInputs();
        this.sparseOutputs = encodedPattern.sparseOutputs();
        this.inputTags = PatternInputTags.get(definition);
        var condensedInputs = PatternInputTags.condense(sparseInputs, inputTags);
        this.inputs = new Input[condensedInputs.size()];
        this.sparseToInput = new int[sparseInputs.size()];
        Arrays.fill(sparseToInput, -1);
        for (int i = 0; i < inputs.length; ++i) {
            var condensed = condensedInputs.get(i);
            inputs[i] = new Input(condensed.stack(), condensed.tag());
            for (int slot : condensed.slots()) {
                sparseToInput[slot] = i;
            }
        }

        // Ordering is preserved by condenseStacks
        this.condensedOutputs = AEPatternHelper.condenseStacks(sparseOutputs);
    }

    public static void encode(ItemStack stack, List<GenericStack> sparseInputs, List<GenericStack> sparseOutputs) {
        if (sparseInputs.stream().noneMatch(Objects::nonNull)) {
            throw new IllegalArgumentException("At least one input must be non-null.");
        }
        Objects.requireNonNull(sparseOutputs.get(0),
                "The first (primary) output must be non-null.");

        stack.set(AEComponents.ENCODED_PROCESSING_PATTERN, new EncodedProcessingPattern(
                sparseInputs, sparseOutputs));
    }

    @Override
    public int hashCode() {
        return definition.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj != null && obj.getClass() == getClass() && ((AEProcessingPattern) obj).definition.equals(definition);
    }

    @Override
    public AEItemKey getDefinition() {
        return definition;
    }

    @Override
    public IInput[] getInputs() {
        return inputs;
    }

    @Override
    public List<GenericStack> getOutputs() {
        return condensedOutputs;
    }

    public List<GenericStack> getSparseInputs() {
        return sparseInputs;
    }

    public List<GenericStack> getSparseOutputs() {
        return sparseOutputs;
    }

    @Override
    public void pushInputsToExternalInventory(KeyCounter[] inputHolder, PatternInputSink inputSink) {
        if (!inputTags.isEmpty()) {
            pushTagInputs(inputHolder, inputSink);
            return;
        }
        if (sparseInputs.size() == inputs.length) {
            // No compression -> no need to reorder
            IPatternDetails.super.pushInputsToExternalInventory(inputHolder, inputSink);
            return;
        }

        var allInputs = new KeyCounter();
        for (var counter : inputHolder) {
            allInputs.addAll(counter);
        }

        // Push according to sparse input order
        for (var sparseInput : sparseInputs) {
            if (sparseInput == null) {
                continue;
            }

            var key = sparseInput.what();
            var amount = sparseInput.amount();
            long available = allInputs.get(key);

            if (available < amount) {
                throw new RuntimeException("Expected at least %d of %s when pushing pattern, but only %d available"
                        .formatted(amount, key, available));
            }

            inputSink.pushInput(key, amount);
            allInputs.remove(key, amount);
        }
    }

    /**
     * Like {@link #pushInputsToExternalInventory}, but the keys of tag inputs can differ from the encoded ones.
     */
    private void pushTagInputs(KeyCounter[] inputHolder, PatternInputSink inputSink) {
        var remaining = new KeyCounter[inputHolder.length];
        for (int i = 0; i < inputHolder.length; i++) {
            remaining[i] = new KeyCounter();
            remaining[i].addAll(inputHolder[i]);
        }

        // Push according to sparse input order
        for (int slot = 0; slot < sparseInputs.size(); slot++) {
            var sparseInput = sparseInputs.get(slot);
            if (sparseInput == null) {
                continue;
            }

            var available = remaining[sparseToInput[slot]];
            var keys = new ArrayList<AEKey>();
            for (var entry : available) {
                keys.add(entry.getKey());
            }

            long amount = sparseInput.amount();
            for (var key : keys) {
                var pushed = Math.min(amount, available.get(key));
                if (pushed > 0) {
                    inputSink.pushInput(key, pushed);
                    available.remove(key, pushed);
                    amount -= pushed;
                    if (amount == 0) {
                        break;
                    }
                }
            }

            if (amount > 0) {
                throw new RuntimeException("Missing %d of %s when pushing pattern"
                        .formatted(amount, sparseInput.what()));
            }
        }
    }

    @Override
    public PatternDetailsTooltip getTooltip(Level level, TooltipFlag flags) {
        var tooltip = IPatternDetails.super.getTooltip(level, flags);
        PatternInputTags.addToTooltip(tooltip, sparseInputs, inputTags);
        return tooltip;
    }

    public static PatternDetailsTooltip getInvalidPatternTooltip(ItemStack stack, Level level,
            @Nullable Exception cause, TooltipFlag flags) {
        var tooltip = new PatternDetailsTooltip(PatternDetailsTooltip.OUTPUT_TEXT_PRODUCES);

        var encodedPattern = stack.get(AEComponents.ENCODED_PROCESSING_PATTERN);
        if (encodedPattern != null) {
            encodedPattern.sparseInputs().stream().filter(Objects::nonNull).forEach(tooltip::addInput);
            encodedPattern.sparseOutputs().stream().filter(Objects::nonNull).forEach(tooltip::addOutput);
        }

        return tooltip;
    }

    private static class Input implements AEPatternInput {
        private final GenericStack[] template;
        private final long multiplier;

        @Nullable
        private final ResourceLocation tag;

        private Input(GenericStack stack, @Nullable ResourceLocation tag) {
            var primary = new GenericStack(stack.what(), 1);
            this.template = tag == null ? new GenericStack[] { primary }
                    : PatternInputTags.possibleInputs(primary, tag);
            this.multiplier = stack.amount();
            this.tag = tag;
        }

        @Override
        public GenericStack[] getPossibleInputs() {
            return template;
        }

        @Override
        public long getMultiplier() {
            return multiplier;
        }

        @Override
        public boolean isValid(AEKey input, Level level) {
            return input.matches(template[0]) || tag != null && PatternInputTags.isTagged(input, tag);
        }

        @Override
        public boolean acceptsOnlyPrimaryInput() {
            return tag == null;
        }

        @Nullable
        @Override
        public AEKey getRemainingKey(AEKey template) {
            return null;
        }
    }

    private static ListTag encodeStackList(GenericStack[] stacks, HolderLookup.Provider registries) {
        ListTag tag = new ListTag();
        boolean foundStack = false;
        for (var stack : stacks) {
            tag.add(GenericStack.writeTag(registries, stack));
            if (stack != null && stack.amount() > 0) {
                foundStack = true;
            }
        }
        Preconditions.checkArgument(foundStack, "List passed to pattern must contain at least one stack.");
        return tag;
    }
}
