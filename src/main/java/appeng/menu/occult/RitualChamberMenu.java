package appeng.menu.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.RitualChamberBlockEntity;
import appeng.items.occult.ThaumaturgicCardItem;
import appeng.helpers.occult.ChamberTrack;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.items.SlotItemHandler;

public class RitualChamberMenu extends AbstractContainerMenu {
   public static final int BUTTON_EVOLVE = 0;
   public static final int BUTTON_TRACK_BASE = 1;
   public static final int BUTTON_PRE_RITUAL_BASE = 900;
   public static final int MAX_PRE_RITUALS = 2;
   public static final int PRE_CATALYST_BIT = 14;
   public static final int UPGRADE_X = 326;
   private static final int DATA_COPROCESSORS = 0;
   private static final int DATA_CAPACITY = 1;
   private static final int DATA_RUNNING = 2;
   private static final int DATA_HAS_SUMMONER = 3;
   private static final int DATA_PRE_MISSING = 4;
   private static final int DATA_PRE_CRAFTABLE = 6;
   private static final int DATA_PROGRESS = 8;
   private static final int DATA_REMAINING = 9;
   private static final int DATA_COUNT = 10;
   private final RitualChamberBlockEntity chamber;
   private final ContainerData data;

   public RitualChamberMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
      this(containerId, inventory, chamberAt(inventory.player, buf.readBlockPos()), new SimpleContainerData(10));
   }

   public RitualChamberMenu(int containerId, Inventory inventory, final RitualChamberBlockEntity chamber) {
      this(
         containerId,
         inventory,
         chamber,
         new ContainerData() {
            public int get(int index) {
               return switch (index) {
                  case 0 -> chamber.coprocessorsInNetwork();
                  case 1 -> chamber.ritualCapacity();
                  case 2 -> chamber.runningCount();
                  case 3 -> chamber.hasSummoner() ? 1 : 0;
                  default -> {
                     boolean craftable = index >= 6;
                     int pre = index - (craftable ? 6 : 4);
                     List<RecipeHolder<RitualRecipe>> available = chamber.preRituals();
                     yield pre < 0 || pre >= available.size()
                        ? 0
                        : (
                           craftable
                              ? RitualChamberMenu.packMask(chamber.preRitualCraftableMask(available.get(pre)))
                              : RitualChamberMenu.packMissing(chamber.preRitualMissingMask(available.get(pre)))
                        );
                  }
                  case 8 -> chamber.nextRitualPermille();
                  case 9 -> Math.min(chamber.nextRitualRemainingTicks(), 32767);
               };
            }

            public void set(int index, int value) {
            }

            public int getCount() {
               return 10;
            }
         }
      );
   }

   private RitualChamberMenu(int containerId, Inventory inventory, RitualChamberBlockEntity chamber, ContainerData data) {
      super(ModRegistry.RITUAL_CHAMBER_MENU.get(), containerId);
      this.chamber = chamber;
      this.data = data;

      for (int row = 0; row < 3; row++) {
         for (int col = 0; col < 9; col++) {
            this.addSlot(new SlotItemHandler(chamber.storage(), col + row * 9, 8 + col * 18, 18 + row * 18));
         }
      }

      for (int i = 0; i < 2; i++) {
         this.addSlot(new SlotItemHandler(chamber.upgrades(), i, 326, 8 + i * 18));
      }

      for (int row = 0; row < 3; row++) {
         for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
         }
      }

      for (int col = 0; col < 9; col++) {
         this.addSlot(new Slot(inventory, col, 8 + col * 18, 142));
      }

      this.addDataSlots(data);
   }

   private static RitualChamberBlockEntity chamberAt(Player player, BlockPos pos) {
      if (player.level().getBlockEntity(pos) instanceof RitualChamberBlockEntity chamber) {
         return chamber;
      } else {
         throw new IllegalStateException("Câmara Ritual não encontrada em " + pos);
      }
   }

   public RitualChamberBlockEntity chamber() {
      return this.chamber;
   }

   public int coprocessors() {
      return this.data.get(0);
   }

   public int capacity() {
      return this.data.get(1);
   }

   public int running() {
      return this.data.get(2);
   }

   public boolean hasSummoner() {
      return this.data.get(3) != 0;
   }

   public int preRitualMissing(int index) {
      return index >= 0 && index < 2 ? this.data.get(4 + index) & 32767 : 32767;
   }

   public int ritualProgressPermille() {
      return this.data.get(8);
   }

   public int ritualRemainingTicks() {
      return this.data.get(9);
   }

   public int preRitualCraftable(int index) {
      return index >= 0 && index < 2 ? this.data.get(6 + index) & 32767 : 0;
   }

   private static int packMask(int mask) {
      return Math.max(mask, 0) == 0 ? 0 : packMissing(mask);
   }

   private static int packMissing(int mask) {
      if (mask < 0) {
         return 32767;
      }

      int packed = mask & 16383;
      return (mask >> 30 & 1) != 0 ? packed | 16384 : packed;
   }

   public boolean clickMenuButton(Player player, int id) {
      if (id >= 900) {
         List<RecipeHolder<RitualRecipe>> available = this.chamber.preRituals();
         int index = id - 900;
         return index < available.size() && this.chamber.requestPreRitual(available.get(index).id(), player);
      }

      if (id == 0) {
         boolean started = this.chamber.startEvolution();
         if (started && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.closeContainer();
         }

         return started;
      } else {
         int track = id - 1;
         return track >= 0 && track < ChamberTrack.values().length && this.chamber.upgradeTrack(ChamberTrack.values()[track]);
      }
   }

   public ItemStack quickMoveStack(Player player, int index) {
      Slot slot = (Slot)this.slots.get(index);
      if (!slot.hasItem()) {
         return ItemStack.EMPTY;
      }

      ItemStack stack = slot.getItem();
      ItemStack original = stack.copy();
      int storageEnd = 27;
      int upgradesEnd = storageEnd + 2;
      if (index < upgradesEnd) {
         if (!this.moveItemStackTo(stack, upgradesEnd, this.slots.size(), true)) {
            return ItemStack.EMPTY;
         }
      } else if (stack.getItem() instanceof ThaumaturgicCardItem) {
         if (!this.moveItemStackTo(stack, storageEnd, upgradesEnd, false)) {
            return ItemStack.EMPTY;
         }
      } else if (!this.moveItemStackTo(stack, 0, storageEnd, false)) {
         return ItemStack.EMPTY;
      }

      if (stack.isEmpty()) {
         slot.setByPlayer(ItemStack.EMPTY);
      } else {
         slot.setChanged();
      }

      return original;
   }

   public boolean stillValid(Player player) {
      return !this.chamber.isRemoved() && player.distanceToSqr(this.chamber.getBlockPos().getCenter()) <= 64.0;
   }
}
