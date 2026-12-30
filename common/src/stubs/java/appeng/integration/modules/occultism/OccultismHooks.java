package appeng.integration.modules.occultism;

import java.util.List;

import com.klikli_dev.occultism.crafting.recipe.CrushingRecipe;
import com.klikli_dev.occultism.crafting.recipe.CrystallizeRecipe;
import com.klikli_dev.occultism.crafting.recipe.SpiritTradeRecipe;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.machine.SpiritSettings;

public final class OccultismHooks {
    public static int getSkin(Entity spirit) {
        throw new AssertionError();
    }

    public static void setSkin(Entity spirit, int skin) {
        throw new AssertionError();
    }

    public static String getJob(Entity spirit) {
        throw new AssertionError();
    }

    public static void setJob(Entity spirit, String job) {
        throw new AssertionError();
    }

    public static List<ItemStack> takeItems(Entity entity) {
        throw new AssertionError();
    }

    public static SpiritSettings getCrusherSettings(ChamberTier tier) {
        throw new AssertionError();
    }

    public static SpiritSettings getCrystallizerSettings(ChamberTier tier) {
        throw new AssertionError();
    }

    public static SpiritSettings getSmelterSettings(ChamberTier tier) {
        throw new AssertionError();
    }

    public static SpiritSettings getTraderSettings(String job) {
        throw new AssertionError();
    }

    public static RecipeType<CrushingRecipe> getCrushingType() {
        throw new AssertionError();
    }

    public static RecipeType<CrystallizeRecipe> getCrystallizeType() {
        throw new AssertionError();
    }

    public static RecipeType<SpiritTradeRecipe> getTradeType() {
        throw new AssertionError();
    }

    public static boolean isMineshaft(BlockEntity blockEntity) {
        throw new AssertionError();
    }

    public static ItemStack getLamp(BlockEntity mineshaft) {
        throw new AssertionError();
    }

    public static ItemStack takeLamp(BlockEntity mineshaft) {
        throw new AssertionError();
    }

    public static ItemStack insertLamp(BlockEntity mineshaft, ItemStack lamp) {
        throw new AssertionError();
    }
}
