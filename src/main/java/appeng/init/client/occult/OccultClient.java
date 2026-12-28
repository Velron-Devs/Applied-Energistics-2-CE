package appeng.init.client.occult;

import appeng.api.client.AEKeyRendering;
import appeng.api.client.StorageCellModels;
import appeng.core.definitions.occult.ModRegistry;
import appeng.helpers.occult.Ascension;
import appeng.block.occult.EtherealCableBlock;
import appeng.helpers.occult.ChamberTier;
import appeng.client.gui.occult.ConclaveScreen;
import appeng.client.render.occult.ConclaveThroneRenderer;
import appeng.client.render.occult.EtherealCableRenderer;
import appeng.client.gui.occult.MachineStatusScreen;
import appeng.client.render.occult.RitualChamberRenderer;
import appeng.client.gui.occult.RitualChamberScreen;
import appeng.client.gui.occult.RitualTerminalScreen;
import appeng.client.gui.occult.SoulReliquaryScreen;
import appeng.client.render.occult.SpiritMachineRenderer;
import appeng.client.gui.occult.SpiritMachineScreen;
import appeng.client.gui.occult.SummonerScreen;
import appeng.client.render.occult.ThirdEyeState;
import appeng.client.render.occult.model.DemonModel;
import appeng.client.render.occult.model.JsonModelLoader;
import appeng.helpers.occult.Demon;
import appeng.api.integrations.occultism.infusion.RitualInfusion;
import appeng.api.integrations.occultism.infusion.RitualInfusions;
import appeng.api.integrations.occultism.soul.SoulKey;
import appeng.client.render.occult.SoulKeyRenderHandler;
import appeng.api.integrations.occultism.soul.SoulKeyType;
import appeng.api.integrations.occultism.summoner.SummonRequestKey;
import appeng.client.render.occult.SummonRequestKeyRenderHandler;
import appeng.api.integrations.occultism.summoner.SummonRequestKeyType;
import com.klikli_dev.occultism.common.effect.ThirdEyeEffect;
import com.klikli_dev.occultism.registry.OccultismEffects;
import appeng.client.render.occult.AltarRangeView;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent.Post;
import net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterLayerDefinitions;
import net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers;
import net.neoforged.neoforge.client.event.ModelEvent.RegisterAdditional;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent.Block;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent.Item;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent.Pre;
import net.neoforged.neoforge.client.extensions.common.IClientMobEffectExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

public final class OccultClient {
   private static final ResourceLocation OCCULTISM_THIRD_EYE = ResourceLocation.fromNamespaceAndPath("occultism", "third_eye");
   private static final String OCCULTISM_THIRD_EYE_SHADER = "third_eye.json";

   private OccultClient() {
   }

   public static void init(IEventBus modBus) {
      modBus.addListener(OccultClient::registerScreens);
      modBus.addListener(OccultClient::registerClientExtensions);
      modBus.addListener(OccultClient::registerBlockTints);
      modBus.addListener(OccultClient::registerItemTints);
      modBus.addListener(OccultClient::registerLayers);
      modBus.addListener(OccultClient::registerCableModels);
      modBus.addListener(OccultClient::registerRenderers);
      modBus.addListener(OccultClient::onClientSetup);
      NeoForge.EVENT_BUS.addListener(OccultClient::trackThirdEye);
      NeoForge.EVENT_BUS.addListener(OccultClient::onRenderLayer);
      NeoForge.EVENT_BUS.addListener(OccultClient::onClientTick);
      NeoForge.EVENT_BUS.addListener(OccultClient::onItemTooltip);
      NeoForge.EVENT_BUS.register(AltarRangeView.class);
   }

   public static void registerScreens(RegisterMenuScreensEvent event) {
      event.register(ModRegistry.RITUAL_CHAMBER_MENU.get(), RitualChamberScreen::new);
      event.register(ModRegistry.SOUL_RELIQUARY_MENU.get(), SoulReliquaryScreen::new);
      event.register(ModRegistry.SUMMONER_MENU.get(), SummonerScreen::new);
      event.register(ModRegistry.RITUAL_TERMINAL_MENU.get(), RitualTerminalScreen::new);
      event.register(ModRegistry.SPIRIT_MACHINE_MENU.get(), SpiritMachineScreen::new);
      event.register(ModRegistry.MACHINE_STATUS_MENU.get(), MachineStatusScreen::new);
      event.register(ModRegistry.CONCLAVE_MENU.get(), ConclaveScreen::new);
   }

   public static void trackThirdEye(Post event) {
      LocalPlayer player = Minecraft.getInstance().player;
      ThirdEyeState.set(player != null && EtherealCableBlock.hasThirdEye(player));
   }

