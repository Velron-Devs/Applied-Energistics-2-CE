package appeng.menu.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.SpiritMachineBlockEntity;
import appeng.items.occult.ThaumaturgicCardItem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class SpiritMachineMenu extends AbstractContainerMenu {
   public static final int BUTTON_TOGGLE = 0;
   public static final int BUTTON_OUTPUT = 1;
   public static final int FILTER_Y = 30;
   public static final int WORK_Y = 64;
   public static final int INPUT_X = 8;
   public static final int OUTPUT_X = 116;
   public static final int INVENTORY_Y = 129;
   public static final int UPGRADE_X = 180;
   public static final int UPGRADE_Y = 22;
   public static final int FIRST_INPUT = 9;
   public static final int FIRST_OUTPUT = 12;
   public static final int FIRST_UPGRADE = 15;
   public static final int FIRST_PLAYER = 17;
   private static final int DATA_PROGRESS = 0;
   private static final int DATA_TOTAL = 1;
   private static final int DATA_ONLINE = 2;
   private static final int DATA_PROBLEM = 3;
   private static final int DATA_ENABLED = 4;
   private static final int DATA_OUTPUT = 5;
   private static final int DATA_CRUSHED = 6;
   private static final int DATA_COUNT = 8;
   private final SpiritMachineBlockEntity machine;
   private final ContainerData data;

   public SpiritMachineMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
      this(containerId, inventory, millAt(inventory.player, buf.readBlockPos()), new SimpleContainerData(8));
   }

   public SpiritMachineMenu(int containerId, Inventory inventory, final SpiritMachineBlockEntity machine) {
      this(containerId, inventory, machine, new ContainerData() {
         public int get(int index) {
            return switch (index) {
               case 0 -> machine.progress();
               case 1 -> machine.totalTicks();
               case 2 -> machine.isNodeActive() ? 1 : 0;
               case 3 -> machine.problem();
               case 4 -> machine.isEnabled() ? 1 : 0;
               case 5 -> machine.outputMode().ordinal();
               case 6 -> (int)(Math.min(2147483647L, machine.processed()) & 65535L);
               case 7 -> (int)(Math.min(2147483647L, machine.processed()) >>> 16 & 65535L);
               default -> 0;
            };
         }

         public void set(int index, int value) {
         }

         public int getCount() {
            return 8;
         }
      });
   }

   private SpiritMachineMenu(int containerId, Inventory inventory, SpiritMachineBlockEntity machine, ContainerData data) {
      super(ModRegistry.SPIRIT_MACHINE_MENU.get(), containerId);
      this.machine = machine;
      this.data = data;

      for (int i = 0; i < 9; i++) {
         this.addSlot(new SpiritMachineMenu.GhostSlot(machine.filter(), i, 8 + i * 18, 30));
      }

      for (int i = 0; i < 3; i++) {
         this.addSlot(new SpiritMachineMenu.InputSlot(machine, i, 8 + i * 18, 64));
      }

      for (int i = 0; i < 3; i++) {
         this.addSlot(new SpiritMachineMenu.OutputSlot(machine.output(), i, 116 + i * 18, 64));
      }

      for (int i = 0; i < 2; i++) {
         this.addSlot(new SlotItemHandler(machine.upgrades(), i, 180, 22 + i * 18));
      }

      for (int row = 0; row < 3; row++) {
         for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 129 + row * 18));
         }
      }

      for (int col = 0; col < 9; col++) {
         this.addSlot(new Slot(inventory, col, 8 + col * 18, 187));
      }

      this.addDataSlots(data);
   }

   private static SpiritMachineBlockEntity millAt(Player player, BlockPos pos) {
      if (player.level().getBlockEntity(pos) instanceof SpiritMachineBlockEntity machine) {
         return machine;
      } else {
         throw new IllegalStateException("Máquina de espíritos não encontrada em " + pos);
      }
   }

   public SpiritMachineBlockEntity machine() {
      return this.machine;
   }

   public int progress() {
      return this.data.get(0);
   }

   public int total() {
      return this.data.get(1);
   }

   public boolean online() {
      return this.data.get(2) != 0;
   }

   public int problem() {
      return this.data.get(3);
   }

   public boolean enabled() {
      return this.data.get(4) != 0;
   }

   public SpiritMachineBlockEntity.OutputMode outputMode() {
      return SpiritMachineBlockEntity.OutputMode.values()[Math.clamp(this.data.get(5), 0, SpiritMachineBlockEntity.OutputMode.values().length - 1)];
   }

   public int processed() {
      return (this.data.get(7) & 65535) << 16 | this.data.get(6) & 65535;
   }

   public boolean clickMenuButton(Player player, int id) {
      if (id == 0) {
         this.machine.setEnabled(!this.machine.isEnabled());
         return true;
      } else if (id == 1) {
         this.machine.setOutputMode(this.machine.outputMode().next());
         return true;
      } else {
         return false;
      }
   }

   public void clicked(int slotId, int button, ClickType clickType, Player player) {
      if (slotId >= 0 && slotId < 9) {
         ItemStack carried = this.getCarried();
         if (clickType == ClickType.PICKUP || clickType == ClickType.QUICK_MOVE || clickType == ClickType.SWAP) {
            this.machine.setFilter(slotId, button != 1 && !carried.isEmpty() ? carried : ItemStack.EMPTY);
         }
      } else {
         super.clicked(slotId, button, clickType, player);
      }
   }

   public ItemStack quickMoveStack(Player player, int index) {
      Slot slot = (Slot)this.slots.get(index);
      if (index >= 9 && slot.hasItem()) {
         ItemStack stack = slot.getItem();
         ItemStack original = stack.copy();
         if (index < 17) {
            if (!this.moveItemStackTo(stack, 17, this.slots.size(), true)) {
               return ItemStack.EMPTY;
            }
         } else if (stack.getItem() instanceof ThaumaturgicCardItem) {
            if (!this.moveItemStackTo(stack, 15, 17, false)) {
               return ItemStack.EMPTY;
            }
         } else if (!this.machine.canProcess(stack) || !this.moveItemStackTo(stack, 9, 12, false)) {
            return ItemStack.EMPTY;
         }

         if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
         } else {
            slot.setChanged();
         }

         return original;
      } else {
         return ItemStack.EMPTY;
      }
   }

   public boolean stillValid(Player player) {
      return !this.machine.isRemoved() && player.distanceToSqr(this.machine.getBlockPos().getCenter()) <= 64.0;
   }

   private static final class GhostSlot extends SlotItemHandler {
      GhostSlot(IItemHandler handler, int index, int x, int y) {
         super(handler, index, x, y);
      }

      public boolean mayPlace(ItemStack stack) {
         return false;
      }

      public boolean mayPickup(Player player) {
         return false;
      }

      public int getMaxStackSize() {
         return 1;
      }
   }

   private static final class InputSlot extends SlotItemHandler {
      private final SpiritMachineBlockEntity machine;

      InputSlot(SpiritMachineBlockEntity machine, int index, int x, int y) {
         super(machine.input(), index, x, y);
         this.machine = machine;
      }

      public boolean mayPlace(ItemStack stack) {
         return this.machine.canProcess(stack);
      }
   }

   private static final class OutputSlot extends SlotItemHandler {
      OutputSlot(IItemHandler handler, int index, int x, int y) {
         super(handler, index, x, y);
      }

      public boolean mayPlace(ItemStack stack) {
         return false;
      }
   }
}
