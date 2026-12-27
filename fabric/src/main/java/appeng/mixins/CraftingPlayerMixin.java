package appeng.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import appeng.hooks.CraftingPlayer;

/**
 * Tells recipes who is crafting in a vanilla grid, as NeoForge's patch of this method.
 */
@Mixin(ResultSlot.class)
public class CraftingPlayerMixin {
    @WrapOperation(method = "onTake", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/crafting/RecipeManager;getRemainingItemsFor(Lnet/minecraft/world/item/crafting/RecipeType;Lnet/minecraft/world/item/crafting/RecipeInput;Lnet/minecraft/world/level/Level;)Lnet/minecraft/core/NonNullList;"))
    private NonNullList<ItemStack> ae2$setCraftingPlayer(RecipeManager recipes, RecipeType<?> type, RecipeInput input,
            Level level, Operation<NonNullList<ItemStack>> original, Player player, ItemStack taken) {
        CraftingPlayer.set(player);
        try {
            return original.call(recipes, type, input, level);
        } finally {
            CraftingPlayer.set(null);
        }
    }
}
