package appeng.mixins;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import appeng.hooks.StructureRotationHook;
import appeng.hooks.VisualStateSaving;

/**
 * This Mixin allows us to save additional data in block entity NBT when we're saved as part of a structure file. We
 * need this to support saving and restoring client-side state if the structure is used to set up Create Ponders.
 */
@Mixin(StructureTemplate.class)
public class StructureTemplateMixin {
    /**
     * Rotate and mirror directions that AE2 stores in block entity NBT.
     */
    @Inject(method = "processBlockInfos(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructurePlaceSettings;Ljava/util/List;Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructureTemplate;)Ljava/util/List;", at = @At("RETURN"), cancellable = true)
    private static void rotateBlockEntityData(ServerLevelAccessor level, BlockPos offset, BlockPos pos,
            StructurePlaceSettings settings, List<StructureTemplate.StructureBlockInfo> blockInfos,
            StructureTemplate template, CallbackInfoReturnable<List<StructureTemplate.StructureBlockInfo>> cir) {
        cir.setReturnValue(StructureRotationHook.transform(cir.getReturnValue(), settings.getMirror(),
                settings.getRotation()));
    }

    @Inject(method = "fillFromWorld", at = @At("HEAD"))
    public void enableClientSideStateSaving(CallbackInfo ci) {
        VisualStateSaving.setEnabled(true);
    }

    @Inject(method = "fillFromWorld", at = @At("TAIL"))
    public void disableClientSideStateSaving(CallbackInfo ci) {
        VisualStateSaving.setEnabled(false);
    }
}
