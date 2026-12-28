package appeng.api.integrations.occultism.jei;

import appeng.core.definitions.occult.ModRegistry;
import appeng.client.gui.occult.SummonerScreen;
import appeng.menu.occult.SummonerMenu;
import appeng.core.network.occult.SummonRequestPayload;
import appeng.api.integrations.occultism.summoner.RecipeTransfer;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.klikli_dev.occultism.integration.jei.impl.JeiRecipeTypes;
import java.util.Optional;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

public class SummonerTransferHandler implements IRecipeTransferHandler<SummonerMenu, RecipeHolder<RitualRecipe>> {
   private final IRecipeTransferHandlerHelper helper;

   public SummonerTransferHandler(IRecipeTransferHandlerHelper helper) {
      this.helper = helper;
   }

   public Class<? extends SummonerMenu> getContainerClass() {
      return SummonerMenu.class;
   }

   public Optional<MenuType<SummonerMenu>> getMenuType() {
      return Optional.of((MenuType<SummonerMenu>)ModRegistry.SUMMONER_MENU.get());
   }

   public RecipeType<RecipeHolder<RitualRecipe>> getRecipeType() {
      return JeiRecipeTypes.RITUAL;
   }

   @Nullable
   public IRecipeTransferError transferRecipe(
      SummonerMenu menu, RecipeHolder<RitualRecipe> recipe, IRecipeSlotsView slots, Player player, boolean maxTransfer, boolean doTransfer
   ) {
      RecipeTransfer.Outcome outcome = RecipeTransfer.decide(menu.entries(), recipe.id(), maxTransfer);
      switch (outcome.status()) {
         case NOT_LISTED:
            return this.helper.createUserErrorWithTooltip(Component.translatable("jei.ae2.summoner.not_listed"));
         case NOT_READY:
            return this.helper.createUserErrorWithTooltip(Component.translatable("jei.ae2.summoner.not_ready"));
         default:
            if (doTransfer) {
               PacketDistributor.sendToServer(new SummonRequestPayload(menu.containerId, outcome.target(), outcome.count(), false), new CustomPacketPayload[0]);
               if (Minecraft.getInstance().screen instanceof SummonerScreen screen) {
                  screen.select(outcome.target());
               }
            }

            return null;
      }
   }
}
