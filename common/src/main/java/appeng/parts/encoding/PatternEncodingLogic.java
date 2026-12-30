/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2013 - 2014, AlgorithmX2, All rights reserved.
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

package appeng.parts.encoding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.ids.AEComponents;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEItems;
import appeng.crafting.pattern.AECraftingPattern;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.AESmithingTablePattern;
import appeng.crafting.pattern.AEStonecuttingPattern;
import appeng.crafting.pattern.PatternFaces;
import appeng.crafting.pattern.PatternInputTags;
import appeng.helpers.IPatternTerminalLogicHost;
import appeng.util.ConfigInventory;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.InternalInventoryHost;
import appeng.util.inv.filter.AEItemDefinitionFilter;

public class PatternEncodingLogic implements InternalInventoryHost {

    private final IPatternTerminalLogicHost host;

    private static final int MAX_INPUT_SLOTS = Math.max(AECraftingPattern.CRAFTING_GRID_SLOTS,
            AEProcessingPattern.MAX_INPUT_SLOTS);
    private static final int MAX_OUTPUT_SLOTS = AEProcessingPattern.MAX_OUTPUT_SLOTS;

    private final ConfigInventory encodedInputInv = ConfigInventory.configStacks(MAX_INPUT_SLOTS)
            .changeListener(this::onEncodedInputChanged).allowOverstacking(true).build();
    private final ConfigInventory encodedOutputInv = ConfigInventory.configStacks(MAX_OUTPUT_SLOTS)
            .changeListener(this::onEncodedOutputChanged).allowOverstacking(true).build();

    private final AppEngInternalInventory blankPatternInv = new AppEngInternalInventory(this, 1);
    private final AppEngInternalInventory encodedPatternInv = new AppEngInternalInventory(this, 1);

    private EncodingMode mode = EncodingMode.CRAFTING;
    private boolean substitute = false;
    private boolean substituteFluids = true;
    private boolean isLoading = false;
    @Nullable
    private ResourceLocation stonecuttingRecipeId;
    /**
     * The tags chosen for input slots ("craft tags"), by index in {@link #encodedInputInv}.
     */
    private final Map<Integer, ResourceLocation> inputTags = new LinkedHashMap<>();

    // Insertion faces of the processing inputs, by index in encodedInputInv
    private final int[] inputFaces = new int[MAX_INPUT_SLOTS];
    private boolean facesEnabled;

    public PatternEncodingLogic(IPatternTerminalLogicHost host) {
        this.host = host;
        Arrays.fill(inputFaces, PatternFaces.NONE);
        this.blankPatternInv.setFilter(new AEItemDefinitionFilter(AEItems.BLANK_PATTERN));
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        // Load the encoded inputs and outputs of a pattern if it changes
        if (inv == this.encodedPatternInv) {
            loadEncodedPattern(encodedPatternInv.getStackInSlot(0));
        }

        saveChanges();
    }

    public void saveChanges() {
        // Do not re-save while we're loading since it could overwrite the NBT with incomplete data
        if (!isLoading) {
            host.markForSave();
        }
    }

    @Override
    public void saveChangedInventory(AppEngInternalInventory inv) {
        saveChanges();
    }

    @Override
    public boolean isClientSide() {
        return host.getLevel().isClientSide();
    }

    public boolean isFacesEnabled() {
        return facesEnabled;
    }

    public void setFacesEnabled(boolean enabled) {
        this.facesEnabled = enabled && mode == EncodingMode.PROCESSING;
        saveChanges();
    }

    public int getInputFace(int slot) {
        return slot >= 0 && slot < inputFaces.length ? inputFaces[slot] : PatternFaces.NONE;
    }

    public void setInputFace(int slot, int face) {
        if (facesEnabled && PatternFaces.isValid(face) && slot >= 0 && slot < encodedInputInv.size()
                && encodedInputInv.getStack(slot) != null) {
            inputFaces[slot] = face;
            saveChanges();
        }
    }

