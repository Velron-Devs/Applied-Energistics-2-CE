package appeng.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.wireless.WirelessFeatures;

/**
 * Restocks food and other items that are used up after a while, as NeoForge's LivingEntityUseItemEvent.Finish.
 */
@Mixin(LivingEntity.class)
public class WirelessRestockUseMixin {
    @WrapOperation(method = "completeUsingItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack ae2$restockFinishedItem(ItemStack stack, Level level, LivingEntity entity,
            Operation<ItemStack> original) {
        if (!(entity instanceof ServerPlayer player)) {
            return original.call(stack, level, entity);
        }
        var before = stack.copy();
        return WirelessFeatures.onUseItemFinished(player, before, original.call(stack, level, entity));
    }
}
