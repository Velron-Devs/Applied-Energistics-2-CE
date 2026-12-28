package appeng.mixins.protection;

import appeng.helpers.protection.ProtectionService;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.*;
import org.spongepowered.asm.mixin.*;

@Mixin(ServerPlayerGameMode.class)
public abstract class ProtectionPlayerBreakMixin {
    @Shadow @Final protected ServerPlayer player;
    @WrapMethod(method = "destroyBlock")
    private boolean ae2$breakScope(BlockPos pos, Operation<Boolean> original) {
        return ProtectionService.breakingScope(player, pos, () -> original.call(pos));
    }
}
