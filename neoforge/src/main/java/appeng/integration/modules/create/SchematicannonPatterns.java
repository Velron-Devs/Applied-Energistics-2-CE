/*
 * Ported from Schematicannon Processing Pattern (https://github.com/Myitian/SchematicannonProcessingPattern)
 * by Myitian. Licensed under the MIT License, see META-INF/licenses/SchematicannonProcessingPattern.txt.
 */

package appeng.integration.modules.create;

import java.util.ArrayList;
import java.util.List;

import com.google.common.collect.Sets;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.simibubi.create.AllDataComponents;
import com.simibubi.create.content.schematics.cannon.MaterialChecklist;

import net.minecraft.commands.arguments.item.ItemInput;
import net.minecraft.commands.arguments.item.ItemParser;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;

import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.core.AEConfig;
import appeng.core.definitions.AEItems;
import appeng.core.localization.SchematicannonText;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.EncodedPatternItem;

/**
 * Turns the material checklist of a Create schematicannon into a processing pattern. Only used by the mixins in
 * {@code appeng.mixins.schematicannon}, which are applied when Create is loaded.
 */
public final class SchematicannonPatterns {
    private SchematicannonPatterns() {
    }

    /**
     * @return Whether the printer of the cannon turns this item into a processing pattern.
     */
    public static boolean isPatternInput(ItemStack stack) {
        return AEItems.BLANK_PATTERN.is(stack) || stack.getItem() instanceof EncodedPatternItem<?>;
    }

    /**
     * Replaces the "output is full" check of the paper printer.
     */
    public static boolean isOutputBlocked(ItemStack input, ItemStack output, boolean originallyFull) {
        boolean patternInOutput = AEItems.PROCESSING_PATTERN.is(output);
        if (isPatternInput(input)) {
            return !output.isEmpty() && (!patternInOutput || output.getCount() >= output.getMaxStackSize());
        }
        // Do not let a book overwrite a printed pattern
        return originallyFull || patternInOutput;
    }

    /**
     * @param blueprint The schematic in the cannon, may be empty.
     */
    public static ItemStack createPattern(MaterialChecklist checklist, ItemStack blueprint,
            HolderLookup.Provider registries) {
        var inputs = getInputs(checklist, AEConfig.instance().isSchematicannonAddGathered());

        var result = AEItems.PROCESSING_PATTERN.stack();
        var lore = new ArrayList<Component>();
        if (inputs.size() > AEProcessingPattern.MAX_INPUT_SLOTS) {
            lore.add(SchematicannonText.TooManyMaterials.text(inputs.size(), AEProcessingPattern.MAX_INPUT_SLOTS));
        } else if (!inputs.isEmpty()) {
            result = PatternDetailsHelper.encodeProcessingPattern(inputs, List.of(getOutput(blueprint, registries)));
        }

        if (checklist.blocksNotLoaded && AEConfig.instance().isSchematicannonShowNotLoadedMessage()) {
            lore.add(Component.translatable("create.materialChecklist.blocksNotLoaded"));
        }
        if (!lore.isEmpty()) {
            result.set(DataComponents.LORE, new ItemLore(lore));
        }
        return result;
    }

    private static List<GenericStack> getInputs(MaterialChecklist checklist, boolean addGathered) {
        var items = Sets.union(checklist.required.keySet(), checklist.damageRequired.keySet());
        var inputs = new ArrayList<GenericStack>(items.size());
        for (var item : items) {
            int amount = checklist.getRequiredAmount(item);
            if (!addGathered) {
                amount -= checklist.gathered.getInt(item);
            }
            if (amount > 0) {
                inputs.add(new GenericStack(AEItemKey.of(item), amount));
            }
        }
        return inputs;
    }

    private static GenericStack getOutput(ItemStack blueprint, HolderLookup.Provider registries) {
        var output = parseItem(AEConfig.instance().getSchematicannonOutputItem(), registries);
        if (output.isEmpty()) {
            output = blueprint.isEmpty() ? createEmptySchematic() : blueprint.copyWithCount(1);
        }

        var fileName = blueprint.get(AllDataComponents.SCHEMATIC_FILE);
        if (fileName != null && AEConfig.instance().isSchematicannonShowFileName()) {
            output.set(DataComponents.CUSTOM_NAME, Component.literal(fileName));
        }
        return new GenericStack(AEItemKey.of(output), output.getCount());
    }

    private static ItemStack createEmptySchematic() {
        return new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("create", "schematic")));
    }

    private static ItemStack parseItem(String text, HolderLookup.Provider registries) {
        if (text.isEmpty()) {
            return ItemStack.EMPTY;
        }
        try {
            var parsed = new ItemParser(registries).parse(new StringReader(text));
            return new ItemInput(parsed.item(), parsed.components()).createItemStack(1, false);
        } catch (CommandSyntaxException e) {
            return ItemStack.EMPTY;
        }
    }
}
