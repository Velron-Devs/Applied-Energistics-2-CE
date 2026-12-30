package appeng.mixins.functionalstorage;

import com.koudesuk.functionalstorage.inventory.CompactingInventoryHandler;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.fabric.api.transfer.v1.transaction.base.SnapshotParticipant;

/**
 * A compacting drawer of the Fabric port forgets its item as soon as all of it is taken out, and does not get it back
 * if that was only simulated: what it holds is then lost. A storage bus simulates that all the time. So it only forgets
 * its item here once taking it out is final.
 */
@Mixin(value = CompactingInventoryHandler.class, remap = false)
public abstract class CompactingInventoryHandlerMixin extends SnapshotParticipant<Integer> {
    @Shadow
    public abstract int getAmount();

    @Shadow
    public abstract void reset();

    @Inject(method = "reset", at = @At("HEAD"), cancellable = true)
    private void ae2$waitForCommit(CallbackInfo ci) {
        if (Transaction.getLifecycle() == Transaction.Lifecycle.OPEN) {
            ci.cancel();
        }
    }

    @Override
    protected void onFinalCommit() {
        if (getAmount() == 0) {
            reset();
        }
    }
}
