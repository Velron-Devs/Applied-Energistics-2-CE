package appeng.entity;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Level;

import appeng.core.definitions.AEEntities;

public final class TinyTNTPrimedEntity extends PrimedTnt {
    public TinyTNTPrimedEntity(EntityType<? extends TinyTNTPrimedEntity> type, Level level) {
        super(type, level);
    }

    public TinyTNTPrimedEntity(Level level, double x, double y, double z, @Nullable LivingEntity igniter) {
        super(AEEntities.TINY_TNT_PRIMED.get(), level);
    }

    @Nullable
    public LivingEntity getOwner() {
        throw new AssertionError();
    }

}