   public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
      ThirdEyeEffect eye = (ThirdEyeEffect)OccultismEffects.THIRD_EYE.get();
      if (!event.isMobEffectRegistered(eye)) {
         event.registerMobEffect(new IClientMobEffectExtensions() {
            public boolean isVisibleInInventory(MobEffectInstance instance) {
               return !RitualInfusions.isFromHelm(instance);
            }

            public boolean isVisibleInGui(MobEffectInstance instance) {
               return !RitualInfusions.isFromHelm(instance);
            }
         }, new MobEffect[]{eye});
      }
   }

   public static void onRenderLayer(Pre event) {
      LocalPlayer player = Minecraft.getInstance().player;
      if (event.getName().equals(OCCULTISM_THIRD_EYE) && player != null && RitualInfusions.wearsThirdEyeHelm(player)) {
         event.setCanceled(true);
      }
   }

   public static void onClientTick(Post event) {
      Minecraft minecraft = Minecraft.getInstance();
      LocalPlayer player = minecraft.player;
      if (player != null && RitualInfusions.wearsThirdEyeHelm(player)) {
         MobEffectInstance effect = player.getEffect(OccultismEffects.THIRD_EYE);
         PostChain chain = minecraft.gameRenderer.currentEffect();
         if (effect != null && RitualInfusions.isFromHelm(effect) && chain != null && chain.getName().endsWith("third_eye.json")) {
            minecraft.gameRenderer.shutdownEffect();
         }
      }
   }

   public static void registerBlockTints(Block event) {
      event.register(
         (state, level, pos, tintIndex) -> -13121840,
         new net.minecraft.world.level.block.Block[]{(net.minecraft.world.level.block.Block)ModRegistry.CHALK_GLYPH_ANIMA.get()}
      );
   }

   public static void registerItemTints(Item event) {
      event.register(
         (stack, layer) -> layer == 0 ? -13121840 : -1, new ItemLike[]{(ItemLike)ModRegistry.ANIMA_CHALK.get(), (ItemLike)ModRegistry.ANIMA_CHALK_IMPURE.get()}
      );
   }

   public static void onItemTooltip(ItemTooltipEvent event) {
      ChamberTier tier = Ascension.ofItem(event.getItemStack());
      if (tier != null && tier != ChamberTier.FOLIOT) {
         event.getToolTip().add(1, Ascension.line(tier));
      }

      RitualInfusion infusion = RitualInfusion.of(event.getItemStack());
      if (infusion != null) {
         event.getToolTip().add(1, infusion.title().copy().withColor(infusion.color()));
         event.getToolTip().add(2, infusion.description().copy().withStyle(ChatFormatting.GRAY));
         if (infusion.needsLink()) {
            GlobalPos link = (GlobalPos)event.getItemStack().get(ModRegistry.INFUSION_LINK.get());
            event.getToolTip()
               .add(
                  3,
                  link == null
                     ? Component.translatable("tooltip.ae2.infusion.unlinked").withStyle(ChatFormatting.RED)
                     : Component.translatable(
                           "tooltip.ae2.infusion.linked",
                           new Object[]{link.pos().getX(), link.pos().getY(), link.pos().getZ(), link.dimension().location().toString()}
                        )
                        .withStyle(ChatFormatting.DARK_AQUA)
               );
         }
      }

      if (event.getItemStack().is((net.minecraft.world.item.Item)ModRegistry.SPIRIT_GEODE_ITEM.get())) {
         event.getToolTip().add(Component.translatable("tooltip.ae2.spirit_geode", new Object[]{3}).withColor(-7408414));
      }
   }

   public static void registerLayers(RegisterLayerDefinitions event) {
      for (Demon demon : Demon.values()) {
         event.registerLayerDefinition(DemonModel.layer(demon), () -> JsonModelLoader.load(demon.id()));
      }
   }

   public static void registerCableModels(RegisterAdditional event) {
      event.register(EtherealCableRenderer.CENTER);
      event.register(EtherealCableRenderer.ARM);
      event.register(EtherealCableRenderer.CONNECTION);
      event.register(EtherealCableRenderer.DENSE_CENTER);
      event.register(EtherealCableRenderer.DENSE_ARM);
      event.register(EtherealCableRenderer.DENSE_CONNECTION);
   }

   public static void registerRenderers(RegisterRenderers event) {
      event.registerBlockEntityRenderer(ModRegistry.RITUAL_CHAMBER_BE.get(), RitualChamberRenderer::new);
      event.registerBlockEntityRenderer(ModRegistry.CONCLAVE_THRONE_BE.get(), ConclaveThroneRenderer::new);
      event.registerBlockEntityRenderer(ModRegistry.ETHEREAL_CABLE_BE.get(), EtherealCableRenderer::new);
      event.registerBlockEntityRenderer(ModRegistry.SPIRIT_MILL_BE.get(), SpiritMachineRenderer::new);
      event.registerBlockEntityRenderer(ModRegistry.SPIRIT_FURNACE_BE.get(), SpiritMachineRenderer::new);
      event.registerBlockEntityRenderer(ModRegistry.SPIRIT_CRYSTALLIZER_BE.get(), SpiritMachineRenderer::new);
      event.registerBlockEntityRenderer(ModRegistry.SPIRIT_TRADER_BE.get(), SpiritMachineRenderer::new);
   }

   public static void onClientSetup(FMLClientSetupEvent event) {
      event.enqueueWork(
         () -> {
            AEKeyRendering.register(SoulKeyType.INSTANCE, SoulKey.class, new SoulKeyRenderHandler());
            AEKeyRendering.register(SummonRequestKeyType.INSTANCE, SummonRequestKey.class, new SummonRequestKeyRenderHandler());
            ModRegistry.SOUL_CELLS
               .forEach(
                  (kb, cell) -> StorageCellModels.registerModel(
                     (ItemLike)cell.get(), ResourceLocation.fromNamespaceAndPath("ae2", "block/drive/cells/" + kb + "k_soul_cell")
                  )
               );
         }
      );
   }
}