    /**
     * Writes the faces of the inputs into an encoded processing pattern.
     */
    public void applyInputFaces(ItemStack pattern) {
        if (!facesEnabled) {
            return;
        }
        var faces = new ArrayList<Integer>(encodedInputInv.size());
        for (int slot = 0; slot < encodedInputInv.size(); slot++) {
            faces.add(encodedInputInv.getStack(slot) == null ? PatternFaces.NONE : inputFaces[slot]);
        }
        var patternFaces = new PatternFaces(faces);
        if (!patternFaces.isEmpty()) {
            pattern.set(AEComponents.PATTERN_FACES, patternFaces);
        }
    }

    private void loadInputFaces(ItemStack pattern) {
        Arrays.fill(inputFaces, PatternFaces.NONE);
        var stored = pattern.get(AEComponents.PATTERN_FACES);
        if (stored == null || stored.isEmpty()) {
            return;
        }
        for (int slot = 0; slot < inputFaces.length && slot < stored.faces().size(); slot++) {
            var face = stored.faces().get(slot);
            inputFaces[slot] = PatternFaces.isValid(face) ? face : PatternFaces.NONE;
        }
        facesEnabled = mode == EncodingMode.PROCESSING;
    }

    private void onEncodedInputChanged() {
        fixCraftingRecipes();
        removeInvalidInputTags();
        // An emptied slot forgets its face
        if (!isLoading) {
            for (int slot = 0; slot < encodedInputInv.size(); slot++) {
                if (inputFaces[slot] != PatternFaces.NONE && encodedInputInv.getStack(slot) == null) {
                    inputFaces[slot] = PatternFaces.NONE;
                }
            }
        }
        saveChanges();
    }

    private void onEncodedOutputChanged() {
        saveChanges();
    }

    private void loadEncodedPattern(ItemStack pattern) {
        if (pattern.isEmpty()) {
            return;
        }

        var details = PatternDetailsHelper.decodePattern(pattern, host.getLevel());

        if (details instanceof AECraftingPattern craftingPattern) {
            loadCraftingPattern(craftingPattern);
        } else if (details instanceof AEProcessingPattern processingPattern) {
            loadProcessingPattern(processingPattern);
        } else if (details instanceof AESmithingTablePattern smithingTablePattern) {
            loadSmithingTablePattern(smithingTablePattern);
        } else if (details instanceof AEStonecuttingPattern stonecuttingPattern) {
            loadStonecuttingPattern(stonecuttingPattern);
        }

        if (details != null) {
            inputTags.clear();
            inputTags.putAll(PatternInputTags.get(details.getDefinition()));
            loadInputFaces(pattern);
        }

        saveChanges();
    }

    public Map<Integer, ResourceLocation> getInputTags() {
        return inputTags;
    }

    /**
     * Sets or removes the tag of an input slot. Ignored if the key in that slot does not have the tag.
     */
    public void setInputTag(int slot, @Nullable ResourceLocation tag) {
        if (slot < 0 || slot >= encodedInputInv.size()) {
            return;
        }
        if (tag == null) {
            inputTags.remove(slot);
        } else {
            var what = encodedInputInv.getKey(slot);
            if (what == null || !PatternInputTags.isTagged(what, tag)) {
                return;
            }
            inputTags.put(slot, tag);
        }
        saveChanges();
    }

    private void removeInvalidInputTags() {
        // While loading, tags may not be available yet
        if (isLoading || inputTags.isEmpty() || host.getLevel() == null || host.getLevel().isClientSide()) {
            return;
        }

        inputTags.entrySet().removeIf(entry -> {
            var what = encodedInputInv.getKey(entry.getKey());
            return what == null || !PatternInputTags.isTagged(what, entry.getValue());
        });
    }

