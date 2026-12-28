package appeng.menu.occult;

import appeng.core.network.occult.MachineStatusPayload;
import appeng.core.definitions.occult.ModRegistry;
import appeng.helpers.occult.Ascension;
import appeng.blockentity.occult.AbstractGridBlockEntity;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

public class MachineStatusMenu extends AbstractContainerMenu {
   public static final int DATA_TIER = 0;
   public static final int DATA_ONLINE = 1;
   public static final int DATA_EXTRA = 2;
   public static final int EXTRA = 8;
   private final BlockPos pos;
   @Nullable
   private final AbstractGridBlockEntity machine;
   @Nullable
   private final ServerPlayer viewer;
   private final ContainerData data;
   private List<Component> lines = List.of();
   private int age;

   public MachineStatusMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
      super(ModRegistry.MACHINE_STATUS_MENU.get(), containerId);
      this.pos = buf.readBlockPos();
      this.machine = null;
      this.viewer = null;
      this.data = new SimpleContainerData(10);
      this.addDataSlots(this.data);
   }

   public MachineStatusMenu(int containerId, Inventory inventory, final AbstractGridBlockEntity machine) {
      super(ModRegistry.MACHINE_STATUS_MENU.get(), containerId);
      this.pos = machine.getBlockPos();
      this.machine = machine;
      this.viewer = inventory.player instanceof ServerPlayer player ? player : null;
      this.data = new ContainerData() {
         public int get(int index) {
            return switch (index) {
               case 0 -> Ascension.steps(machine.ascension());
               case 1 -> machine.isNodeActive() ? 1 : 0;
               default -> machine.screenData(index - 2);
            };
         }

         public void set(int index, int value) {
         }

         public int getCount() {
            return 10;
         }
      };
      this.addDataSlots(this.data);
   }

   public BlockPos pos() {
      return this.pos;
   }

   public int data(int index) {
      return this.data.get(index);
   }

   public int extra(int index) {
      return this.data.get(2 + index);
   }

   public List<Component> lines() {
      return this.lines;
   }

   public void setLines(List<Component> lines) {
      this.lines = lines;
   }

   public void broadcastChanges() {
      super.broadcastChanges();
      if (this.machine != null && this.viewer != null && this.age++ % 10 == 0) {
         List<Component> now = this.machine.screenStatus();
         if (!now.equals(this.lines)) {
            this.lines = now;
            PacketDistributor.sendToPlayer(this.viewer, new MachineStatusPayload(this.containerId, now), new CustomPacketPayload[0]);
         }
      }
   }

   public boolean clickMenuButton(Player player, int id) {
      if (this.machine != null && this.machine.screenButton(player, id)) {
         this.age = 0;
         this.lines = List.of();
         return true;
      } else {
         return false;
      }
   }

   public ItemStack quickMoveStack(Player player, int index) {
      return ItemStack.EMPTY;
   }

   public boolean stillValid(Player player) {
      return (this.machine == null || !this.machine.isRemoved()) && player.distanceToSqr(this.pos.getCenter()) <= 64.0;
   }
}
