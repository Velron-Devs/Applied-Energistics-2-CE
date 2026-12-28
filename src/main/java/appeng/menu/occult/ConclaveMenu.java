package appeng.menu.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.ConclaveThroneBlockEntity;
import appeng.core.network.occult.ConclaveStatePayload;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

public class ConclaveMenu extends AbstractContainerMenu {
   public static final int BUTTON_SUMMON = 0;
   public static final int BUTTON_DISMISS = 1;
   public static final int BUTTON_TAKE_SIGIL = 2;
   private static final int REFRESH_TICKS = 10;
   private final ConclaveThroneBlockEntity throne;
   private final Player player;
   private int ticksUntilRefresh;
   private ConclaveStatePayload state;

   public ConclaveMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
      this(containerId, inventory, throneAt(inventory.player, buf.readBlockPos()));
   }

   public ConclaveMenu(int containerId, Inventory inventory, ConclaveThroneBlockEntity throne) {
      super(ModRegistry.CONCLAVE_MENU.get(), containerId);
      this.throne = throne;
      this.player = inventory.player;
      this.state = new ConclaveStatePayload(containerId, List.of(), Optional.empty(), 0, List.of());
   }

   private static ConclaveThroneBlockEntity throneAt(Player player, BlockPos pos) {
      if (player.level().getBlockEntity(pos) instanceof ConclaveThroneBlockEntity throne) {
         return throne;
      } else {
         throw new IllegalStateException("Trono do Conclave não encontrado em " + pos);
      }
   }

   public ConclaveThroneBlockEntity throne() {
      return this.throne;
   }

   public ConclaveStatePayload state() {
      return this.state;
   }

   public void applyState(ConclaveStatePayload state) {
      this.state = state;
   }

   private ConclaveStatePayload currentState() {
      Component problem = this.throne.pact() != null ? null : (this.throne.sigilDemon() != null ? this.throne.summonProblem() : null);
      if (problem == null && this.throne.pact() == null) {
         problem = this.throne.lastProblem();
      }

      return new ConclaveStatePayload(
         this.containerId, this.throne.requirements(), Optional.ofNullable(problem), this.throne.ticksToTribute() / 20, this.throne.windowStatus()
      );
   }

   public void broadcastChanges() {
      super.broadcastChanges();
      if (this.player instanceof ServerPlayer serverPlayer && --this.ticksUntilRefresh <= 0) {
         this.ticksUntilRefresh = 10;
         ConclaveStatePayload current = this.currentState();
         if (!current.equals(this.state)) {
            this.state = current;
            PacketDistributor.sendToPlayer(serverPlayer, current, new CustomPacketPayload[0]);
         }
      }
   }

   public boolean clickMenuButton(Player player, int id) {
      switch (id) {
         case 0:
            this.throne.summon();
            break;
         case 1:
            this.throne.dismiss();
            break;
         case 2:
            ItemStack sigil = this.throne.takeSigil();
            if (!sigil.isEmpty() && !player.getInventory().add(sigil)) {
               player.drop(sigil, false);
            }
            break;
         default:
            return false;
      }

      this.ticksUntilRefresh = 0;
      return true;
   }

   public ItemStack quickMoveStack(Player player, int index) {
      return ItemStack.EMPTY;
   }

   public boolean stillValid(Player player) {
      return !this.throne.isRemoved() && player.distanceToSqr(this.throne.getBlockPos().getCenter()) <= 64.0;
   }
}
