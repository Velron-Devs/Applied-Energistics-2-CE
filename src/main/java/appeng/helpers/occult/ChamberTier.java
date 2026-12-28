package appeng.helpers.occult;

import com.mojang.serialization.Codec;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.Nullable;

public enum ChamberTier implements StringRepresentable {
   EMPTY("empty", null),
   FOLIOT("foliot", "craft_foliot"),
   DJINNI("djinni", "craft_djinni"),
   AFRIT("afrit", "craft_afrit"),
   MARID("marid", "craft_marid");

   public static final Codec<ChamberTier> CODEC = StringRepresentable.fromEnum(ChamberTier::values);
   private final String id;
   @Nullable
   private final ResourceLocation pentacle;

   ChamberTier(String id, @Nullable String pentacle) {
      this.id = id;
      this.pentacle = pentacle == null ? null : ResourceLocation.fromNamespaceAndPath("occultism", pentacle);
   }

   public String id() {
      return this.id;
   }

   @Nullable
   public ResourceLocation pentacle() {
      return this.pentacle;
   }

   @Nullable
   public ChamberTier next() {
      return this.ordinal() + 1 < values().length ? values()[this.ordinal() + 1] : null;
   }

   public Set<ResourceLocation> unlockedPentacles() {
      return Arrays.stream(values())
         .filter(t -> t.ordinal() <= this.ordinal() && t.pentacle != null)
         .map(t -> t.pentacle)
         .collect(Collectors.toUnmodifiableSet());
   }

   public String blockName() {
      return this == EMPTY ? "ritual_chamber" : "ritual_chamber_" + this.id;
   }

   public Component displayName() {
      return Component.translatable("tier.ae2." + this.id);
   }

   public String getSerializedName() {
      return this.id;
   }
}
