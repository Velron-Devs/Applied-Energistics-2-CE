package appeng.mixins.astral;

import java.util.List;

import com.llamalad7.mixinextras.sugar.Local;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.item.ItemStack;

import appeng.api.behaviors.PickupSink;
import appeng.api.behaviors.PickupStrategy;
import appeng.api.networking.energy.IEnergySource;
import appeng.parts.astral.NonEmptyItemPickupStrategy;
import appeng.parts.automation.ItemPickupStrategy;

@Mixin(value = ItemPickupStrategy.class, remap = false)
public abstract class NonEmptyItemPickupMixin {
    @SuppressWarnings("UnstableApiUsage")
    @Inject(method = "tryPickup", at = @At(value = "INVOKE", target = "Lappeng/parts/automation/ItemPickupStrategy;calculateEnergyUsage(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Ljava/util/List;)F"), cancellable = true)
    private void appliedas$skipEmptyDrops(IEnergySource energySource, PickupSink sink,
            CallbackInfoReturnable<PickupStrategy.Result> cir, @Local(name = "items") List<ItemStack> items) {
        // Inspect the actual loot roll used by AE2, including its tool and enchantments.
        // Do not roll loot again, consume power, or destroy the block when it has no output.
        // After transformation, this is ItemPickupStrategy and may be our subclass.
        // noinspection ConstantValue
        if ((Object) this instanceof NonEmptyItemPickupStrategy && items.stream().allMatch(ItemStack::isEmpty)) {
            cir.setReturnValue(PickupStrategy.Result.CANT_PICKUP);
        }
    }
}