    private void loadCraftingPattern(AECraftingPattern pattern) {
        setMode(EncodingMode.CRAFTING);
        this.substitute = pattern.canSubstitute();
        this.substituteFluids = pattern.canSubstituteFluids();

        fillInventoryFromSparseStacks(encodedInputInv, pattern.getSparseInputs());
        fillInventoryFromSparseStacks(encodedOutputInv, pattern.getSparseOutputs());
    }

    private void loadProcessingPattern(AEProcessingPattern pattern) {
        setMode(EncodingMode.PROCESSING);

        fillInventoryFromSparseStacks(encodedInputInv, pattern.getSparseInputs());
        fillInventoryFromSparseStacks(encodedOutputInv, pattern.getSparseOutputs());
    }

    private void loadSmithingTablePattern(AESmithingTablePattern pattern) {
        setMode(EncodingMode.SMITHING_TABLE);
        this.substitute = pattern.canSubstitute();

        encodedInputInv.clear();
        encodedInputInv.setStack(0, new GenericStack(pattern.getTemplate(), 1));
        encodedInputInv.setStack(1, new GenericStack(pattern.getBase(), 1));
        encodedInputInv.setStack(2, new GenericStack(pattern.getAddition(), 1));
        encodedOutputInv.clear();
    }

    private void loadStonecuttingPattern(AEStonecuttingPattern pattern) {
        setMode(EncodingMode.STONECUTTING);
        stonecuttingRecipeId = pattern.getRecipeId();

        this.substitute = pattern.canSubstitute;

        encodedInputInv.clear();
        encodedInputInv.setStack(0, new GenericStack(pattern.getInput(), 1));
        encodedOutputInv.clear();
    }

    private static void fillInventoryFromSparseStacks(ConfigInventory inv, List<GenericStack> stacks) {
        inv.beginBatch();
        try {
            for (int i = 0; i < inv.size(); i++) {
                inv.setStack(i, i < stacks.size() ? stacks.get(i) : null);
            }
        } finally {
            inv.endBatch();
        }
    }

    public EncodingMode getMode() {
        return mode;
    }

    public void setMode(EncodingMode mode) {
        this.mode = mode;
        if (mode != EncodingMode.PROCESSING) {
            this.facesEnabled = false;
        }
        this.fixCraftingRecipes();
        this.saveChanges();
    }

    public boolean isSubstitution() {
        return this.substitute;
    }

    public void setSubstitution(boolean canSubstitute) {
        this.substitute = canSubstitute;
        this.saveChanges();
    }

    public boolean isFluidSubstitution() {
        return this.substituteFluids;
    }

    public void setFluidSubstitution(boolean canSubstitute) {
        this.substituteFluids = canSubstitute;
        this.saveChanges();
    }

    public @Nullable ResourceLocation getStonecuttingRecipeId() {
        return stonecuttingRecipeId;
    }

    public void setStonecuttingRecipeId(ResourceLocation stonecuttingRecipeId) {
        this.stonecuttingRecipeId = stonecuttingRecipeId;
        this.saveChanges();
    }

    /**
     * The inventory used to store the inputs for encoding them into a pattern. Does not contain real items.
     * <p/>
     * Used for all {@link #getMode() modes}.
     */
    public ConfigInventory getEncodedInputInv() {
        return encodedInputInv;
    }

    /**
     * The inventory used to store the outputs for encoding them into a pattern. Does not contain real items.
     * <p/>
     * Not used for crafting {@link #getMode() modes}.
     */
    public ConfigInventory getEncodedOutputInv() {
        return encodedOutputInv;
    }

    /**
     * Inventory of size 1, which contains the blank patterns for encoding.
     */
    public InternalInventory getBlankPatternInv() {
        return blankPatternInv;
    }

    /**
     * Inventory of size 1, which will receive the encoded pattern and can be used to place an already-encoded pattern
     * for re-encoding.
     */
    public InternalInventory getEncodedPatternInv() {
        return encodedPatternInv;
    }

