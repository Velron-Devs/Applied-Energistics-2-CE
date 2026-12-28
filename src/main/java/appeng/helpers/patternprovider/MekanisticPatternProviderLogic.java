package appeng.helpers.patternprovider;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.Actionable;
import appeng.api.config.LockCraftingMode;
import appeng.api.crafting.IPatternDetails;
import appeng.api.ids.AEComponents;
import appeng.api.implementations.blockentities.ICraftingMachine;
import appeng.api.networking.IManagedGridNode;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.PatternFaces;

/**
 * A pattern provider which inserts each input of a processing pattern through the machine face stored in the pattern.
 * Patterns without faces behave like in a normal pattern provider.
 */
public class MekanisticPatternProviderLogic extends PatternProviderLogic {
    private static final String NBT_FACED_SEND_LIST = "facedSendList";
    private static final String NBT_FACED_SEND_DIRECTION = "facedSendDirection";

    private record FacedStack(AEKey what, long amount, @Nullable Direction face) {
    }

    private final PatternProviderLogicHost host;
    private final IManagedGridNode mainNode;
    // Inputs which did not fit and still have to be delivered through their face
    private final List<FacedStack> facedSendList = new ArrayList<>();
    @Nullable
    private Direction facedSendDirection;
    // Indexed by push side * 6 + machine face
    private final PatternProviderTargetCache[] faceCaches = new PatternProviderTargetCache[36];

    public MekanisticPatternProviderLogic(IManagedGridNode mainNode, PatternProviderLogicHost host) {
        super(mainNode, host);
        this.host = host;
        this.mainNode = mainNode;
    }

    @Override
    public boolean pushPattern(IPatternDetails details, KeyCounter[] inputHolder) {
        if (!facedSendList.isEmpty()) {
            return false;
        }

        if (details instanceof AEProcessingPattern processing) {
            var faces = processing.getDefinition().get(AEComponents.PATTERN_FACES);
            if (faces != null && !faces.isEmpty()) {
                return pushFaced(processing, faces, inputHolder);
            }
        }

        return super.pushPattern(details, inputHolder);
    }

    private boolean pushFaced(AEProcessingPattern details, PatternFaces faces, KeyCounter[] inputHolder) {
        if (super.isBusy() || !mainNode.isActive() || !getAvailablePatterns().contains(details)
                || getCraftingLockedReason() != LockCraftingMode.NONE) {
            return false;
        }

        var be = host.getBlockEntity();
        var level = be.getLevel();
        var possibleSides = new ArrayList<Direction>();

        // Dedicated crafting machines first, exactly like the normal provider
        for (var direction : getActiveSides()) {
            var adjPos = be.getBlockPos().relative(direction);
            var adjBeSide = direction.getOpposite();

            var craftingMachine = ICraftingMachine.of(level, adjPos, adjBeSide);
            if (craftingMachine != null && craftingMachine.acceptsPlans()) {
                if (craftingMachine.pushPattern(details, inputHolder, adjBeSide)) {
                    onPushPatternSuccess(details);
                    return true;
                }
                continue;
            }

            possibleSides.add(direction);
        }

        if (!details.supportsPushInputsToExternalInventory()) {
            return false;
        }

        var inputs = assignFaces(details, faces, inputHolder);
        rearrangeRoundRobin(possibleSides);

        for (int i = 0; i < possibleSides.size(); ++i) {
            var direction = possibleSides.get(i);
            if (!canPush(direction, inputs)) {
                continue;
            }

            for (var input : inputs) {
                var target = findTarget(direction, input.face());
                var inserted = target == null ? 0 : target.insert(input.what(), input.amount(), Actionable.MODULATE);
                if (inserted < input.amount()) {
                    facedSendList.add(new FacedStack(input.what(), input.amount() - inserted, input.face()));
                }
            }

            onPushPatternSuccess(details);
            facedSendDirection = direction;
            sendFacedStacks();
            if (!facedSendList.isEmpty()) {
                mainNode.ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
            }
            advanceRoundRobin(i + 1);
            return true;
        }

        return false;
    }

    private boolean canPush(Direction direction, List<FacedStack> inputs) {
        for (var input : inputs) {
            // Every input needs a target on its own face
            var target = findTarget(direction, input.face());
            if (target == null || isBlocking() && target.containsPatternInput(getPatternInputs())
                    || target.insert(input.what(), input.amount(), Actionable.SIMULATE) == 0) {
                return false;
            }
        }
        return true;
    }

