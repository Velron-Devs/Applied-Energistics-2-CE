package appeng.api.integrations.occultism.jei;

import appeng.core.definitions.occult.ModRegistry;
import appeng.items.occult.SpiritMachineItem;
import appeng.client.gui.occult.SoulReliquaryScreen;
import appeng.client.gui.occult.SpiritMachineScreen;
import appeng.core.definitions.occult.Feature;
import appeng.menu.occult.SoulReliquaryMenu;
import appeng.menu.occult.SpiritMachineMenu;
import appeng.core.network.occult.SetMachineFilterPayload;
import appeng.api.integrations.occultism.spirit.CapturedSpirit;
import com.klikli_dev.occultism.integration.jei.impl.JeiRecipeTypes;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.handlers.IGhostIngredientHandler;
import mezz.jei.api.gui.handlers.IGhostIngredientHandler.Target;
import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

public class OccultaeJeiPlugin implements IModPlugin {
   public ResourceLocation getPluginUid() {
      return ResourceLocation.fromNamespaceAndPath("ae2", "occult");
   }

   public void onRuntimeAvailable(IJeiRuntime runtime) {
      List<ItemStack> hidden = BuiltInRegistries.ITEM.stream().filter(item -> !Feature.allows(item)).<ItemStack>map(ItemStack::new).toList();
      if (!hidden.isEmpty()) {
         runtime.getIngredientManager().removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, hidden);
      }
   }

   public void registerItemSubtypes(ISubtypeRegistration registration) {
      var interpreter = new ISubtypeInterpreter<ItemStack>() {
         public Object getSubtypeData(ItemStack stack, UidContext context) {
            return this.spiritOf(stack);
         }

         public String getLegacyStringSubtypeInfo(ItemStack stack, UidContext context) {
            return this.spiritOf(stack);
         }

         private String spiritOf(ItemStack stack) {
            CapturedSpirit spirit = SpiritMachineItem.spiritOf(stack);
            return spirit == null ? "empty" : spirit.type().toString();
         }
      };
      registration.registerSubtypeInterpreter((Item)ModRegistry.SPIRIT_MILL_ITEM.get(), interpreter);
      registration.registerSubtypeInterpreter((Item)ModRegistry.SPIRIT_FURNACE_ITEM.get(), interpreter);
      registration.registerSubtypeInterpreter((Item)ModRegistry.SPIRIT_CRYSTALLIZER_ITEM.get(), interpreter);
      registration.registerSubtypeInterpreter((Item)ModRegistry.SPIRIT_TRADER_ITEM.get(), interpreter);
   }

   public void registerCategories(IRecipeCategoryRegistration registration) {
      registration.addRecipeCategories(new IRecipeCategory[]{new ChamberLevelCategory(registration.getJeiHelpers().getGuiHelper())});
   }

   public void registerRecipes(IRecipeRegistration registration) {
      Level level = Minecraft.getInstance().level;
      if (level != null) {
         registration.addRecipes(ChamberLevelCategory.TYPE, ChamberLevelEntry.all(level));
      }
   }

   public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
      registration.addRecipeTransferHandler(new SummonerTransferHandler(registration.getTransferHelper()), JeiRecipeTypes.RITUAL);
   }

   public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
      ModRegistry.RITUAL_CHAMBER_ITEMS
         .values()
         .forEach(item -> registration.addRecipeCatalyst((ItemLike)item.get(), new RecipeType[]{ChamberLevelCategory.TYPE}));
      registration.addRecipeCatalyst((ItemLike)ModRegistry.SUMMONER_ITEM.get(), new RecipeType[]{ChamberLevelCategory.TYPE});
      registration.addRecipeCatalyst((ItemLike)ModRegistry.SPIRIT_MILL_ITEM.get(), new RecipeType[]{JeiRecipeTypes.CRUSHING});
      registration.addRecipeCatalyst((ItemLike)ModRegistry.SPIRIT_FURNACE_ITEM.get(), new RecipeType[]{RecipeTypes.SMELTING});
      registration.addRecipeCatalyst((ItemLike)ModRegistry.SPIRIT_FURNACE_ITEM.get(), new RecipeType[]{RecipeTypes.BLASTING});
      registration.addRecipeCatalyst((ItemLike)ModRegistry.SPIRIT_CRYSTALLIZER_ITEM.get(), new RecipeType[]{JeiRecipeTypes.CRYSTALLIZE});
      registration.addRecipeCatalyst((ItemLike)ModRegistry.SPIRIT_TRADER_ITEM.get(), new RecipeType[]{JeiRecipeTypes.SPIRIT_TRADE});
   }

   public void registerGuiHandlers(IGuiHandlerRegistration registration) {
      registration.addGhostIngredientHandler(SoulReliquaryScreen.class, new OccultaeJeiPlugin.ReliquaryFilterHandler());
      registration.addGhostIngredientHandler(SpiritMachineScreen.class, new OccultaeJeiPlugin.MillFilterHandler());
   }

   private static final class MillFilterHandler implements IGhostIngredientHandler<SpiritMachineScreen> {
      public <I> List<Target<I>> getTargetsTyped(final SpiritMachineScreen screen, ITypedIngredient<I> ingredient, boolean doStart) {
         final Optional<ItemStack> stack = ingredient.getItemStack();
         if (stack.isEmpty()) {
            return List.of();
         }

         List<Target<I>> targets = new ArrayList<>();

         for (int slot = 0; slot < 9; slot++) {
            final int index = slot;
            targets.add(
               new Target<I>() {
                  public Rect2i getArea() {
                     return screen.filterSlotArea(index);
                  }

                  public void accept(I ignored) {
                     PacketDistributor.sendToServer(
                        new SetMachineFilterPayload(
                           ((SpiritMachineMenu)screen.getMenu()).containerId, index, BuiltInRegistries.ITEM.getKey(stack.get().getItem())
                        ),
                        new CustomPacketPayload[0]
                     );
                  }
               }
            );
         }

         return targets;
      }

      public void onComplete() {
      }
   }

   private static final class ReliquaryFilterHandler implements IGhostIngredientHandler<SoulReliquaryScreen> {
      public <I> List<Target<I>> getTargetsTyped(final SoulReliquaryScreen screen, ITypedIngredient<I> ingredient, boolean doStart) {
         final Optional<EntityType<?>> type = ingredient.getItemStack().flatMap(SoulReliquaryMenu::entityOf);
         return type.isEmpty() ? List.of() : List.of(new Target<I>() {
            public Rect2i getArea() {
               return screen.filterArea();
            }

            public void accept(I ignored) {
               screen.requestAdd(type.get());
            }
         });
      }

      public void onComplete() {
      }
   }
}
