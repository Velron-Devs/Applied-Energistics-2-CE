package appeng.blockentity.occult;

import appeng.api.networking.IGrid;
import appeng.block.occult.SoulEmitterBlock;
import appeng.core.definitions.occult.ModRegistry;
import appeng.api.integrations.occultism.soul.SoulKey;
import appeng.helpers.occult.MemoryCardConfigurable;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class SoulEmitterBlockEntity extends AbstractGridBlockEntity implements MemoryCardConfigurable {
   public static final int MAX_THRESHOLD = 1000000;
   public static final int[] STEPS = new int[]{-100, -10, -1, 1, 10, 100};
   private static final int INTERVAL = 10;
   @Nullable
   private EntityType<?> mob;
   private int threshold = 64;
   private SoulEmitterBlockEntity.Mode mode = SoulEmitterBlockEntity.Mode.AT_LEAST;
   private long amount;

   public SoulEmitterBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.SOUL_EMITTER_BE.get(), pos, state, EnumSet.allOf(Direction.class), 0.5);
   }

   @Nullable
   public EntityType<?> mob() {
      return this.mob;
   }

   public void setMob(@Nullable EntityType<?> mob) {
      this.mob = mob;
      this.setChanged();
      this.evaluate();
   }

   public int threshold() {
      return this.threshold;
   }

   public SoulEmitterBlockEntity.Mode mode() {
      return this.mode;
   }

   public long amount() {
      return this.amount;
   }

   public boolean powered() {
      return (Boolean)this.getBlockState().getValue(SoulEmitterBlock.POWERED);
   }

   @Override
   protected void tickWork(int tickCounter) {
      if (tickCounter % 10 == 0) {
         this.evaluate();
      }
   }

   public void evaluate() {
      if (this.level != null && !this.level.isClientSide) {
         IGrid grid = this.mainNode.getGrid();
         boolean want = false;
         this.amount = 0L;
         if (this.mob != null && grid != null && this.mainNode.isActive()) {
            this.amount = grid.getStorageService().getCachedInventory().get(SoulKey.of(this.mob));
            want = this.mode == SoulEmitterBlockEntity.Mode.AT_LEAST ? this.amount >= this.threshold : this.amount < this.threshold;
         }

         BlockState state = this.getBlockState();
         if ((Boolean)state.getValue(SoulEmitterBlock.POWERED) != want) {
            this.level.setBlock(this.worldPosition, (BlockState)state.setValue(SoulEmitterBlock.POWERED, want), 3);
         }
      }
   }

   @Override
   public int screenData(int index) {
      return switch (index) {
         case 0 -> this.mode.ordinal();
         case 1 -> this.threshold & 65535;
         case 2 -> this.threshold >>> 16;
         case 3 -> this.powered() ? 1 : 0;
         default -> 0;
      };
   }

   @Override
   public boolean screenButton(Player player, int id) {
      if (id == 0) {
         this.mode = this.mode == SoulEmitterBlockEntity.Mode.AT_LEAST ? SoulEmitterBlockEntity.Mode.BELOW : SoulEmitterBlockEntity.Mode.AT_LEAST;
      } else if (id >= 1 && id <= STEPS.length) {
         this.threshold = Math.max(1, Math.min(1000000, this.threshold + STEPS[id - 1]));
      } else {
         if (id != STEPS.length + 1) {
            return false;
         }

         this.mob = null;
      }

      this.setChanged();
      this.evaluate();
      return true;
   }

   @Override
   List<Component> describeStatus() {
      Component name = (Component)(this.mob == null ? Component.translatable("message.ae2.emitter.no_mob") : this.mob.getDescription());
      return List.of(
         this.getBlockState().getBlock().getName(),
         Component.translatable("message.ae2.emitter.watching_line", new Object[]{name}),
         Component.translatable("message.ae2.emitter.amount", new Object[]{this.amount}),
         Component.translatable(
            this.mode == SoulEmitterBlockEntity.Mode.AT_LEAST ? "message.ae2.emitter.rule_at_least" : "message.ae2.emitter.rule_below",
            new Object[]{this.threshold}
         ),
         Component.translatable(this.powered() ? "message.ae2.emitter.on" : "message.ae2.emitter.off")
      );
   }

   @Override
   public String settingsKind() {
      return "soul_emitter";
   }

   @Override
   public void exportSettings(CompoundTag out, Provider registries) {
      this.saveSettings(out);
   }

   @Override
   public void importSettings(CompoundTag in, Provider registries, Player player) {
      this.loadSettings(in);
      this.setChanged();
      this.evaluate();
   }

   private void saveSettings(CompoundTag tag) {
      if (this.mob != null) {
         tag.putString("mob", BuiltInRegistries.ENTITY_TYPE.getKey(this.mob).toString());
      }

      tag.putInt("threshold", this.threshold);
      tag.putString("mode", this.mode.name());
   }

   private void loadSettings(CompoundTag tag) {
      this.mob = null;
      ResourceLocation id = tag.contains("mob") ? ResourceLocation.tryParse(tag.getString("mob")) : null;
      if (id != null && BuiltInRegistries.ENTITY_TYPE.containsKey(id)) {
         this.mob = (EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(id);
      }

      this.threshold = Math.max(1, Math.min(1000000, tag.contains("threshold") ? tag.getInt("threshold") : 64));

      try {
         this.mode = SoulEmitterBlockEntity.Mode.valueOf(tag.getString("mode"));
      } catch (IllegalArgumentException e) {
         this.mode = SoulEmitterBlockEntity.Mode.AT_LEAST;
      }
   }

   @Override
   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      this.saveSettings(tag);
   }

   @Override
   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      this.loadSettings(tag);
   }

   public enum Mode {
      AT_LEAST,
      BELOW;

      public Component displayName() {
         return Component.translatable("gui.ae2.emitter.mode." + this.name().toLowerCase(Locale.ROOT));
      }
   }
}
