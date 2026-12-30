package appeng.integration.modules.occultism.client.demon;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import appeng.integration.modules.occultism.conclave.Demon;

public final class BelialModel extends DemonModel {
    private static final int FLAMES = 10;
    private final ModelPart chariot;
    private final ModelPart[] wheels;
    private final ModelPart[] flames = new ModelPart[10];
    private final ModelPart[] heads;
    private final ModelPart[] halos;
    private final ModelPart[] wingsLeft;
    private final ModelPart[] wingsRight;
    private final ModelPart[] upperWingsLeft;
    private final ModelPart[] upperWingsRight;

    public BelialModel(ModelPart baked) {
        super(baked, Demon.BELIAL);
        this.chariot = this.part("chariot");
        this.wheels = new ModelPart[] { this.part("wheel_left"), this.part("wheel_right") };

        for (int i = 0; i < 10; i++) {
            this.flames[i] = this.part("flame_" + (i + 1));
        }

        this.heads = new ModelPart[] { this.part("angel_left_head"), this.part("angel_right_head") };
        this.halos = new ModelPart[] { this.part("angel_left_halo"), this.part("angel_right_halo") };
        this.wingsLeft = new ModelPart[] { this.part("angel_left_wing_l"), this.part("angel_right_wing_l") };
        this.wingsRight = new ModelPart[] { this.part("angel_left_wing_r"), this.part("angel_right_wing_r") };
        this.upperWingsLeft = new ModelPart[] { this.part("angel_left_wing_l2"), this.part("angel_right_wing_l2") };
        this.upperWingsRight = new ModelPart[] { this.part("angel_left_wing_r2"), this.part("angel_right_wing_r2") };
    }

    @Override
    protected void animate(float time, float headYaw) {
        float surge = call(time);
        this.chariot.y = this.chariot.y + Mth.sin(time * 0.06F) * 1.2F;

        for (ModelPart wheel : this.wheels) {
            wheel.xRot = time * 0.15F;
        }

        for (int i = 0; i < 10; i++) {
            float flicker = 0.8F + 0.3F * Mth.sin(time * 0.5F + i * 1.7F) + 0.1F * Mth.sin(time * 1.3F + i);
            this.flames[i].yScale = flicker * (1.0F + 0.6F * surge);
            this.flames[i].xScale = this.flames[i].zScale = 1.05F - 0.1F * flicker;
        }

        for (int i = 0; i < this.halos.length; i++) {
            this.halos[i].yRot += time * (i == 0 ? 0.05F : -0.04F);
        }

        float flap = Mth.sin(time * 0.08F) * 0.12F + 0.35F * surge;
        float flutter = Mth.sin(time * 0.21F) * 0.15F;

        for (int i = 0; i < 2; i++) {
            this.wingsLeft[i].yRot += flap;
            this.wingsRight[i].yRot -= flap;
            this.upperWingsLeft[i].zRot -= flutter;
            this.upperWingsRight[i].zRot += flutter;
        }

        float tilt = Mth.sin(time * 0.02F) * 0.28F;

        for (int i = 0; i < this.heads.length; i++) {
            this.heads[i].yRot += headYaw;
            this.heads[i].zRot = this.heads[i].zRot + (tilt + twitch(time, 5 + i));
            this.heads[i].xRot -= 0.2F * surge;
        }
    }
}
