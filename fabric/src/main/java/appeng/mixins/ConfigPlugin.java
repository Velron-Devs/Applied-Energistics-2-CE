package appeng.mixins;

import java.util.List;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import net.fabricmc.loader.api.FabricLoader;

import appeng.integration.modules.mekanism.occultism.RepeatedMixinRemover;

/**
 * Disables the mixins for other mods if those are not loaded.
 */
public class ConfigPlugin implements IMixinConfigPlugin {
    @Override
    public void onLoad(String mixinPackage) {
        if (isMekanismWithOccultism()) {
            RepeatedMixinRemover.register();
        }
    }

    private static boolean isMekanismWithOccultism() {
        var instance = FabricLoader.getInstance();
        return instance.isModLoaded("mekanism_fabric") && instance.isModLoaded("occultism");
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if ("appeng.mixins.PonderWorldMixin".equals(mixinClassName)) {
            var instance = FabricLoader.getInstance();
            return instance.isModLoaded("create");
        }
        if (mixinClassName.startsWith("appeng.mixins.mekanismoccultism.")) {
            return isMekanismWithOccultism();
        }
        if (mixinClassName.startsWith("appeng.mixins.occultism.")) {
            return FabricLoader.getInstance().isModLoaded("occultism");
        }
        if (mixinClassName.startsWith("appeng.mixins.mysticalagriculture.")) {
            return FabricLoader.getInstance().isModLoaded("mysticalagriculture");
        }
        if (mixinClassName.startsWith("appeng.mixins.oritech.")) {
            return FabricLoader.getInstance().isModLoaded("oritech");
        }
        if (mixinClassName.startsWith("appeng.mixins.functionalstorage.")) {
            return FabricLoader.getInstance().isModLoaded("functionalstorage");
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
}