    // The pattern pushes its inputs in the order of its sparse inputs, possibly split up into several keys
    private static List<FacedStack> assignFaces(AEProcessingPattern details, PatternFaces faces,
            KeyCounter[] inputHolder) {
        var sparseInputs = details.getSparseInputs();
        var result = new ArrayList<FacedStack>();
        var position = new long[] { -1, 0 }; // sparse index, amount still missing there

        details.pushInputsToExternalInventory(inputHolder, (what, amount) -> {
            while (amount > 0) {
                if (position[1] <= 0) {
                    do {
                        position[0]++;
                    } while (position[0] < sparseInputs.size() && sparseInputs.get((int) position[0]) == null);
                    position[1] = position[0] < sparseInputs.size() ? sparseInputs.get((int) position[0]).amount()
                            : Long.MAX_VALUE;
                }
                var taken = Math.min(amount, position[1]);
                result.add(new FacedStack(what, taken, faces.get((int) position[0])));
                amount -= taken;
                position[1] -= taken;
            }
        });
        return result;
    }

    @Nullable
    private PatternProviderTarget findTarget(Direction side, @Nullable Direction face) {
        var machineFace = face != null ? face : side.getOpposite();
        var index = side.get3DDataValue() * 6 + machineFace.get3DDataValue();
        if (faceCaches[index] == null) {
            var be = host.getBlockEntity();
            faceCaches[index] = new PatternProviderTargetCache((ServerLevel) be.getLevel(),
                    be.getBlockPos().relative(side), machineFace, getActionSource());
        }
        return faceCaches[index].find();
    }

    private boolean sendFacedStacks() {
        if (facedSendDirection == null) {
            return false;
        }

        boolean didSomething = false;
        for (var it = facedSendList.listIterator(); it.hasNext();) {
            var stack = it.next();
            var target = findTarget(facedSendDirection, stack.face());
            if (target == null) {
                continue;
            }

            var inserted = target.insert(stack.what(), stack.amount(), Actionable.MODULATE);
            if (inserted >= stack.amount()) {
                it.remove();
                didSomething = true;
            } else if (inserted > 0) {
                it.set(new FacedStack(stack.what(), stack.amount() - inserted, stack.face()));
                didSomething = true;
            }
        }

        if (facedSendList.isEmpty()) {
            facedSendDirection = null;
        }

        return didSomething;
    }

    @Override
    public boolean isBusy() {
        return !facedSendList.isEmpty() || super.isBusy();
    }

    @Override
    boolean hasWorkToDo() {
        return !facedSendList.isEmpty() || super.hasWorkToDo();
    }

    @Override
    boolean doWork() {
        // Note: bitwise OR to avoid short-circuiting.
        return super.doWork() | sendFacedStacks();
    }

    @Override
    public void writeToNBT(CompoundTag tag, HolderLookup.Provider registries) {
        super.writeToNBT(tag, registries);

        var list = new ListTag();
        for (var stack : facedSendList) {
            var entry = GenericStack.writeTag(registries, new GenericStack(stack.what(), stack.amount()));
            entry.putInt("face", PatternFaces.toValue(stack.face()));
            list.add(entry);
        }
        tag.put(NBT_FACED_SEND_LIST, list);
        if (facedSendDirection != null) {
            tag.putByte(NBT_FACED_SEND_DIRECTION, (byte) facedSendDirection.get3DDataValue());
        }
    }

    @Override
    public void readFromNBT(CompoundTag tag, HolderLookup.Provider registries) {
        super.readFromNBT(tag, registries);

        facedSendList.clear();
        var list = tag.getList(NBT_FACED_SEND_LIST, Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            var entry = list.getCompound(i);
            var stack = GenericStack.readTag(registries, entry);
            if (stack != null) {
                facedSendList.add(new FacedStack(stack.what(), stack.amount(),
                        PatternFaces.direction(entry.getInt("face"))));
            }
        }
        facedSendDirection = tag.contains(NBT_FACED_SEND_DIRECTION)
                ? Direction.from3DDataValue(tag.getByte(NBT_FACED_SEND_DIRECTION))
                : null;
    }

    @Override
    public void addDrops(List<ItemStack> drops) {
        super.addDrops(drops);
        var be = host.getBlockEntity();
        for (var stack : facedSendList) {
            stack.what().addDrops(stack.amount(), drops, be.getLevel(), be.getBlockPos());
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        facedSendList.clear();
        facedSendDirection = null;
    }
}
