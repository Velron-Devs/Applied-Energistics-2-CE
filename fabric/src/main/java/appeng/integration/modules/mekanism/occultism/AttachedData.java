package appeng.integration.modules.mekanism.occultism;

import com.klikli_dev.occultism.fabric.attachment.AttachmentType;
import com.klikli_dev.occultism.fabric.attachment.IAttachmentHolder;

/**
 * Mekanism Fabricated and Occultism for Fabric both give classes of Minecraft the methods that NeoForge adds to them,
 * as defaults of their own interfaces. With the same method from two interfaces, Java throws an
 * {@link IncompatibleClassChangeError} when it is called, and the game does not start. A method of the class itself
 * goes before both, so the mixins of {@code mixins.mekanismoccultism} add those, only if both mods are there.
 * <p>
 * Their priority is low: if one of the mods adds a method to the class one day, that one stays.
 * <p>
 * Here, the data that each mod attaches to entities and block entities. The type of the data says whose it is.
 */
public final class AttachedData {
    private AttachedData() {
    }

    public static Object get(Object holder, Object type) {
        return type instanceof AttachmentType<?> occultism
                ? ((IAttachmentHolder) holder).getData(occultism)
                : mekanism(holder).getData(mekanismType(type));
    }

    public static boolean has(Object holder, Object type) {
        return type instanceof AttachmentType<?> occultism
                ? ((IAttachmentHolder) holder).hasData(occultism)
                : mekanism(holder).hasData(mekanismType(type));
    }

    @SuppressWarnings("unchecked")
    public static Object set(Object holder, Object type, Object value) {
        return type instanceof AttachmentType<?> occultism
                ? ((IAttachmentHolder) holder).setData((AttachmentType<Object>) occultism, value)
                : mekanism(holder).setData(mekanismType(type), value);
    }

    private static mekanism.neoshim.neoforge.attachment.IAttachmentHolder mekanism(Object holder) {
        return (mekanism.neoshim.neoforge.attachment.IAttachmentHolder) holder;
    }

    @SuppressWarnings("unchecked")
    private static mekanism.neoshim.neoforge.attachment.AttachmentType<Object> mekanismType(Object type) {
        return (mekanism.neoshim.neoforge.attachment.AttachmentType<Object>) type;
    }
}
