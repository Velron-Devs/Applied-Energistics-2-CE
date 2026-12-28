package appeng.parts.tiers;

import appeng.core.definitions.tiers.CraftingTier;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.IManagedGridNode;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.api.parts.PartModels;
import appeng.core.AppEng;
import appeng.helpers.InterfaceLogic;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.tiers.CombinedConfigManager;
import appeng.helpers.tiers.ProviderGenericInventory;
import appeng.helpers.tiers.ProviderHost;
import appeng.helpers.tiers.ProviderPatternLogic;
import appeng.helpers.tiers.SharedGridNode;
import appeng.items.tiers.TieredProviderPartItem;
import appeng.parts.AEBasePart;
import appeng.parts.PartModel;
import appeng.parts.crafting.PatternProviderPart;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class TieredProviderPart extends PatternProviderPart implements ProviderHost {
    private static final IGridNodeListener<TieredProviderPart> NODE_LISTENER = new AEBasePart.NodeListener<>() {
        @Override
        public void onGridChanged(TieredProviderPart nodeOwner, IGridNode node) {
            nodeOwner.interfaceLogic.gridChanged();
        }
    };

    private record Models(IPartModel off, IPartModel on, IPartModel hasChannel) {
    }

    private static final Map<CraftingTier, Models> TIER_MODELS = new EnumMap<>(CraftingTier.class);

    private SharedGridNode patternNode;
    private final InterfaceLogic interfaceLogic;
    private final CombinedConfigManager config;
    private final ProviderGenericInventory genericInventory = new ProviderGenericInventory(this);

    public TieredProviderPart(IPartItem<?> partItem) {
        super(partItem);
        var interfaceNode = new SharedGridNode(getMainNode());
        this.interfaceLogic = new InterfaceLogic(interfaceNode, this, partItem.asItem());
        SharedGridNode.combineTickers(getMainNode(), patternNode, interfaceNode);
        this.config = new CombinedConfigManager(getLogic().getConfigManager(), interfaceLogic.getConfigManager());
    }

    public static void registerModels(CraftingTier tier) {
            var base = AppEng.makeId("part/" + tier.id() + "_pattern_provider_base");
            var off = AppEng.makeId("part/interface_off");
            var on = AppEng.makeId("part/interface_on");
            var channel = AppEng.makeId("part/interface_has_channel");
            PartModels.registerModels(base, off, on, channel);
            TIER_MODELS.put(tier, new Models(new PartModel(base, off), new PartModel(base, on),
                    new PartModel(base, channel)));
    }

    @Override
    protected PatternProviderLogic createLogic() {
        patternNode = new SharedGridNode(getMainNode());
        return new ProviderPatternLogic(patternNode, this, tier().patterns());
    }

    @Override
    protected IManagedGridNode createMainNode() {
        return GridHelper.createManagedNode(this, NODE_LISTENER);
    }

    @Override
    public CraftingTier tier() {
        return ((TieredProviderPartItem) getPartItem()).tier();
    }

    @Override
    public InterfaceLogic getInterfaceLogic() {
        return interfaceLogic;
    }

    @Override
    public CombinedConfigManager combinedConfig() {
        return config;
    }

    public ProviderGenericInventory genericInventory() {
        return genericInventory;
    }

    @Override
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
        super.onMainNodeStateChanged(reason);
        if (getMainNode().hasGridBooted()) {
            interfaceLogic.notifyNeighbors();
        }
    }

    @Override
    public void writeToNBT(CompoundTag data, HolderLookup.Provider registries) {
        super.writeToNBT(data, registries);
        var tag = new CompoundTag();
        interfaceLogic.writeToNBT(tag, registries);
        data.put("interface", tag);
    }

    @Override
    public void readFromNBT(CompoundTag data, HolderLookup.Provider registries) {
        super.readFromNBT(data, registries);
        interfaceLogic.readFromNBT(data.getCompound("interface"), registries);
    }

    @Override
    public void addAdditionalDrops(List<ItemStack> drops, boolean wrenched) {
        super.addAdditionalDrops(drops, wrenched);
        interfaceLogic.addDrops(drops);
    }

    @Override
    public void clearContent() {
        super.clearContent();
        interfaceLogic.clearContent();
    }

    @Override
    public InternalInventory getSubInventory(ResourceLocation id) {
        return id.equals(UPGRADES) ? interfaceLogic.getUpgrades() : super.getSubInventory(id);
    }

    @Override
    public IPartModel getStaticModels() {
        var models = TIER_MODELS.get(tier());
        if (isActive() && isPowered()) {
            return models.hasChannel();
        }
        return isPowered() ? models.on() : models.off();
    }

    @Override
    public ItemStack getMainMenuIcon() {
        return new ItemStack(getPartItem());
    }
}
