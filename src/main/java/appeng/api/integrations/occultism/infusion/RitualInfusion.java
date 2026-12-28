package appeng.api.integrations.occultism.infusion;

import appeng.core.definitions.occult.ModRegistry;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public enum RitualInfusion implements StringRepresentable {
   THIRD_EYE_HELM("third_eye_helm", -4879120, false),
   BOUND_TOOL("bound_tool", -13121840, true),
   REAPING_BLADE("reaping_blade", -2608050, true),
   SOUL_AEGIS("soul_aegis", -7408414, true),
   ETHEREAL_BOOTS("ethereal_boots", -1647118, false),
   ANIMA_BOW("anima_bow", -13121840, true),
   SMELTING_TOOL("smelting_tool", -30147, false),
   GATHERING_GREAVES("gathering_greaves", -10846977, true);

   public static final Codec<RitualInfusion> CODEC = StringRepresentable.fromEnum(RitualInfusion::values);
   public static final StreamCodec<ByteBuf, RitualInfusion> STREAM_CODEC = ByteBufCodecs.idMapper(i -> values()[i], Enum::ordinal);
   private final String id;
   private final int color;
   private final boolean needsLink;

   RitualInfusion(String id, int color, boolean needsLink) {
      this.id = id;
      this.color = color;
      this.needsLink = needsLink;
   }

   public String id() {
      return this.id;
   }

   public int color() {
      return this.color;
   }

   public boolean needsLink() {
      return this.needsLink;
   }

   public String getSerializedName() {
      return this.id;
   }

   public Component title() {
      return Component.translatable("infusion.ae2." + this.id);
   }

   public Component description() {
      return Component.translatable("infusion.ae2." + this.id + ".desc");
   }

   @Nullable
   public static RitualInfusion of(ItemStack stack) {
      return (RitualInfusion)stack.get(ModRegistry.RITUAL_INFUSION.get());
   }

   public static boolean has(ItemStack stack, RitualInfusion infusion) {
      return of(stack) == infusion;
   }

   public ItemStack applyTo(ItemStack stack) {
      ItemStack infused = stack.copyWithCount(1);
      infused.set(ModRegistry.RITUAL_INFUSION.get(), this);
      infused.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
      return infused;
   }
}
