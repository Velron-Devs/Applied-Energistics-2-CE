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

package appeng.menu.me.items;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.crafting.StonecutterRecipe;

import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.shorts.ShortSet;

import appeng.api.config.Actionable;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.client.gui.Icon;
import appeng.client.gui.me.items.PatternEncodingTermScreen;
import appeng.core.definitions.AEItems;
import appeng.crafting.pattern.AECraftingPattern;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.PatternFaces;
import appeng.crafting.pattern.PatternInputTags;
import appeng.helpers.IPatternTerminalMenuHost;
import appeng.helpers.upload.PatternUpload;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.me.common.MEStorageMenu;
import appeng.menu.slot.FakeSlot;
import appeng.menu.slot.PatternTermSlot;
import appeng.menu.slot.RestrictedInputSlot;
import appeng.parts.encoding.EncodingMode;
import appeng.parts.encoding.PatternEncodingLogic;
import appeng.util.ConfigInventory;

/**
 * Can only be used with a host that implements {@link PatternEncodingLogic}.
 *
 * @see PatternEncodingTermScreen
 */
public class PatternEncodingTermMenu extends MEStorageMenu {

    private static final int CRAFTING_GRID_WIDTH = 3;
    private static final int CRAFTING_GRID_HEIGHT = 3;
    private static final int CRAFTING_GRID_SLOTS = CRAFTING_GRID_WIDTH * CRAFTING_GRID_HEIGHT;

    private static final String ACTION_SET_MODE = "setMode";
    private static final String ACTION_ENCODE = "encode";
    private static final String ACTION_CLEAR = "clear";
    private static final String ACTION_SET_SUBSTITUTION = "setSubstitution";
    private static final String ACTION_SET_FLUID_SUBSTITUTION = "setFluidSubstitution";
    private static final String ACTION_SET_STONECUTTING_RECIPE_ID = "setStonecuttingRecipeId";
    private static final String ACTION_CYCLE_PROCESSING_OUTPUT = "cycleProcessingOutput";
    private static final String ACTION_SET_INPUT_TAG = "setInputTag";
    private static final String ACTION_SET_FACES_ENABLED = "setFacesEnabled";
    private static final String ACTION_SET_INPUT_FACE = "setInputFace";
    private static final String ACTION_RETURN_PATTERN = "returnPattern";
    private static final String ACTION_SET_BLANK_RESTOCK = "setBlankRestock";
    private static final String ACTION_REQUEST_PROVIDERS = "requestPatternProviders";
    private static final String ACTION_UPLOAD_PATTERN = "uploadPattern";
    private static final String ACTION_AUTO_UPLOAD_PATTERN = "autoUploadPattern";

    public static final MenuType<PatternEncodingTermMenu> TYPE = MenuTypeBuilder
            .create(PatternEncodingTermMenu::new, IPatternTerminalMenuHost.class)
            .build("patternterm");

    private final PatternEncodingLogic encodingLogic;
    private final FakeSlot[] craftingGridSlots = new FakeSlot[9];
    private final FakeSlot[] processingInputSlots = new FakeSlot[AEProcessingPattern.MAX_INPUT_SLOTS];
    private final FakeSlot[] processingOutputSlots = new FakeSlot[AEProcessingPattern.MAX_OUTPUT_SLOTS];
    private final FakeSlot stonecuttingInputSlot;
    private final FakeSlot smithingTableTemplateSlot;
    private final FakeSlot smithingTableBaseSlot;
    private final FakeSlot smithingTableAdditionSlot;
    private final PatternTermSlot craftOutputSlot;
    private final RestrictedInputSlot blankPatternSlot;
    private final RestrictedInputSlot encodedPatternSlot;
    // 9x9 inventory wrapper to feed into the crafting mode slots

    private final ConfigInventory encodedInputsInv;
    private final ConfigInventory encodedOutputsInv;

    private RecipeHolder<CraftingRecipe> currentRecipe;
    // The current mode is essentially the last-known client-side version of mode
    private EncodingMode currentMode;

    private final PatternUpload patternUpload = new PatternUpload();
    // Chosen by the player on the client
    private boolean restockBlanks = true;

