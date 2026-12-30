package appeng.integration.modules.occultism.client.demon;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import appeng.integration.modules.occultism.conclave.Demon;

public final class BuneModel extends DemonModel {
    private static final int STARE_PERIOD = 200;
    private static final int STARE_TICKS = 40;
    private final ModelPart[] necks = new ModelPart[] { this.part("neck_dog"), this.part("neck_man"),
            this.part("neck_griffin") };
    private final ModelPart[] heads = new ModelPart[] { this.part("head_dog"), this.part("head_man"),
            this.part("head_griffin") };
    private final ModelPart[] tail = new ModelPart[] { this.part("tail_1"), this.part("tail_2"), this.part("tail_3") };
    private final ModelPart wingLeft = this.part("wing_left");
    private final ModelPart wingRight = this.part("wing_right");
    private final ModelPart jawDog = this.part("jaw_dog");
    private final ModelPart jawGriffin = this.part("jaw_griffin");

    public BuneModel(ModelPart baked) {
        super(baked, Demon.BUNE);
    }

    @Override
    protected void animate(float time, float headYaw) {
        float rear = call(time);
        boolean stare = (time + 100.0F) % 200.0F < 40.0F;
        int raised = (int) (time / 20.0F) % 4;

        for (int i = 0; i < this.necks.length; i++) {
            float lift = !stare && raised == i ? 0.3F : 0.0F;
            float sway = stare ? 0.0F : Mth.sin(time * 0.07F + i * 2.1F) * 0.05F;
            this.necks[i].xRot += -lift - 0.4F * rear + sway;
            this.heads[i].xRot += lift * 0.6F + 0.25F * rear;
            this.heads[i].yRot = this.heads[i].yRot
                    + (stare ? headYaw : headYaw * 0.5F + Mth.sin(time * 0.05F + i * 1.9F) * 0.25F);
            this.heads[i].zRot = this.heads[i].zRot + twitch(time, 9 + i);
        }

        this.jawDog.xRot = this.jawDog.xRot + (0.35F * Math.max(0.0F, Mth.sin(time * 0.11F)) + 0.4F * rear);
        this.jawGriffin.xRot = this.jawGriffin.xRot
                + (0.3F * Math.max(0.0F, Mth.sin(time * 0.13F + 2.0F)) + 0.4F * rear);

        for (int i = 0; i < this.tail.length; i++) {
            this.tail[i].yRot = this.tail[i].yRot + Mth.sin(time * 0.09F - i * 0.8F) * 0.18F;
        }

        float flap = Mth.sin(time * 0.06F) * 0.15F - 0.3F * rear;
        this.wingLeft.zRot += flap;
        this.wingRight.zRot -= flap;
    }
}
