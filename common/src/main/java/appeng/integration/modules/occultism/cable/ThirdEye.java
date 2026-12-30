package appeng.integration.modules.occultism.cable;

import com.klikli_dev.occultism.common.item.armor.OtherworldGogglesItem;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

import appeng.integration.modules.occultism.infusion.RitualInfusions;

/**
 * Lets one see the Otherworld: an effect, or the goggles.
 */
public final class ThirdEye {
    private ThirdEye() {
    }

    public static boolean isOpen(@Nullable Entity entity) {
        return entity instanceof LivingEntity living && (RitualInfusions.hasThirdEye(living)
                || living.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof OtherworldGogglesItem);
    }
}