    @GuiSync(97)
    public EncodingMode mode = EncodingMode.CRAFTING;
    @GuiSync(96)
    public boolean substitute = false;
    @GuiSync(95)
    public boolean substituteFluids = true;
    @GuiSync(94)
    @Nullable
    public ResourceLocation stonecuttingRecipeId;
    /**
     * The tags of input slots, encoded as "slot=tag" separated by ";".
     */
    @GuiSync(93)
    public String inputTags = "";
    private String parsedTagsSource = "";
    private Map<Integer, ResourceLocation> parsedTags = Map.of();
    /**
     * Whether processing patterns are encoded with the insertion faces of their inputs.
     */
    @GuiSync(92)
    public boolean facesEnabled = false;
    /**
     * The faces of the processing inputs, one character per slot: '-' for none, otherwise the face value.
     */
    @GuiSync(91)
    public String inputFaces = "";

    private final List<RecipeHolder<StonecutterRecipe>> stonecuttingRecipes = new ArrayList<>();

    /**
     * Whether fluids can be substituted or not depends on the recipe. This set contains the slots of the crafting
     * matrix that support such substitution.
     */
    public IntSet slotsSupportingFluidSubstitution = new IntArraySet();

    public PatternEncodingTermMenu(int id, Inventory ip, IPatternTerminalMenuHost host) {
        this(TYPE, id, ip, host, true);
    }

    public PatternEncodingTermMenu(MenuType<?> menuType, int id, Inventory ip, IPatternTerminalMenuHost host,
            boolean bindInventory) {
        super(menuType, id, ip, host, bindInventory);
        this.encodingLogic = host.getLogic();
        this.encodedInputsInv = encodingLogic.getEncodedInputInv();
        this.encodedOutputsInv = encodingLogic.getEncodedOutputInv();

        // Wrappers for use with slots
        var encodedInputs = encodedInputsInv.createMenuWrapper();
        var encodedOutputs = encodedOutputsInv.createMenuWrapper();

        // Create the 3x3 crafting input grid for crafting mode
        for (int i = 0; i < CRAFTING_GRID_SLOTS; i++) {
            var slot = new FakeSlot(encodedInputs, i);
            slot.setHideAmount(true);
            this.addSlot(this.craftingGridSlots[i] = slot, SlotSemantics.CRAFTING_GRID);
        }
        // Create the output slot used for crafting mode patterns
        this.addSlot(this.craftOutputSlot = new PatternTermSlot(), SlotSemantics.CRAFTING_RESULT);

        // Create as many slots as needed for processing inputs and outputs
        for (int i = 0; i < processingInputSlots.length; i++) {
            this.addSlot(this.processingInputSlots[i] = new FakeSlot(encodedInputs, i),
                    SlotSemantics.PROCESSING_INPUTS);
        }
        for (int i = 0; i < this.processingOutputSlots.length; i++) {
            this.addSlot(this.processingOutputSlots[i] = new FakeSlot(encodedOutputs, i),
                    SlotSemantics.PROCESSING_OUTPUTS);
        }
        this.processingOutputSlots[0].setIcon(Icon.BACKGROUND_PRIMARY_OUTPUT);

        // Input for stonecutting pattern encoding
        this.addSlot(this.stonecuttingInputSlot = new FakeSlot(encodedInputs, 0),
                SlotSemantics.STONECUTTING_INPUT);
        this.stonecuttingInputSlot.setHideAmount(true);

        // Input for smithing table pattern encoding
        this.addSlot(this.smithingTableTemplateSlot = new FakeSlot(encodedInputs, 0),
                SlotSemantics.SMITHING_TABLE_TEMPLATE);
        this.smithingTableTemplateSlot.setHideAmount(true);
        this.addSlot(this.smithingTableBaseSlot = new FakeSlot(encodedInputs, 1),
                SlotSemantics.SMITHING_TABLE_BASE);
        this.smithingTableBaseSlot.setHideAmount(true);
        this.addSlot(this.smithingTableAdditionSlot = new FakeSlot(encodedInputs, 2),
                SlotSemantics.SMITHING_TABLE_ADDITION);
        this.smithingTableAdditionSlot.setHideAmount(true);

        this.addSlot(this.blankPatternSlot = new RestrictedInputSlot(RestrictedInputSlot.PlacableItemType.BLANK_PATTERN,
                encodingLogic.getBlankPatternInv(), 0), SlotSemantics.BLANK_PATTERN);
        this.addSlot(
                this.encodedPatternSlot = new RestrictedInputSlot(RestrictedInputSlot.PlacableItemType.ENCODED_PATTERN,
                        encodingLogic.getEncodedPatternInv(), 0),
                SlotSemantics.ENCODED_PATTERN);

        this.encodedPatternSlot.setStackLimit(1);

        registerClientAction(ACTION_ENCODE, this::encode);
        registerClientAction(ACTION_RETURN_PATTERN, this::returnEncodedPattern);
        registerClientAction(ACTION_SET_BLANK_RESTOCK, Boolean.class, this::setRestockBlanks);
        registerClientAction(ACTION_REQUEST_PROVIDERS, this::requestPatternProviders);
        registerClientAction(ACTION_UPLOAD_PATTERN, Integer.class, this::uploadPattern);
        registerClientAction(ACTION_AUTO_UPLOAD_PATTERN, Integer.class, this::autoUploadPattern);
        registerClientAction(ACTION_SET_STONECUTTING_RECIPE_ID, ResourceLocation.class,
                encodingLogic::setStonecuttingRecipeId);
        registerClientAction(ACTION_CLEAR, this::clear);
        registerClientAction(ACTION_SET_MODE, EncodingMode.class, encodingLogic::setMode);
        registerClientAction(ACTION_SET_SUBSTITUTION, Boolean.class, encodingLogic::setSubstitution);
        registerClientAction(ACTION_SET_FLUID_SUBSTITUTION, Boolean.class, encodingLogic::setFluidSubstitution);
        registerClientAction(ACTION_CYCLE_PROCESSING_OUTPUT, this::cycleProcessingOutput);
        registerClientAction(ACTION_SET_INPUT_TAG, String.class, this::receiveInputTag);
        registerClientAction(ACTION_SET_FACES_ENABLED, Boolean.class, encodingLogic::setFacesEnabled);
        registerClientAction(ACTION_SET_INPUT_FACE, String.class, this::receiveInputFace);

        updateStonecuttingRecipes();
    }

