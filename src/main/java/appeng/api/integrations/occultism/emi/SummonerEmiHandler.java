package appeng.api.integrations.occultism.emi;

import appeng.client.gui.occult.SummonerScreen;
import appeng.menu.occult.SummonerMenu;
import appeng.core.network.occult.SummonRequestPayload;
import appeng.api.integrations.occultism.summoner.RecipeTransfer;
import com.klikli_dev.occultism.integration.emi.impl.OccultismEmiPlugin;
import dev.emi.emi.api.recipe.EmiPlayerInventory;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.handler.EmiCraftContext;
import dev.emi.emi.api.recipe.handler.EmiRecipeHandler;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.PacketDistributor;

public class SummonerEmiHandler implements EmiRecipeHandler<SummonerMenu> {
   public EmiPlayerInventory getInventory(AbstractContainerScreen<SummonerMenu> screen) {
      return new EmiPlayerInventory(Minecraft.getInstance().player);
   }

   public boolean supportsRecipe(EmiRecipe recipe) {
      return recipe.getCategory() == OccultismEmiPlugin.RITUAL_CATEGORY && recipe.getId() != null;
   }

   public boolean alwaysDisplaySupport(EmiRecipe recipe) {
      return true;
   }

   public boolean canCraft(EmiRecipe recipe, EmiCraftContext<SummonerMenu> context) {
      return decide(recipe, context).status() == RecipeTransfer.Status.OK;
   }

   public boolean craft(EmiRecipe recipe, EmiCraftContext<SummonerMenu> context) {
      RecipeTransfer.Outcome outcome = decide(recipe, context);
      if (outcome.status() != RecipeTransfer.Status.OK) {
         return false;
      }

      PacketDistributor.sendToServer(
         new SummonRequestPayload(((SummonerMenu)context.getScreenHandler()).containerId, outcome.target(), outcome.count(), false), new CustomPacketPayload[0]
      );
      if (context.getScreen() instanceof SummonerScreen screen) {
         screen.select(outcome.target());
      }

      return true;
   }

   public List<ClientTooltipComponent> getTooltip(EmiRecipe recipe, EmiCraftContext<SummonerMenu> context) {
      String key = switch (decide(recipe, context).status()) {
         case NOT_LISTED -> "jei.ae2.summoner.not_listed";
         case NOT_READY -> "jei.ae2.summoner.not_ready";
         default -> null;
      };
      return key == null ? List.of() : List.of(ClientTooltipComponent.create(Component.translatable(key).getVisualOrderText()));
   }

   private static RecipeTransfer.Outcome decide(EmiRecipe recipe, EmiCraftContext<SummonerMenu> context) {
      return RecipeTransfer.decide(((SummonerMenu)context.getScreenHandler()).entries(), recipe.getId(), context.getAmount() > 1);
   }
}
