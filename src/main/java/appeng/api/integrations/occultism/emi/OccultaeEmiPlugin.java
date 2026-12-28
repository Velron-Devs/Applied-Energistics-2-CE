package appeng.api.integrations.occultism.emi;

import appeng.core.definitions.occult.ModRegistry;
import appeng.items.occult.SpiritMachineItem;
import appeng.helpers.occult.ChamberTier;
import appeng.client.gui.occult.SoulReliquaryScreen;
import appeng.client.gui.occult.SpiritMachineScreen;
import appeng.client.gui.occult.SummonerScreen;
import appeng.api.integrations.occultism.jei.ChamberLevelEntry;
import appeng.core.definitions.occult.Feature;
import appeng.menu.occult.SoulReliquaryMenu;
import appeng.menu.occult.SpiritMachineMenu;
import appeng.core.network.occult.SetMachineFilterPayload;
import appeng.api.integrations.occultism.spirit.CapturedSpirit;
import com.klikli_dev.occultism.integration.emi.impl.OccultismEmiPlugin;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.recipe.VanillaEmiRecipeCategories;
import dev.emi.emi.api.stack.Comparison;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

public class OccultaeEmiPlugin implements EmiPlugin {
   public void register(EmiRegistry registry) {
      registry.removeEmiStacks(stack -> !Feature.allows(stack.getItemStack().getItem()));

      for (Item machine : List.of(
         (BlockItem)ModRegistry.SPIRIT_MILL_ITEM.get(),
         (BlockItem)ModRegistry.SPIRIT_FURNACE_ITEM.get(),
         (BlockItem)ModRegistry.SPIRIT_CRYSTALLIZER_ITEM.get(),
         (BlockItem)ModRegistry.SPIRIT_TRADER_ITEM.get()
      )) {
         registry.setDefaultComparison(machine, Comparison.compareData(stack -> spiritOf(stack.getItemStack())));
      }

      EmiRecipeCategory chamberLevels = new EmiRecipeCategory(
         ResourceLocation.fromNamespaceAndPath("ae2", "chamber_levels"),
         EmiStack.of((ItemLike)ModRegistry.RITUAL_CHAMBER_ITEMS.get(ChamberTier.MARID).get())
      );
      registry.addCategory(chamberLevels);
      Level level = Minecraft.getInstance().level;
      if (level != null) {
         List<ChamberLevelEntry> entries = ChamberLevelEntry.all(level);

         for (int i = 0; i < entries.size(); i++) {
            registry.addRecipe(
               new ChamberLevelEmiRecipe(chamberLevels, ResourceLocation.fromNamespaceAndPath("ae2", "/chamber_levels/" + i), entries.get(i))
            );
         }
      }

      ModRegistry.RITUAL_CHAMBER_ITEMS.values().forEach(item -> registry.addWorkstation(chamberLevels, EmiStack.of((ItemLike)item.get())));
      registry.addWorkstation(chamberLevels, EmiStack.of((ItemLike)ModRegistry.SUMMONER_ITEM.get()));
      registry.addWorkstation(OccultismEmiPlugin.CRUSHING_CATEGORY, EmiStack.of((ItemLike)ModRegistry.SPIRIT_MILL_ITEM.get()));
      registry.addWorkstation(VanillaEmiRecipeCategories.SMELTING, EmiStack.of((ItemLike)ModRegistry.SPIRIT_FURNACE_ITEM.get()));
      registry.addWorkstation(VanillaEmiRecipeCategories.BLASTING, EmiStack.of((ItemLike)ModRegistry.SPIRIT_FURNACE_ITEM.get()));
      registry.addWorkstation(OccultismEmiPlugin.CRYSTALLIZE_CATEGORY, EmiStack.of((ItemLike)ModRegistry.SPIRIT_CRYSTALLIZER_ITEM.get()));
      registry.addWorkstation(OccultismEmiPlugin.TRADER_CATEGORY, EmiStack.of((ItemLike)ModRegistry.SPIRIT_TRADER_ITEM.get()));
      registry.addRecipeHandler(ModRegistry.SUMMONER_MENU.get(), new SummonerEmiHandler());
      registry.addDragDropHandler(SoulReliquaryScreen.class, (screen, ingredient, x, y) -> {
         Optional<EntityType<?>> type = itemOf(ingredient).flatMap(SoulReliquaryMenu::entityOf);
         if (!type.isEmpty() && screen.filterArea().contains(x, y)) {
            screen.requestAdd(type.get());
            return true;
         } else {
            return false;
         }
      });
      registry.addDragDropHandler(
         SpiritMachineScreen.class,
         (screen, ingredient, x, y) -> {
            Optional<ItemStack> stack = itemOf(ingredient);
            if (stack.isEmpty()) {
               return false;
            }

            for (int slot = 0; slot < 9; slot++) {
               if (screen.filterSlotArea(slot).contains(x, y)) {
                  PacketDistributor.sendToServer(
                     new SetMachineFilterPayload(((SpiritMachineMenu)screen.getMenu()).containerId, slot, BuiltInRegistries.ITEM.getKey(stack.get().getItem())),
                     new CustomPacketPayload[0]
                  );
                  return true;
               }
            }

            return false;
         }
      );
   }

   private static String spiritOf(ItemStack stack) {
      CapturedSpirit spirit = SpiritMachineItem.spiritOf(stack);
      return spirit == null ? "empty" : spirit.type().toString();
   }

   private static Optional<ItemStack> itemOf(EmiIngredient ingredient) {
      return ingredient.getEmiStacks().stream().<ItemStack>map(EmiStack::getItemStack).filter(stack -> !stack.isEmpty()).findFirst();
   }
}
