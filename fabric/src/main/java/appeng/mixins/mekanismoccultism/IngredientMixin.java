package appeng.mixins.mekanismoccultism;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import appeng.integration.modules.mekanism.occultism.AttachedData;

/**
 * See {@link AttachedData}.
 */
@Mixin(value = Ingredient.class, priority = 500)
public abstract class IngredientMixin {
    @Shadow
    @Final
    private Ingredient.Value[] values;

    @Shadow
    public abstract ItemStack[] getItems();

    public Ingredient.Value[] getValues() {
        return values;
    }

    public boolean hasNoItems() {
        return getItems().length == 0;
    }
}
