package appeng.mixins;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import appeng.hooks.StructureRotationHook;

/**
 * Rotates and mirrors the directions that AE2 stores in block entity NBT when a structure is placed. NeoForge adds the
 * template as a parameter of the method, so Fabric has its own version of this.
 */
@Mixin(StructureTemplate.class)
public class StructureRotationMixin {
    @Inject(method = "processBlockInfos(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructurePlaceSettings;Ljava/util/List;Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructureTemplate;)Ljava/util/List;", at = @At("RETURN"), cancellable = true)
    private static void ae2$rotateBlockEntityData(ServerLevelAccessor level, BlockPos offset, BlockPos pos,
            StructurePlaceSettings settings, List<StructureTemplate.StructureBlockInfo> blockInfos,
            StructureTemplate template, CallbackInfoReturnable<List<StructureTemplate.StructureBlockInfo>> cir) {
        cir.setReturnValue(StructureRotationHook.transform(cir.getReturnValue(), settings.getMirror(),
                settings.getRotation()));
    }
}
