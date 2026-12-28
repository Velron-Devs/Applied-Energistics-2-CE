package appeng.menu.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.SoulReliquaryBlockEntity;
import appeng.items.occult.ReliquaryCardItem;
import appeng.api.integrations.occultism.soul.FilterEntry;
import appeng.api.integrations.occultism.soul.SoulContainers;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.neoforge.items.SlotItemHandler;

public class SoulReliquaryMenu extends AbstractContainerMenu {
   public static final int BUTTON_TOGGLE_MODE = 0;
   public static final int BUTTON_ADD_CARRIED = 1;
   public static final int BUTTON_REMOVE_BASE = 100;
   public static final int UPGRADE_X = 326;
   public static final int FIRST_UPGRADE_SLOT = 36;
   private static final int DATA_SOULS = 0;
   private static final int DATA_ONLINE = 1;
   private static final int DATA_COUNT = 2;
   private final SoulReliquaryBlockEntity reliquary;
   private final ContainerData data;

   public SoulReliquaryMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
      this(containerId, inventory, reliquaryAt(inventory.player, buf.readBlockPos()), new SimpleContainerData(2));
   }

   public SoulReliquaryMenu(int containerId, Inventory inventory, final SoulReliquaryBlockEntity reliquary) {
      this(containerId, inventory, reliquary, new ContainerData() {
         public int get(int index) {
            return switch (index) {
               case 0 -> (int)Math.min(2147483647L, reliquary.soulsCollected());
               case 1 -> reliquary.isNodeActive() ? 1 : 0;
               default -> 0;
            };
         }

         public void set(int index, int value) {
         }

         public int getCount() {
            return 2;
         }
      });
   }

   private SoulReliquaryMenu(int containerId, Inventory inventory, SoulReliquaryBlockEntity reliquary, ContainerData data) {
      super(ModRegistry.SOUL_RELIQUARY_MENU.get(), containerId);
      this.reliquary = reliquary;
      this.data = data;

      for (int row = 0; row < 3; row++) {
         for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
         }
      }

      for (int col = 0; col < 9; col++) {
         this.addSlot(new Slot(inventory, col, 8 + col * 18, 142));
      }

      for (int i = 0; i < 2; i++) {
         this.addSlot(new SlotItemHandler(reliquary.upgrades(), i, 326, 8 + i * 18));
      }

      this.addDataSlots(data);
   }

   private static SoulReliquaryBlockEntity reliquaryAt(Player player, BlockPos pos) {
      if (player.level().getBlockEntity(pos) instanceof SoulReliquaryBlockEntity reliquary) {
         return reliquary;
      } else {
         throw new IllegalStateException("Altar de Almas não encontrado em " + pos);
      }
   }

   public SoulReliquaryBlockEntity reliquary() {
      return this.reliquary;
   }

   public int soulsCollected() {
      return this.data.get(0);
   }

   public boolean online() {
      return this.data.get(1) != 0;
   }

   public static Optional<EntityType<?>> entityOf(ItemStack stack) {
      return stack.getItem() instanceof SpawnEggItem egg ? Optional.of(egg.getType(stack)) : SoulContainers.storedEntity(stack);
   }

   public static boolean addAndReport(SoulReliquaryBlockEntity reliquary, EntityType<?> type, Player player) {
      SoulReliquaryBlockEntity.FilterResult result = reliquary.addToFilter(type);
      player.displayClientMessage(
         Component.translatable("message.ae2.filter." + result.name().toLowerCase(), new Object[]{type.getDescription()})
            .withStyle(result == SoulReliquaryBlockEntity.FilterResult.ADDED ? ChatFormatting.GREEN : ChatFormatting.YELLOW),
         true
      );
      return result == SoulReliquaryBlockEntity.FilterResult.ADDED;
   }

   public static boolean addTagAndReport(SoulReliquaryBlockEntity reliquary, TagKey<EntityType<?>> tag, Player player) {
      SoulReliquaryBlockEntity.FilterResult result = reliquary.addTagToFilter(tag);
      player.displayClientMessage(
         Component.translatable("message.ae2.filter." + result.name().toLowerCase(), new Object[]{FilterEntry.tag(tag).displayName()})
            .withStyle(result == SoulReliquaryBlockEntity.FilterResult.ADDED ? ChatFormatting.GREEN : ChatFormatting.YELLOW),
         true
      );
      return result == SoulReliquaryBlockEntity.FilterResult.ADDED;
   }

   public boolean clickMenuButton(Player player, int id) {
      if (id == 0) {
         this.reliquary.toggleFilterMode();
         return true;
      } else {
         return id == 1
            ? entityOf(this.getCarried()).map(type -> addAndReport(this.reliquary, (EntityType<?>)type, player)).orElse(false)
            : id >= 100 && this.reliquary.removeFromFilter(id - 100);
      }
   }

   public ItemStack quickMoveStack(Player player, int index) {
      Slot slot = (Slot)this.slots.get(index);
      if (!slot.hasItem()) {
         return ItemStack.EMPTY;
      }

      ItemStack stack = slot.getItem();
      ItemStack original = stack.copy();
      if (index >= 36) {
         if (!this.moveItemStackTo(stack, 0, 36, true)) {
            return ItemStack.EMPTY;
         }
      } else if (!(stack.getItem() instanceof ReliquaryCardItem) || !this.moveItemStackTo(stack, 36, 38, false)) {
         boolean fromInventory = index < 27;
         if (!this.moveItemStackTo(stack, fromInventory ? 27 : 0, fromInventory ? 36 : 27, false)) {
            return ItemStack.EMPTY;
         }
      }

      if (stack.isEmpty()) {
         slot.setByPlayer(ItemStack.EMPTY);
      } else {
         slot.setChanged();
      }

      return original;
   }

   public boolean stillValid(Player player) {
      return !this.reliquary.isRemoved() && player.distanceToSqr(this.reliquary.getBlockPos().getCenter()) <= 64.0;
   }
}
