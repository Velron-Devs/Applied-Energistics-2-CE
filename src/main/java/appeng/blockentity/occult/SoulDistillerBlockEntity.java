package appeng.blockentity.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.helpers.occult.Ascension;
import appeng.items.occult.AscensionSealItem;
import appeng.helpers.occult.ChamberTier;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.DeferredItem;

public class SoulDistillerBlockEntity extends AbstractGridBlockEntity {
   private static final int WAIT_FOR_NETWORK = 100;
   private boolean retired;

   public SoulDistillerBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.SOUL_DISTILLER_BE.get(), pos, state, EnumSet.allOf(Direction.class), 0.0);
   }

   static List<ItemStack> refund(BlockState state) {
      List<ItemStack> items = new ArrayList<>();
      items.add(new ItemStack(item("occultism", "otherstone"), 4));
      items.add(new ItemStack(Items.BREWING_STAND));
      items.add(new ItemStack(item("ae2", "quartz_glass"), 2));
      items.add(new ItemStack(item("ae2", "interface")));
      items.add(new ItemStack(item("ae2", "anima_processor")));
      ChamberTier tier = Ascension.of(state);

      for (Entry<ChamberTier, DeferredItem<AscensionSealItem>> seal : ModRegistry.ASCENSION_SEALS.entrySet()) {
         if (seal.getKey().ordinal() <= tier.ordinal()) {
            items.add(new ItemStack((ItemLike)seal.getValue().get()));
         }
      }

      return items;
   }

   private static Item item(String namespace, String path) {
      return (Item)BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(namespace, path));
   }

   @Override
   protected void tickWork(int tickCounter) {
      if (!this.retired && this.level instanceof ServerLevel) {
         if (this.mainNode.isActive() || tickCounter >= 100) {
            this.retired = true;
            refund(this.getBlockState()).forEach(this::queueReturn);
            this.level.removeBlock(this.worldPosition, false);
         }
      }
   }

   @Override
   List<Component> describeStatus() {
      return List.of(Component.translatable("block.ae2.soul_distiller"));
   }
}
