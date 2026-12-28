package appeng.blockentity.tiers;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.IManagedGridNode;
import appeng.api.stacks.AEItemKey;
import appeng.block.tiers.TieredProviderBlock;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.helpers.InterfaceLogic;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.tiers.CombinedConfigManager;
import appeng.helpers.tiers.ProviderGenericInventory;
import appeng.helpers.tiers.ProviderHost;
import appeng.helpers.tiers.ProviderPatternLogic;
import appeng.helpers.tiers.SharedGridNode;
import appeng.me.helpers.BlockEntityNodeListener;

public class TieredProviderBlockEntity extends PatternProviderBlockEntity implements ProviderHost {
    private static final IGridNodeListener<TieredProviderBlockEntity> NODE_LISTENER = new BlockEntityNodeListener<>() {
        @Override
        public void onGridChanged(TieredProviderBlockEntity nodeOwner, IGridNode node) {
            nodeOwner.interfaceLogic.gridChanged();
        }
    };

    private SharedGridNode patternNode;
    private final InterfaceLogic interfaceLogic;
    private final CombinedConfigManager config;
    private final ProviderGenericInventory genericInventory = new ProviderGenericInventory(this);

    public TieredProviderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        var interfaceNode = new SharedGridNode(getMainNode());
        this.interfaceLogic = new InterfaceLogic(interfaceNode, this, state.getBlock().asItem());
        SharedGridNode.combineTickers(getMainNode(), patternNode, interfaceNode);
        this.config = new CombinedConfigManager(getLogic().getConfigManager(), interfaceLogic.getConfigManager());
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
        return ((TieredProviderBlock) getBlockState().getBlock()).tier();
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
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        var tag = new CompoundTag();
        interfaceLogic.writeToNBT(tag, registries);
        data.put("interface", tag);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        interfaceLogic.readFromNBT(data.getCompound("interface"), registries);
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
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
    public AEItemKey getTerminalIcon() {
        return AEItemKey.of(getBlockState().getBlock());
    }

    @Override
    public ItemStack getMainMenuIcon() {
        return new ItemStack(getBlockState().getBlock());
    }
}