    public void readFromNBT(CompoundTag data, HolderLookup.Provider registries) {
        isLoading = true;
        try {
            try {
                this.mode = EncodingMode.valueOf(data.getString("mode"));
            } catch (IllegalArgumentException ignored) {
                this.mode = EncodingMode.CRAFTING;
            }
            this.setSubstitution(data.getBoolean("substitute"));
            this.setFluidSubstitution(data.getBoolean("substituteFluids"));

            if (data.contains("stonecuttingRecipeId", Tag.TAG_STRING)) {
                this.stonecuttingRecipeId = ResourceLocation.parse(data.getString("stonecuttingRecipeId"));
            } else {
                this.stonecuttingRecipeId = null;
            }

            blankPatternInv.readFromNBT(data, "blankPattern", registries);
            encodedPatternInv.readFromNBT(data, "encodedPattern", registries);

            encodedInputInv.readFromChildTag(data, "encodedInputs", registries);
            encodedOutputInv.readFromChildTag(data, "encodedOutputs", registries);

            inputTags.clear();
            var tags = data.getCompound("inputTags");
            for (var key : tags.getAllKeys()) {
                var tag = ResourceLocation.tryParse(tags.getString(key));
                try {
                    var slot = Integer.parseInt(key);
                    if (tag != null && slot >= 0 && slot < encodedInputInv.size()) {
                        inputTags.put(slot, tag);
                    }
                } catch (NumberFormatException ignored) {
                }
            }
            Arrays.fill(inputFaces, PatternFaces.NONE);
            var faces = data.getIntArray("inputFaces");
            for (int slot = 0; slot < inputFaces.length && slot < faces.length; slot++) {
                inputFaces[slot] = PatternFaces.isValid(faces[slot]) ? faces[slot] : PatternFaces.NONE;
            }
            facesEnabled = data.getBoolean("facesEnabled") && mode == EncodingMode.PROCESSING;
        } finally {
            isLoading = false;
        }
    }

    public void writeToNBT(CompoundTag data, HolderLookup.Provider registries) {
        data.putString("mode", this.mode.name());
        data.putBoolean("substitute", this.substitute);
        data.putBoolean("substituteFluids", this.substituteFluids);
        data.putIntArray("inputFaces", this.inputFaces.clone());
        data.putBoolean("facesEnabled", this.facesEnabled);
        if (this.stonecuttingRecipeId != null) {
            data.putString("stonecuttingRecipeId", this.stonecuttingRecipeId.toString());
        }
        blankPatternInv.writeToNBT(data, "blankPattern", registries);
        encodedPatternInv.writeToNBT(data, "encodedPattern", registries);
        encodedInputInv.writeToChildTag(data, "encodedInputs", registries);
        encodedOutputInv.writeToChildTag(data, "encodedOutputs", registries);
        if (!inputTags.isEmpty()) {
            var tags = new CompoundTag();
            inputTags.forEach((slot, tag) -> tags.putString(String.valueOf(slot), tag.toString()));
            data.put("inputTags", tags);
        }
    }

    private void fixCraftingRecipes() {
        // Do not do this on the client since the server will always sync the correct state to us anyway
        if (host.getLevel() == null || host.getLevel().isClientSide()) {
            return;
        }

        if (getMode() != EncodingMode.PROCESSING) {
            var craftingGrid = getEncodedInputInv();
            for (int slot = 0; slot < craftingGrid.size(); slot++) {
                var stack = craftingGrid.getStack(slot);
                if (stack == null) {
                    continue;
                }

                // Crafting recipes only support real items, not wrapped fluids or similar things
                if (!AEItemKey.is(stack.what())) {
                    craftingGrid.setStack(slot, null);
                    continue;
                }

                // Clamp item count to 1 for crafting recipes
                if (stack.amount() != 1) {
                    craftingGrid.setStack(slot, new GenericStack(stack.what(), 1));
                }
            }
        }
    }
}
