package appeng.integration.modules.mekanism.occultism;

import java.util.Collection;

import com.llamalad7.mixinextras.utils.MixinInternals;

import org.objectweb.asm.tree.ClassNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.ext.IExtension;
import org.spongepowered.asm.mixin.transformer.ext.ITargetClassContext;

/**
 * Mekanism Fabricated and Occultism for Fabric both redirect the call that reads a block entity sent by the server, and
 * only one can: the game closes. That of Mekanism calls {@code onDataPacket}, which the block entities of Occultism
 * have for this same purpose, so the one of Occultism is not needed with it.
 * <p>
 * Loaded before the game: it must not mention its classes.
 */
public final class RepeatedMixinRemover implements IExtension {
    private static final Logger LOG = LoggerFactory.getLogger("ae2/mekanism-occultism");
    private static final String MIXIN = "com.klikli_dev.occultism.fabric.mixin.client.ClientPacketListenerMixin";

    private RepeatedMixinRemover() {
    }

    public static void register() {
        try {
            MixinInternals.registerExtension(new RepeatedMixinRemover());
        } catch (Throwable e) {
            LOG.error("Mekanism Fabricated and Occultism will probably crash each other", e);
        }
    }

    @Override
    public boolean checkActive(MixinEnvironment environment) {
        return true;
    }

    @Override
    public void preApply(ITargetClassContext context) {
        if (!context.getClassInfo().getName().endsWith("/ClientPacketListener")
                && !context.getClassInfo().getName().endsWith("/class_634")) {
            return;
        }
        try {
            // There is no public way to take a mixin of another mod out
            var field = context.getClass().getDeclaredField("mixins");
            field.setAccessible(true);
            if (((Collection<?>) field.get(context))
                    .removeIf(mixin -> MIXIN.equals(((IMixinInfo) mixin).getClassName()))) {
                LOG.info("Left out {}, which Mekanism Fabricated already does", MIXIN);
            }
        } catch (ReflectiveOperationException | RuntimeException e) {
            LOG.error("Mekanism Fabricated and Occultism will probably crash each other", e);
        }
    }

    @Override
    public void postApply(ITargetClassContext context) {
    }

    @Override
    public void export(MixinEnvironment env, String name, boolean force, ClassNode classNode) {
    }
}
