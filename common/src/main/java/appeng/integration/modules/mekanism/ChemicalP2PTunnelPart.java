package appeng.integration.modules.mekanism;

import java.util.List;

import mekanism.api.Action;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalHandler;

import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.core.AppEng;
import appeng.items.parts.PartModels;
import appeng.parts.p2p.CapabilityP2PTunnelPart;
import appeng.parts.p2p.P2PModels;

/**
 * Data generation loads this class without Mekanism, so its own fields and methods must not mention Mekanism types.
 */
public class ChemicalP2PTunnelPart extends CapabilityP2PTunnelPart<ChemicalP2PTunnelPart, IChemicalHandler> {

    private static final P2PModels MODELS = new P2PModels(AppEng.makeId("part/p2p/p2p_tunnel_chemical"));

    @PartModels
    public static List<IPartModel> getModels() {
        return MODELS.getModels();
    }

    public ChemicalP2PTunnelPart(IPartItem<?> partItem) {
        super(partItem, MekanismCapabilities.CHEMICAL_BLOCK);
        inputHandler = new InputChemicalHandler();
        outputHandler = new OutputChemicalHandler();
        emptyHandler = new NullChemicalHandler();
    }

    @Override
    public IPartModel getStaticModels() {
        return MODELS.getModel(this.isPowered(), this.isActive());
    }

    private class InputChemicalHandler implements IChemicalHandler {

        @Override
        public int getChemicalTanks() {
            return 1;
        }

        @Override
        public ChemicalStack getChemicalInTank(int tank) {
            return ChemicalStack.EMPTY;
        }

        @Override
        public void setChemicalInTank(int tank, ChemicalStack stack) {
        }

        @Override
        public long getChemicalTankCapacity(int tank) {
            return Integer.MAX_VALUE;
        }

        @Override
        public boolean isValid(int tank, ChemicalStack stack) {
            return true;
        }

        @Override
        public ChemicalStack insertChemical(int tank, ChemicalStack stack, Action action) {
            var outputTunnels = getOutputs().size();
            var amount = stack.getAmount();

            if (outputTunnels == 0 || stack.isEmpty()) {
                return stack;
            }

            var amountPerOutput = amount / outputTunnels;
            var overflow = amountPerOutput == 0L ? amount : amount % amountPerOutput;
            var total = 0L;

            for (var target : getOutputs()) {
                try (var capabilityGuard = target.getAdjacentCapability()) {
                    var output = capabilityGuard.get();
                    var toSend = amountPerOutput + overflow;
                    if (toSend <= 0) {
                        continue;
                    }

                    overflow = output.insertChemical(stack.copyWithAmount(toSend), action).getAmount();
                    total += toSend - overflow;
                }
            }

            if (action.execute()) {
                deductTransportCost(total, ChemicalKeyType.TYPE);
            }

            return stack.copyWithAmount(amount - total);
        }

        @Override
        public ChemicalStack extractChemical(int tank, long amount, Action action) {
            return ChemicalStack.EMPTY;
        }
    }

    private class OutputChemicalHandler implements IChemicalHandler {

        @Override
        public int getChemicalTanks() {
            try (var input = getInputCapability()) {
                return input.get().getChemicalTanks();
            }
        }

        @Override
        public ChemicalStack getChemicalInTank(int tank) {
            try (var input = getInputCapability()) {
                return input.get().getChemicalInTank(tank);
            }
        }

        // The output side can only extract
        @Override
        public void setChemicalInTank(int tank, ChemicalStack stack) {
        }

        @Override
        public long getChemicalTankCapacity(int tank) {
            try (var input = getInputCapability()) {
                return input.get().getChemicalTankCapacity(tank);
            }
        }

        @Override
        public boolean isValid(int tank, ChemicalStack stack) {
            try (var input = getInputCapability()) {
                return input.get().isValid(tank, stack);
            }
        }

        @Override
        public ChemicalStack insertChemical(int tank, ChemicalStack stack, Action action) {
            return stack;
        }

        @Override
        public ChemicalStack extractChemical(int tank, long amount, Action action) {
            try (var input = getInputCapability()) {
                var result = input.get().extractChemical(tank, amount, action);

                if (action.execute()) {
                    deductTransportCost(result.getAmount(), ChemicalKeyType.TYPE);
                }

                return result;
            }
        }
    }

    private static class NullChemicalHandler implements IChemicalHandler {
        @Override
        public int getChemicalTanks() {
            return 0;
        }

        @Override
        public ChemicalStack getChemicalInTank(int tank) {
            return ChemicalStack.EMPTY;
        }

        @Override
        public void setChemicalInTank(int tank, ChemicalStack stack) {
        }

        @Override
        public long getChemicalTankCapacity(int tank) {
            return 0;
        }

        @Override
        public boolean isValid(int tank, ChemicalStack stack) {
            return false;
        }

        @Override
        public ChemicalStack insertChemical(int tank, ChemicalStack stack, Action action) {
            return stack;
        }

        @Override
        public ChemicalStack extractChemical(int tank, long amount, Action action) {
            return ChemicalStack.EMPTY;
        }
    }
}
