package appeng.integration.modules.occultism.infusion;

import java.util.List;

import com.klikli_dev.occultism.common.blockentity.GoldenSacrificialBowlBlockEntity;
import com.klikli_dev.occultism.common.ritual.Ritual;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

import appeng.core.AppEng;

/**
 * Gives back the item of the golden bowl with the infusion that the result of the recipe has.
 */
public class InfusionRitual extends Ritual {
    public static final ResourceLocation ID = AppEng.makeId("infuse");

    public InfusionRitual(RitualRecipe recipe) {
        super(recipe);
    }

    @Nullable
    private RitualInfusion getInfusion(Level level) {
        return RitualInfusion.get(recipe.getResultItem(level.registryAccess()));
    }

    // Its messages are the same for every infusion
    @Override
    public String getRitualID(ServerPlayer player) {
        return "ae2.infuse";
    }

    @Override
    public boolean isValid(Level level, BlockPos pos, GoldenSacrificialBowlBlockEntity bowl, Player player,
            ItemStack activationItem, List<Ingredient> remainingIngredients) {
        return getInfusion(level) != null && RitualInfusion.get(activationItem) == null
                && super.isValid(level, pos, bowl, player, activationItem, remainingIngredients);
    }

    @Override
    public void finish(Level level, BlockPos pos, GoldenSacrificialBowlBlockEntity bowl, ServerPlayer player,
            ItemStack activationItem) {
        super.finish(level, pos, bowl, player, activationItem);
        var infusion = getInfusion(level);
        if (infusion == null) {
            return;
        }
        var result = infusion.applyTo(activationItem);
        activationItem.shrink(1);
        ((ServerLevel) level).sendParticles(ParticleTypes.SOUL_FIRE_FLAME, pos.getX() + 0.5, pos.getY() + 0.5,
                pos.getZ() + 0.5, 20, 0.3, 0.3, 0.3, 0.02);
        dropResult(level, pos, bowl, player, result, true);
    }
}
