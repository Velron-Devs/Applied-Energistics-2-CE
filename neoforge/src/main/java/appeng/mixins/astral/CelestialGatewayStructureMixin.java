package appeng.mixins.astral;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.structure.PatternCelestialGateway;
import hellfirepvp.observerlib.api.block.SimpleMatchableBlock;
import hellfirepvp.observerlib.api.util.StructureBlockArray;

import appeng.block.astral.MECelestialGatewayBlock;

@Mixin(value = PatternCelestialGateway.class, remap = false)
@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public abstract class CelestialGatewayStructureMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void appliedas$acceptMEGateway(CallbackInfo ci) {
        ((StructureBlockArray) (Object) this).addBlock(new SimpleMatchableBlock(BlocksAS.CELESTIAL_GATEWAY.get()) {
            @Override
            public boolean matches(@Nullable BlockGetter reader, BlockPos pos, BlockState state) {
                return state.getBlock() instanceof MECelestialGatewayBlock || super.matches(reader, pos, state);
            }
        }, BlockPos.ZERO);
    }
}
