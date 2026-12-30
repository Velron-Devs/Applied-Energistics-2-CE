package appeng.mixins;

import java.util.List;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.LoadingModList;
import net.neoforged.fml.loading.moddiscovery.ModInfo;

/**
 * Disables the mixins for other mods that aren't loaded.
 */
public class ConfigPlugin implements IMixinConfigPlugin {
    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if ("appeng.mixins.PonderWorldMixin".equals(mixinClassName)
                || mixinClassName.startsWith("appeng.mixins.schematicannon.")) {
            return isModLoaded("create");
        }
        if ("appeng.mixins.ManaPoolBlockEntityMixin".equals(mixinClassName)) {
            return isModLoaded("botania");
        }
        if (mixinClassName.startsWith("appeng.mixins.arsnouveau.")) {
            return isModLoaded("ars_nouveau");
        }
        if (mixinClassName.startsWith("appeng.mixins.industrialforegoingsouls.")) {
            return isModLoaded("industrialforegoingsouls");
        }
        if (mixinClassName.startsWith("appeng.mixins.occultism.")) {
            return isModLoaded("occultism");
        }
        if (mixinClassName.startsWith("appeng.mixins.astral.")) {
            return isModLoaded("astralsorcery") && !isModLoaded("appliedas");
        }
        if (mixinClassName.startsWith("appeng.mixins.oritech.")) {
            return isModLoaded("oritech");
        }
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    private static boolean isModLoaded(String modId) {
        if (ModList.get() == null) {
            return LoadingModList.get().getMods().stream().map(ModInfo::getModId).anyMatch(modId::equals);
        }
        return ModList.get().isLoaded(modId);
    }
}
