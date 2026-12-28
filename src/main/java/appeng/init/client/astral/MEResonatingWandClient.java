package appeng.init.client.astral;

import appeng.api.ids.AEComponents;
import appeng.core.AppEng;
import appeng.core.definitions.astral.AstralContent;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

public final class MEResonatingWandClient {
    public static final ResourceLocation LINKED =
            ResourceLocation.fromNamespaceAndPath(AppEng.MOD_ID, "linked");

    private MEResonatingWandClient() {}

    @SubscribeEvent
    public static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ItemProperties.register(AstralContent.ME_RESONATING_WAND.get(), LINKED,
                (stack, level, entity, seed) -> stack.has(AEComponents.WIRELESS_LINK_TARGET) ? 1.0F : 0.0F));
    }

    public static ItemStack icon(boolean linked) {
        var icon = AstralContent.ME_RESONATING_WAND.toStack();
        // Any target lights the orb; this copy is only drawn, never handed to a player.
        if (linked) icon.set(AEComponents.WIRELESS_LINK_TARGET, GlobalPos.of(Level.OVERWORLD, BlockPos.ZERO));
        return icon;
    }
}
