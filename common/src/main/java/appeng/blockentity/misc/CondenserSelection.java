package appeng.blockentity.misc;

import java.util.ArrayList;
import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

import appeng.api.config.CondenserOutput;
import appeng.api.config.Settings;
import appeng.api.ids.AEComponents;
import appeng.api.util.IConfigManager;
import appeng.recipes.condenser.CondenserRecipe;
import appeng.recipes.condenser.CondenserRecipes;

/**
 * What a condenser produces. Trash, matter balls and singularities are still stored in
 * {@link Settings#CONDENSER_OUTPUT}, so other mods and older worlds keep working. While another recipe is selected,
 * that setting says trash.
 */
public final class CondenserSelection {
    private static final String NBT_CUSTOM_RECIPE = "customRecipe";

    private final Supplier<Level> level;
    private final Runnable changeListener;
    private final IConfigManager configManager;

    @Nullable
    private ResourceLocation customRecipe;

    public CondenserSelection(Supplier<Level> level, Runnable changeListener) {
        this.level = level;
        this.changeListener = changeListener;
        this.configManager = IConfigManager.builder(this::onSettingChanged)
                .registerSetting(Settings.CONDENSER_OUTPUT, CondenserOutput.TRASH)
                .build();
    }

    private void onSettingChanged() {
        if (configManager.getSetting(Settings.CONDENSER_OUTPUT) != CondenserOutput.TRASH) {
            customRecipe = null;
        }
        changeListener.run();
    }

    public IConfigManager getConfigManager() {
        return configManager;
    }

    /**
     * @return The id of the selected recipe, or null for trash.
     */
    @Nullable
    public ResourceLocation getId() {
        return switch (configManager.getSetting(Settings.CONDENSER_OUTPUT)) {
            case MATTER_BALLS -> CondenserRecipes.MATTER_BALL;
            case SINGULARITY -> CondenserRecipes.SINGULARITY;
            case TRASH -> customRecipe;
        };
    }

    /**
     * @return The selected recipe, or null for trash and if the recipe does not exist anymore.
     */
    @Nullable
    public CondenserRecipe getRecipe() {
        return CondenserRecipes.get(level.get(), getId());
    }

    /**
     * @return Whether a recipe is selected that was removed from the data packs since.
     */
    public boolean isMissing() {
        return getId() != null && getRecipe() == null;
    }

    /**
     * @param id Null for trash.
     */
    public void select(@Nullable ResourceLocation id) {
        var setting = CondenserOutput.TRASH;
        if (CondenserRecipes.MATTER_BALL.equals(id)) {
            setting = CondenserOutput.MATTER_BALLS;
        } else if (CondenserRecipes.SINGULARITY.equals(id)) {
            setting = CondenserOutput.SINGULARITY;
        }
        customRecipe = setting == CondenserOutput.TRASH ? id : null;
        configManager.putSetting(Settings.CONDENSER_OUTPUT, setting);
        // The setting stays the same between trash and other recipes
        changeListener.run();
    }

    /**
     * Selects the next or the previous recipe. Trash comes first.
     */
    public void cycle(boolean backwards) {
        if (level.get() == null) {
            return;
        }
        var ids = new ArrayList<ResourceLocation>();
        ids.add(null);
        for (var holder : CondenserRecipes.list(level.get().getRecipeManager())) {
            ids.add(holder.id());
        }
        var index = Math.max(0, ids.indexOf(getId()));
        select(ids.get(Math.floorMod(index + (backwards ? -1 : 1), ids.size())));
    }

    public void writeToNBT(CompoundTag data, HolderLookup.Provider registries) {
        configManager.writeToNBT(data, registries);
        if (customRecipe != null) {
            data.putString(NBT_CUSTOM_RECIPE, customRecipe.toString());
        }
    }

    public void readFromNBT(CompoundTag data, HolderLookup.Provider registries) {
        configManager.readFromNBT(data, registries);
        customRecipe = data.contains(NBT_CUSTOM_RECIPE)
                ? ResourceLocation.tryParse(data.getString(NBT_CUSTOM_RECIPE))
                : null;
    }

    /**
     * Adds what the setting on a memory card can't say.
     */
    public void exportSettings(DataComponentMap.Builder builder) {
        if (customRecipe != null) {
            builder.set(AEComponents.EXPORTED_CONDENSER_RECIPE, customRecipe);
        }
    }

    /**
     * Has to be called after the settings were imported.
     */
    public void importSettings(DataComponentMap input) {
        var settings = input.get(AEComponents.EXPORTED_SETTINGS);
        if (settings != null && settings.containsKey(Settings.CONDENSER_OUTPUT.getName())
                && configManager.getSetting(Settings.CONDENSER_OUTPUT) == CondenserOutput.TRASH) {
            select(input.get(AEComponents.EXPORTED_CONDENSER_RECIPE));
        }
    }
}