    @Override
    public void setItem(int slotID, int stateId, ItemStack stack) {
        super.setItem(slotID, stateId, stack);
        this.getAndUpdateOutput();
    }

    @Override
    public void initializeContents(int stateId, List<ItemStack> items, ItemStack carried) {
        super.initializeContents(stateId, items, carried);
        this.getAndUpdateOutput();
    }

    private ItemStack getAndUpdateOutput() {
        var level = this.getPlayerInventory().player.level();

        var items = NonNullList.withSize(CRAFTING_GRID_WIDTH * CRAFTING_GRID_HEIGHT, ItemStack.EMPTY);
        boolean invalidIngredients = false;
        for (int x = 0; x < items.size(); x++) {
            var stack = getEncodedCraftingIngredient(x);
            if (stack != null) {
                items.set(x, stack);
            } else {
                invalidIngredients = true;
            }
        }

        var input = CraftingInput.of(CRAFTING_GRID_WIDTH, CRAFTING_GRID_HEIGHT, items);

        if (this.currentRecipe == null || !this.currentRecipe.value().matches(input, level)) {
            if (invalidIngredients) {
                this.currentRecipe = null;
            } else {
                this.currentRecipe = level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, level)
                        .orElse(null);
            }
            this.currentMode = this.mode;
            checkFluidSubstitutionSupport();
        }

        final ItemStack is;

        if (this.currentRecipe == null) {
            is = ItemStack.EMPTY;
        } else {
            is = this.currentRecipe.value().assemble(input, level.registryAccess());
        }

