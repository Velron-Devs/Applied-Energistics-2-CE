package appeng.server.occult;

import appeng.api.integrations.occultism.spirit.SpiritNames;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.klikli_dev.occultism.registry.OccultismRecipes;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public final class MinerKitCommand {
   private static final List<String> TIERS = List.of("foliot", "djinni", "afrit", "marid");
   private static final ResourceLocation MINER_RITUAL = ResourceLocation.fromNamespaceAndPath("occultism", "craft_miner_spirit");

   private MinerKitCommand() {
   }

   public static void register(RegisterCommandsEvent event) {
      LiteralArgumentBuilder<CommandSourceStack> kit = (LiteralArgumentBuilder<CommandSourceStack>)Commands.literal("minerkit")
         .executes(ctx -> give((CommandSourceStack)ctx.getSource(), null));

      for (String tier : TIERS) {
         kit.then(Commands.literal(tier).executes(ctx -> give((CommandSourceStack)ctx.getSource(), tier)));
      }

      event.getDispatcher()
         .register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal("ae2").requires(source -> source.hasPermission(2))).then(kit));
   }

   private static int give(CommandSourceStack source, String tier) {
      ServerPlayer player = source.getPlayer();
      if (player == null) {
         source.sendFailure(Component.literal("Só um jogador recebe o kit."));
         return 0;
      }

      List<ItemStack> kit = new ArrayList<>();
      int rituals = 0;

      for (RecipeHolder<RitualRecipe> holder : source.getLevel().getRecipeManager().getAllRecipesFor(OccultismRecipes.RITUAL_TYPE.get())) {
         RitualRecipe recipe = (RitualRecipe)holder.value();
         if (MINER_RITUAL.equals(recipe.getRitualType())) {
            String pentacle = recipe.getPentacleId().getPath();
            if (tier == null || pentacle.equals("craft_" + tier)) {
               rituals++;
               addFirst(kit, recipe.getActivationItem(), source);

               for (Ingredient ingredient : recipe.getIngredients()) {
                  addFirst(kit, ingredient, source);
               }
            }
         }
      }

      for (ItemStack stack : kit) {
         player.getInventory().placeItemBackInInventory(stack);
      }

      int count = rituals;
      int stacks = kit.size();
      source.sendSuccess(() -> Component.literal("Kit de " + count + " ritual(is) de Miner: " + stacks + " itens."), false);
      return rituals;
   }

   private static void addFirst(List<ItemStack> kit, Ingredient ingredient, CommandSourceStack source) {
      ItemStack[] options = ingredient.getItems();
      if (options.length != 0) {
         ItemStack stack = SpiritNames.canonicalize(options[0].copyWithCount(1));

         for (ItemStack existing : kit) {
            if (ItemStack.isSameItemSameComponents(existing, stack) && existing.getCount() < existing.getMaxStackSize()) {
               existing.grow(1);
               return;
            }
         }

         kit.add(stack);
      }
   }
}
