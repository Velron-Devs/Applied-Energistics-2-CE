package appeng.api.integrations.occultism.soul;

import appeng.core.definitions.occult.Config;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;

public final class SoulCosts {
   private static final double DEFAULT_HEALTH = 20.0;

   private SoulCosts() {
   }

   public static double maxHealth(EntityType<?> type) {
      if (!DefaultAttributes.hasSupplier(type)) {
         return 20.0;
      }

      AttributeSupplier supplier = DefaultAttributes.getSupplier((EntityType<? extends LivingEntity>) type);
      return supplier.hasAttribute(Attributes.MAX_HEALTH) ? supplier.getBaseValue(Attributes.MAX_HEALTH) : 20.0;
   }

   public static double strike(EntityType<?> type) {
      return (Double)Config.RELIQUARY_POWER_PER_KILL.get() + (Double)Config.RELIQUARY_POWER_PER_HEALTH.get() * maxHealth(type);
   }

   public static double summon(EntityType<?> type) {
      return (Double)Config.SUMMONER_POWER_PER_SOUL.get() + (Double)Config.SUMMONER_POWER_PER_HEALTH.get() * maxHealth(type);
   }
}
