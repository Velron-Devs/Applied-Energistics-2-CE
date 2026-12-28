package appeng.api.integrations.occultism.jade;

import appeng.api.networking.IGridNode;
import appeng.block.occult.AbstractGridBlock;
import appeng.blockentity.occult.AbstractGridBlockEntity;
import appeng.block.occult.EtherealCableBlock;
import appeng.blockentity.occult.EtherealCableBlockEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Component.Serializer;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.config.IPluginConfig;

public class OccultaeJadePlugin implements IWailaPlugin {
   public void register(IWailaCommonRegistration registration) {
      registration.registerBlockDataProvider(OccultaeJadePlugin.StatusProvider.INSTANCE, AbstractGridBlockEntity.class);
      registration.registerBlockDataProvider(OccultaeJadePlugin.CableProvider.INSTANCE, EtherealCableBlockEntity.class);
   }

   public void registerClient(IWailaClientRegistration registration) {
      registration.registerBlockComponent(OccultaeJadePlugin.StatusProvider.INSTANCE, AbstractGridBlock.class);
      registration.registerBlockComponent(OccultaeJadePlugin.CableProvider.INSTANCE, EtherealCableBlock.class);
   }

   enum CableProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
      INSTANCE;

      private static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath("ae2", "occult_cable");

      public ResourceLocation getUid() {
         return UID;
      }

      public void appendServerData(CompoundTag data, BlockAccessor accessor) {
         if (accessor.getBlockEntity() instanceof EtherealCableBlockEntity cable && cable.getGridNode(null) != null) {
            IGridNode node = cable.getGridNode(null);
            data.putBoolean("ae2_cable_online", node.isActive());
            data.putInt("ae2_cable_used", node.getUsedChannels());
            data.putInt("ae2_cable_max", node.getMaxChannels());
         }
      }

      public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
         CompoundTag data = accessor.getServerData();
         if (data.contains("ae2_cable_max")) {
            tooltip.add(
               Component.translatable("message.ae2.cable.channels", new Object[]{data.getInt("ae2_cable_used"), data.getInt("ae2_cable_max")})
            );
            tooltip.add(Component.translatable(data.getBoolean("ae2_cable_online") ? "message.ae2.cable.online" : "message.ae2.cable.offline"));
         }
      }
   }

   enum StatusProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
      INSTANCE;

      private static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath("ae2", "occult_status");
      private static final String KEY = "ae2_status";

      public ResourceLocation getUid() {
         return UID;
      }

      public void appendServerData(CompoundTag data, BlockAccessor accessor) {
         if (accessor.getBlockEntity() instanceof AbstractGridBlockEntity be) {
            ListTag lines = new ListTag();

            for (Component line : be.jadeStatus()) {
               lines.add(StringTag.valueOf(Serializer.toJson(line, accessor.getLevel().registryAccess())));
            }

            data.put("ae2_status", lines);
         }
      }

      public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
         for (Tag line : accessor.getServerData().getList("ae2_status", 8)) {
            Component component = Serializer.fromJson(line.getAsString(), accessor.getLevel().registryAccess());
            if (component != null) {
               tooltip.add(component);
            }
         }
      }
   }
}