        this.craftOutputSlot.setResultItem(is);
        return is;
    }

    private void checkFluidSubstitutionSupport() {
        this.slotsSupportingFluidSubstitution.clear();

        if (this.currentRecipe == null) {
            return; // No recipe -> no substitution
        }

        var encodedPattern = encodePattern();
        if (encodedPattern != null) {
            var decodedPattern = PatternDetailsHelper.decodePattern(encodedPattern,
                    this.getPlayerInventory().player.level());
            if (decodedPattern instanceof AECraftingPattern craftingPattern) {
                for (int i = 0; i < craftingPattern.getSparseInputs().size(); i++) {
                    if (craftingPattern.getValidFluid(i) != null) {
                        slotsSupportingFluidSubstitution.add(i);
                    }
                }
            }
        }
    }

    public void encode() {
        if (isClientSide()) {
            sendClientAction(ACTION_ENCODE);
            return;
        }

        ItemStack encodedPattern = encodePattern();
        if (encodedPattern != null) {
            var encodeOutput = this.encodedPatternSlot.getItem();

            // first check the output slots, should either be null, or a pattern (encoded or otherwise)
            if (!encodeOutput.isEmpty()
                    && !PatternDetailsHelper.isEncodedPattern(encodeOutput)
                    && !AEItems.BLANK_PATTERN.is(encodeOutput)) {
                return;
            } // if nothing is there we should snag a new pattern.
            else if (encodeOutput.isEmpty()) {
                this.refillBlank();
                var blankPattern = this.blankPatternSlot.getItem();
                if (!isPattern(blankPattern)) {
                    return; // no blanks.
                }

                // remove one, and try to pull another if needed
                blankPattern.shrink(1);
                if (blankPattern.getCount() <= 0) {
                    this.refillBlank();
                }
            }

            this.encodedPatternSlot.set(encodedPattern);
        } else {
            clearPattern();
        }
    }

    /**
     * Refills the blank pattern slot if it is empty by pulling a stack from the grid storage, or just one if the player
     * does not want it to be restocked
     */
    public void refillBlank() {
        if (this.blankPatternSlot.getItem().isEmpty()) {
            long extracted = Objects.requireNonNull(this.getGridNode()).getGrid().getStorageService()
                    .getInventory().extract(
                            AEItemKey.of(AEItems.BLANK_PATTERN),
                            restockBlanks ? AEItems.BLANK_PATTERN.stack().getMaxStackSize() : 1,
                            Actionable.MODULATE,
                            IActionSource.ofMachine(this.getActionHost()));

            if (extracted > 0) {
                this.blankPatternSlot.set(new ItemStack(AEItems.BLANK_PATTERN, (int) extracted));
            } else {
                this.blankPatternSlot.set(ItemStack.EMPTY);
            }
        }
    }

    public void setRestockBlanks(boolean restock) {
        this.restockBlanks = restock;
        if (isClientSide()) {
            sendClientAction(ACTION_SET_BLANK_RESTOCK, restock);
        }
    }

    /**
     * Turns the encoded pattern back into a blank one. It goes into the blank pattern slot, else into the network, else
     * to the player.
     */
    public void returnEncodedPattern() {
        if (isClientSide()) {
            sendClientAction(ACTION_RETURN_PATTERN);
            return;
        }

        var encoded = this.encodedPatternSlot.getItem();
        if (!PatternDetailsHelper.isEncodedPattern(encoded)) {
            return;
        }

        var blanks = AEItems.BLANK_PATTERN.stack(encoded.getCount());
        this.encodedPatternSlot.set(ItemStack.EMPTY);

        var inSlot = this.blankPatternSlot.getItem();
        if (inSlot.isEmpty()) {
            this.blankPatternSlot.set(blanks);
            return;
        }
        if (AEItems.BLANK_PATTERN.is(inSlot) && inSlot.getCount() + blanks.getCount() <= inSlot.getMaxStackSize()) {
            this.blankPatternSlot.set(inSlot.copyWithCount(inSlot.getCount() + blanks.getCount()));
            return;
        }

        var node = this.getGridNode();
        if (node != null && node.isActive()) {
            var inserted = node.getGrid().getStorageService().getInventory().insert(
                    AEItemKey.of(AEItems.BLANK_PATTERN), blanks.getCount(), Actionable.MODULATE,
                    IActionSource.ofMachine(this.getActionHost()));
            blanks.shrink((int) inserted);
        }
        if (!blanks.isEmpty()) {
            getPlayerInventory().placeItemBackInInventory(blanks);
        }
    }

    /**
     * Asks for the pattern providers the encoded pattern can be uploaded to.
     */
    public void requestPatternProviders() {
        if (isClientSide()) {
            sendClientAction(ACTION_REQUEST_PROVIDERS);
        } else if (getPlayer() instanceof ServerPlayer player) {
            patternUpload.sendProviders(this, player, encodedPatternSlot);
        }
    }

    /**
     * Uploads the encoded pattern to a provider of the list last sent to the client.
     */
    public void uploadPattern(int provider) {
        if (isClientSide()) {
            sendClientAction(ACTION_UPLOAD_PATTERN, provider);
        } else if (getPlayer() instanceof ServerPlayer player) {
            patternUpload.upload(this, player, encodedPatternSlot, provider, false);
        }
    }

    /**
     * Like {@link #uploadPattern}, but tells the player where the pattern went.
     */
    public void autoUploadPattern(int provider) {
        if (isClientSide()) {
            sendClientAction(ACTION_AUTO_UPLOAD_PATTERN, provider);
        } else if (getPlayer() instanceof ServerPlayer player) {
            patternUpload.upload(this, player, encodedPatternSlot, provider, true);
        }
    }

    /**
     * Clears the pattern in the encoded pattern slot.
     */
    private void clearPattern() {
        var encodedPattern = this.encodedPatternSlot.getItem();
        if (PatternDetailsHelper.isEncodedPattern(encodedPattern)) {
            this.encodedPatternSlot.set(
                    AEItems.BLANK_PATTERN.stack(encodedPattern.getCount()));
        }
    }

    @Nullable
    private ItemStack encodePattern() {
        var pattern = switch (this.mode) {
            case CRAFTING -> encodeCraftingPattern();
            case PROCESSING -> encodeProcessingPattern();
            case SMITHING_TABLE -> encodeSmithingTablePattern();
            case STONECUTTING -> encodeStonecuttingPattern();
        };
        if (pattern != null) {
            PatternInputTags.apply(pattern, getTagsToEncode());
            if (this.mode == EncodingMode.PROCESSING) {
                encodingLogic.applyInputFaces(pattern);
            }
        }
        return pattern;
    }

    /**
     * The tags of the slots used by the current mode, which match the key in their slot.
     */
    private Map<Integer, ResourceLocation> getTagsToEncode() {
        int slotCount = switch (this.mode) {
            case CRAFTING -> CRAFTING_GRID_SLOTS;
            case PROCESSING -> encodedInputsInv.size();
            case SMITHING_TABLE -> 3;
            case STONECUTTING -> 1;
        };

        var result = new LinkedHashMap<Integer, ResourceLocation>();
        getInputTags().forEach((slot, tag) -> {
            if (slot >= 0 && slot < slotCount) {
                var what = encodedInputsInv.getKey(slot);
                if (what != null && PatternInputTags.isTagged(what, tag)) {
                    result.put(slot, tag);
                }
            }
        });
        return result;
    }

    public Map<Integer, ResourceLocation> getInputTags() {
        if (isServerSide()) {
            return encodingLogic.getInputTags();
        }

        if (!parsedTagsSource.equals(inputTags)) {
            var result = new LinkedHashMap<Integer, ResourceLocation>();
            for (var part : inputTags.split(";")) {
                var separator = part.indexOf('=');
                if (separator > 0) {
                    result.put(Integer.parseInt(part.substring(0, separator)),
                            ResourceLocation.parse(part.substring(separator + 1)));
                }
            }
            parsedTags = result;
            parsedTagsSource = inputTags;
        }
        return parsedTags;
    }

    /**
     * @return The index of the encoded input behind the given slot, or -1 if it's not an input slot of the current
     *         mode.
     */
    public int getInputIndex(@Nullable Slot slot) {
        if (slot == null) {
            return -1;
        }
        switch (this.mode) {
            case CRAFTING -> {
                for (int i = 0; i < craftingGridSlots.length; i++) {
                    if (craftingGridSlots[i] == slot) {
                        return i;
                    }
                }
            }
            case PROCESSING -> {
                for (int i = 0; i < processingInputSlots.length; i++) {
                    if (processingInputSlots[i] == slot) {
                        return i;
                    }
                }
            }
            case SMITHING_TABLE -> {
                if (slot == smithingTableTemplateSlot) {
                    return 0;
                } else if (slot == smithingTableBaseSlot) {
                    return 1;
                } else if (slot == smithingTableAdditionSlot) {
                    return 2;
                }
            }
            case STONECUTTING -> {
                if (slot == stonecuttingInputSlot) {
                    return 0;
                }
            }
        }
        return -1;
    }

    /**
     * Sets the tag of an input slot, or removes it if the tag is null.
     */
    public void setInputTag(int slot, @Nullable ResourceLocation tag) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_INPUT_TAG, slot + "=" + (tag == null ? "" : tag.toString()));
        } else {
            encodingLogic.setInputTag(slot, tag);
        }
    }

    // The client is not trusted: the slot and tag are validated by the encoding logic
    private void receiveInputTag(String value) {
        var separator = value.indexOf('=');
        if (separator <= 0) {
            return;
        }
        int slot;
        try {
            slot = Integer.parseInt(value.substring(0, separator));
        } catch (NumberFormatException e) {
            return;
        }
        var tagName = value.substring(separator + 1);
        if (tagName.isEmpty()) {
            encodingLogic.setInputTag(slot, null);
        } else {
            var tag = ResourceLocation.tryParse(tagName);
            if (tag != null) {
                encodingLogic.setInputTag(slot, tag);
            }
        }
    }

    public boolean isFacesEnabled() {
        return facesEnabled && mode == EncodingMode.PROCESSING;
    }

    public void setFacesEnabled(boolean enabled) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_FACES_ENABLED, enabled);
        } else {
            encodingLogic.setFacesEnabled(enabled);
        }
    }

    public int getInputFace(int slot) {
        if (isServerSide()) {
            return encodingLogic.getInputFace(slot);
        }
        if (slot < 0 || slot >= inputFaces.length() || inputFaces.charAt(slot) == '-') {
            return PatternFaces.NONE;
        }
        return inputFaces.charAt(slot) - '0';
    }

    public void setInputFace(int slot, int face) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_INPUT_FACE, slot + "=" + face);
        } else {
            encodingLogic.setInputFace(slot, face);
        }
    }

    // The client is not trusted: the slot and face are validated by the encoding logic
    private void receiveInputFace(String value) {
        var separator = value.indexOf('=');
        if (separator <= 0) {
            return;
        }
        try {
            encodingLogic.setInputFace(Integer.parseInt(value.substring(0, separator)),
                    Integer.parseInt(value.substring(separator + 1)));
        } catch (NumberFormatException ignored) {
        }
    }

    @Nullable
    private ItemStack encodeCraftingPattern() {
        var ingredients = new ItemStack[CRAFTING_GRID_SLOTS];
        boolean valid = false;
        for (int x = 0; x < ingredients.length; x++) {
            ingredients[x] = getEncodedCraftingIngredient(x);
            if (ingredients[x] == null) {
                return null; // Invalid item
            } else if (!ingredients[x].isEmpty()) {
                // At least one input must be set, but it doesn't matter which one
                valid = true;
            }
        }
        if (!valid) {
            return null;
        }

        var result = this.getAndUpdateOutput();
        if (result.isEmpty() || currentRecipe == null) {
            return null;
        }

        return PatternDetailsHelper.encodeCraftingPattern(this.currentRecipe, ingredients, result, isSubstitute(),
                isSubstituteFluids());
    }

    @Nullable
    private ItemStack encodeProcessingPattern() {
        var inputs = new GenericStack[encodedInputsInv.size()];
        boolean valid = false;
        for (int slot = 0; slot < encodedInputsInv.size(); slot++) {
            inputs[slot] = encodedInputsInv.getStack(slot);
            if (inputs[slot] != null) {
                // At least one input must be set, but it doesn't matter which one
                valid = true;
            }
        }
        if (!valid) {
            return null;
        }

        var outputs = new GenericStack[encodedOutputsInv.size()];
        for (int slot = 0; slot < encodedOutputsInv.size(); slot++) {
            outputs[slot] = encodedOutputsInv.getStack(slot);
        }
        if (outputs[0] == null) {
            // The first output slot is required
            return null;
        }

        return PatternDetailsHelper.encodeProcessingPattern(Arrays.asList(inputs), Arrays.asList(outputs));
    }

    @Nullable
    private ItemStack encodeSmithingTablePattern() {
        if (!(encodedInputsInv.getKey(0) instanceof AEItemKey template)
                || !(encodedInputsInv.getKey(1) instanceof AEItemKey base)
                || !(encodedInputsInv.getKey(2) instanceof AEItemKey addition)) {
            return null;
        }

        var input = new SmithingRecipeInput(
                template.toStack(),
                base.toStack(),
                addition.toStack());

        var level = getPlayer().level();
        var recipe = level.getRecipeManager()
                .getRecipeFor(RecipeType.SMITHING, input, level)
                .orElse(null);
        if (recipe == null) {
            return null;
        }

        var output = AEItemKey.of(recipe.value().assemble(input, level.registryAccess()));

        return PatternDetailsHelper.encodeSmithingTablePattern(recipe, template, base, addition, output,
                encodingLogic.isSubstitution());
    }

    @Nullable
    private ItemStack encodeStonecuttingPattern() {
        // Find the selected recipe
        if (stonecuttingRecipeId == null) {
            return null;
        }

        if (!(encodedInputsInv.getKey(0) instanceof AEItemKey input)) {
            return null;
        }

        var recipeInput = new SingleRecipeInput(input.toStack());

        var level = getPlayer().level();
        var recipe = level.getRecipeManager()
                .getRecipeFor(RecipeType.STONECUTTING, recipeInput, level, stonecuttingRecipeId)
                .orElse(null);
        if (recipe == null) {
            return null;
        }

        var output = AEItemKey.of(recipe.value().getResultItem(level.registryAccess()));

        return PatternDetailsHelper.encodeStonecuttingPattern(recipe, input, output, encodingLogic.isSubstitution());
    }

    /**
     * Get potential crafting ingredient encoded in given slot, return null if something is encoded in the slot, but
     * it's not an item.
     */
    @Nullable
    private ItemStack getEncodedCraftingIngredient(int slot) {
        var what = encodedInputsInv.getKey(slot);
        if (what == null) {
            return ItemStack.EMPTY;
        } else if (what instanceof AEItemKey itemKey) {
            return itemKey.toStack(1);
        } else {
            return null; // There's something in this slot that's not an item
        }
    }

    private boolean isPattern(ItemStack output) {
        if (output.isEmpty()) {
            return false;
        }

        return AEItems.BLANK_PATTERN.is(output);
    }

    @Override
    public void broadcastChanges() {
        super.broadcastChanges();

        if (isServerSide()) {
            if (this.mode != encodingLogic.getMode()) {
                this.setMode(encodingLogic.getMode());
            }

            this.substitute = encodingLogic.isSubstitution();
            this.substituteFluids = encodingLogic.isFluidSubstitution();
            this.facesEnabled = encodingLogic.isFacesEnabled();
            var faces = new StringBuilder();
            for (int slot = 0; slot < encodedInputsInv.size(); slot++) {
                var face = encodingLogic.getInputFace(slot);
                faces.append(face == PatternFaces.NONE ? "-" : String.valueOf(face));
            }
            this.inputFaces = faces.toString();
            this.stonecuttingRecipeId = encodingLogic.getStonecuttingRecipeId();
            this.inputTags = encodingLogic.getInputTags().entrySet().stream()
                    .map(e -> e.getKey() + "=" + e.getValue())
                    .collect(Collectors.joining(";"));
        }
    }

    @Override
    public void onServerDataSync(ShortSet updatedFields) {
        super.onServerDataSync(updatedFields);

        // Update slot visibility
        for (var slot : craftingGridSlots) {
            slot.setActive(mode == EncodingMode.CRAFTING);
        }
        craftOutputSlot.setActive(mode == EncodingMode.CRAFTING);
        for (var slot : processingInputSlots) {
            slot.setActive(mode == EncodingMode.PROCESSING);
        }
        for (var slot : processingOutputSlots) {
            slot.setActive(mode == EncodingMode.PROCESSING);
        }

        if (this.currentMode != this.mode) {
            this.encodingLogic.setMode(this.mode);
            this.getAndUpdateOutput();
            this.updateStonecuttingRecipes();
        }
    }

    @Override
    public void onSlotChange(Slot s) {
        if (s == this.encodedPatternSlot && isServerSide()) {
            this.broadcastChanges();
        }

        if (s == this.stonecuttingInputSlot) {
            updateStonecuttingRecipes();
        }
    }

    private void updateStonecuttingRecipes() {
        stonecuttingRecipes.clear();
        if (encodedInputsInv.getKey(0) instanceof AEItemKey itemKey) {
            var level = getPlayer().level();
            var recipeManager = level.getRecipeManager();
            var recipeInput = new SingleRecipeInput(itemKey.toStack());
            stonecuttingRecipes.addAll(
                    recipeManager.getRecipesFor(RecipeType.STONECUTTING, recipeInput, level));
        }

        // Deselect a recipe that is now unavailable
        if (stonecuttingRecipeId != null
                && stonecuttingRecipes.stream().noneMatch(r -> r.id().equals(stonecuttingRecipeId))) {
            stonecuttingRecipeId = null;
        }
    }

    public void clear() {
        if (isClientSide()) {
            sendClientAction(ACTION_CLEAR);
            return;
        }

        encodedInputsInv.clear();
        encodedOutputsInv.clear();

        this.broadcastChanges();
        this.getAndUpdateOutput();
    }

    public EncodingMode getMode() {
        return this.mode;
    }

    public void setMode(EncodingMode mode) {
        if (this.mode != mode && mode == EncodingMode.STONECUTTING) {
            updateStonecuttingRecipes();
        }

        if (isClientSide()) {
            sendClientAction(ACTION_SET_MODE, mode);
        } else {
            this.mode = mode;
        }
    }

    public boolean isSubstitute() {
        return this.substitute;
    }

    public void setSubstitute(boolean substitute) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_SUBSTITUTION, substitute);
        } else {
            this.substitute = substitute;
        }
    }

    public boolean isSubstituteFluids() {
        return this.substituteFluids;
    }

    public void setSubstituteFluids(boolean substituteFluids) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_FLUID_SUBSTITUTION, substituteFluids);
        } else {
            this.substituteFluids = substituteFluids;
        }
    }

    public @Nullable ResourceLocation getStonecuttingRecipeId() {
        return stonecuttingRecipeId;
    }

    public void setStonecuttingRecipeId(ResourceLocation id) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_STONECUTTING_RECIPE_ID, id);
        } else {
            this.encodingLogic.setStonecuttingRecipeId(id);
        }
    }

    @Override
    protected int transferStackToMenu(ItemStack input) {
        int initialCount = input.getCount();

        // try refilling the blank pattern slot
        if (blankPatternSlot.mayPlace(input)) {
            input = blankPatternSlot.safeInsert(input);
            if (input.isEmpty()) {
                return initialCount;
            }
        }

        // try refilling the encoded pattern slot
        if (encodedPatternSlot.mayPlace(input)) {
            input = encodedPatternSlot.safeInsert(input);
            if (input.isEmpty()) {
                return initialCount;
            }
        }

        int transferred = initialCount - input.getCount();
        return transferred + super.transferStackToMenu(input);
    }

    @Contract("null -> false")
    public boolean canModifyAmountForSlot(@Nullable Slot slot) {
        return isProcessingPatternSlot(slot) && slot.hasItem();
    }

    @Contract("null -> false")
    public boolean isProcessingPatternSlot(@Nullable Slot slot) {
        if (slot == null || mode != EncodingMode.PROCESSING) {
            return false;
        }

        for (var processingOutputSlot : processingOutputSlots) {
            if (processingOutputSlot == slot) {
                return true;
            }
        }

        for (var craftingSlot : processingInputSlots) {
            if (craftingSlot == slot) {
                return true;
            }
        }
        return false;
    }

    public FakeSlot[] getCraftingGridSlots() {
        return craftingGridSlots;
    }

    public FakeSlot[] getProcessingInputSlots() {
        return processingInputSlots;
    }

    public FakeSlot[] getProcessingOutputSlots() {
        return processingOutputSlots;
    }

    public FakeSlot getSmithingTableTemplateSlot() {
        return smithingTableTemplateSlot;
    }

    public FakeSlot getSmithingTableBaseSlot() {
        return smithingTableBaseSlot;
    }

    public FakeSlot getSmithingTableAdditionSlot() {
        return smithingTableAdditionSlot;
    }

    /**
     * Cycles the defined processing outputs around in case recipe transfer didn't put what the player considers the
     * primary output into the right slot.
     */
    public void cycleProcessingOutput() {
        if (isClientSide()) {
            sendClientAction(ACTION_CYCLE_PROCESSING_OUTPUT);
        } else {
            if (mode != EncodingMode.PROCESSING) {
                return;
            }

            var newOutputs = new ItemStack[getProcessingOutputSlots().length];
            for (int i = 0; i < processingOutputSlots.length; i++) {
                newOutputs[i] = ItemStack.EMPTY;
                if (!processingOutputSlots[i].getItem().isEmpty()) {
                    // Search for the next, skipping empty slots
                    for (int j = 1; j < processingOutputSlots.length; j++) {
                        var nextItem = processingOutputSlots[(i + j) % processingOutputSlots.length].getItem();
                        if (!nextItem.isEmpty()) {
                            newOutputs[i] = nextItem;
                            break;
                        }
                    }
                }
            }

            for (int i = 0; i < newOutputs.length; i++) {
                processingOutputSlots[i].set(newOutputs[i]);
            }
        }
    }

    // Can cycle if there is more than 1 processing output encoded
    public boolean canCycleProcessingOutputs() {
        return mode == EncodingMode.PROCESSING
                && Arrays.stream(processingOutputSlots).filter(s -> !s.getItem().isEmpty()).count() > 1;
    }

    public List<RecipeHolder<StonecutterRecipe>> getStonecuttingRecipes() {
        return stonecuttingRecipes;
    }

}
