package appeng.integration.modules.occultism;

import java.util.ArrayList;
import java.util.List;

import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.common.blockentity.DimensionalMineshaftBlockEntity;
import com.klikli_dev.occultism.common.entity.spirit.SpiritEntity;
import com.klikli_dev.occultism.config.OccultismServerConfig.SpiritJobSettings;
import com.klikli_dev.occultism.crafting.recipe.CrushingRecipe;
import com.klikli_dev.occultism.crafting.recipe.CrystallizeRecipe;
import com.klikli_dev.occultism.crafting.recipe.SpiritTradeRecipe;
import com.klikli_dev.occultism.registry.OccultismRecipes;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.machine.SpiritSettings;

/**
 * What of Occultism has types of the loader in it, or of its replacement in the Fabric port. Both loaders have the same
 * code here, but it does not compile in common/. Only load this class if the integration is active.
 */
public final class OccultismHooks {
    private OccultismHooks() {
    }

    // Spirits

    public static int getSkin(Entity spirit) {
        return spirit.getEntityData().get(SpiritEntity.SKIN);
    }

    public static void setSkin(Entity spirit, int skin) {
        spirit.getEntityData().set(SpiritEntity.SKIN, skin);
    }

    /**
     * The id of its job, or an empty text.
     */
    public static String getJob(Entity spirit) {
        return ((SpiritEntity) spirit).getJobID();
    }

    public static void setJob(Entity spirit, String job) {
        ((SpiritEntity) spirit).setJobID(job);
    }

    /**
     * Takes everything that it carries.
     */
    public static List<ItemStack> takeItems(Entity entity) {
        var spirit = (SpiritEntity) entity;
        var items = new ArrayList<ItemStack>();
        var inventory = spirit.getInventory();
        for (var slot = 0; slot < inventory.getSlots(); slot++) {
            items.add(inventory.getStackInSlot(slot).copy());
            inventory.setStackInSlot(slot, ItemStack.EMPTY);
        }
        // Usually the same as the inventory, and empty by now
        items.add(spirit.getMainHandItem().copy());
        spirit.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        items.removeIf(ItemStack::isEmpty);
        return items;
    }

    // The config

    private static SpiritSettings convert(SpiritJobSettings.TierSpiritSettings settings) {
        return new SpiritSettings(settings.tier.get(), settings.timeMultiplier.get(), settings.outputMultiplier.get(),
                settings.operationCount.get());
    }

    private static SpiritSettings convert(SpiritJobSettings.SimpleWorkerSpiritSettings settings) {
        return new SpiritSettings(1, settings.timeMultiplier.get(), 1, settings.operationCount.get());
    }

    public static SpiritSettings getCrusherSettings(ChamberTier tier) {
        var jobs = Occultism.SERVER_CONFIG.spiritJobs;
        return convert(switch (tier) {
            case EMPTY, FOLIOT -> jobs.crusherFoliot;
            case DJINNI -> jobs.crusherDjinni;
            case AFRIT -> jobs.crusherAfrit;
            case MARID -> jobs.crusherMarid;
        });
    }

    public static SpiritSettings getCrystallizerSettings(ChamberTier tier) {
        var jobs = Occultism.SERVER_CONFIG.spiritJobs;
        return convert(switch (tier) {
            case EMPTY, FOLIOT -> jobs.crystallizerFoliot;
            case DJINNI -> jobs.crystallizerDjinni;
            case AFRIT -> jobs.crystallizerAfrit;
            case MARID -> jobs.crystallizerMarid;
        });
    }

    public static SpiritSettings getSmelterSettings(ChamberTier tier) {
        var jobs = Occultism.SERVER_CONFIG.spiritJobs;
        return convert(switch (tier) {
            case EMPTY, FOLIOT -> jobs.smelterFoliot;
            case DJINNI -> jobs.smelterDjinni;
            case AFRIT -> jobs.smelterAfrit;
            case MARID -> jobs.smelterMarid;
        });
    }

    /**
     * Traders of other mods or data packs count as the one for gems.
     */
    public static SpiritSettings getTraderSettings(String job) {
        var jobs = Occultism.SERVER_CONFIG.spiritJobs;
        var settings = job.endsWith("trader_otherstone") ? jobs.traderOtherstone
                : job.endsWith("trader_otherrock") ? jobs.traderOtherrock
                        : job.contains("sapling") ? jobs.traderSapling : jobs.traderGem;
        return new SpiritSettings(1, settings.operationTimer.get(), 1, settings.operationCount.get());
    }

    // Recipes

    public static RecipeType<CrushingRecipe> getCrushingType() {
        return OccultismRecipes.CRUSHING_TYPE.get();
    }

    public static RecipeType<CrystallizeRecipe> getCrystallizeType() {
        return OccultismRecipes.CRYSTALLIZE_TYPE.get();
    }

    public static RecipeType<SpiritTradeRecipe> getTradeType() {
        return OccultismRecipes.SPIRIT_TRADE_TYPE.get();
    }

    // The Dimensional Mineshaft

    public static boolean isMineshaft(BlockEntity blockEntity) {
        return blockEntity instanceof DimensionalMineshaftBlockEntity;
    }

    public static ItemStack getLamp(BlockEntity mineshaft) {
        return ((DimensionalMineshaftBlockEntity) mineshaft).inputHandler.getStackInSlot(0);
    }

    public static ItemStack takeLamp(BlockEntity mineshaft) {
        return ((DimensionalMineshaftBlockEntity) mineshaft).inputHandler.extractItem(0, 64, false);
    }

    /**
     * @return What was not accepted.
     */
    public static ItemStack insertLamp(BlockEntity mineshaft, ItemStack lamp) {
        return ((DimensionalMineshaftBlockEntity) mineshaft).inputHandler.insertItem(0, lamp, false);
    }
}
