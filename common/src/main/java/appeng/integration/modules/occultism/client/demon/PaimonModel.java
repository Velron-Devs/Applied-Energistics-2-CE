package appeng.integration.modules.occultism.client.demon;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import appeng.integration.modules.occultism.conclave.Demon;

public final class PaimonModel extends DemonModel {
    private static final int HERALDS = 3;
    private final ModelPart neck;
    private final ModelPart camelHead;
    private final ModelPart rider;
    private final ModelPart riderHead;
    private final ModelPart armRight;
    private final ModelPart mantle;
    private final ModelPart host;
    private final ModelPart[] heralds = new ModelPart[3];
    private final ModelPart[] legs;

    public PaimonModel(ModelPart baked) {
        super(baked, Demon.PAIMON);
        this.neck = this.part("neck");
        this.camelHead = this.part("camel_head");
        this.rider = this.part("rider");
        this.riderHead = this.part("rider_head");
        this.armRight = this.part("arm_right");
        this.mantle = this.part("mantle");
        this.host = this.part("host");

        for (int i = 0; i < 3; i++) {
            this.heralds[i] = this.part("herald_" + (i + 1));
        }

        this.legs = new ModelPart[] { this.part("leg_front_left"), this.part("leg_back_right"),
                this.part("leg_front_right"), this.part("leg_back_left") };
    }

    @Override
    protected void animate(float time, float headYaw) {
        float roar = call(time);
        float step = Mth.sin(time * 0.15F) * 0.14F;
        this.legs[0].xRot += step;
        this.legs[1].xRot += step;
        this.legs[2].xRot -= step;
        this.legs[3].xRot -= step;
        this.neck.xRot = this.neck.xRot + (Mth.sin(time * 0.08F) * 0.06F - 0.55F * roar);
        this.camelHead.xRot = this.camelHead.xRot + (-Mth.sin(time * 0.08F) * 0.04F + 0.35F * roar);
        this.camelHead.zRot = this.camelHead.zRot + twitch(time, 3);
        this.rider.zRot = this.rider.zRot + Mth.sin(time * 0.05F) * 0.04F;
        this.riderHead.yRot = this.riderHead.yRot + (headYaw + Mth.sin(time * 0.03F) * 0.08F);
        this.riderHead.xRot -= 0.25F * roar;
        this.riderHead.zRot = this.riderHead.zRot + twitch(time, 1);
        this.armRight.xRot = this.armRight.xRot + (Mth.sin(time * 0.1F) * 0.08F - 0.35F * roar);
        this.mantle.xRot = this.mantle.xRot + Mth.sin(time * 0.07F) * 0.06F;
        this.host.yRot = time * 0.03F;

        for (int i = 0; i < 3; i++) {
            this.heralds[i].y = this.heralds[i].y + Mth.sin(time * 0.09F + i * 2.1F) * 1.5F;
            this.heralds[i].xRot -= 0.5F * roar;
        }
    }
}
