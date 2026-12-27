package appeng.client.gui.implementations;

import java.util.function.LongConsumer;

import com.google.common.primitives.Longs;

import appeng.api.stacks.GenericStack;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.NumberEntryType;
import appeng.client.gui.me.common.ClientDisplaySlot;
import appeng.client.gui.widgets.NumberEntryWidget;
import appeng.client.gui.widgets.TabButton;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.ReplenisherMenu;

/**
 * Sub-screen of {@link ReplenisherScreen} to enter the amount to be stocked, which may be far larger than a stack.
 */
public class ReplenisherAmountScreen extends AESubScreen<ReplenisherMenu, ReplenisherScreen> {

    private static final long MAX_UNITS = 1_000_000_000_000L;

    private final NumberEntryWidget amount;
    private final long maxAmount;
    private final LongConsumer setter;

    public ReplenisherAmountScreen(ReplenisherScreen parent, GenericStack currentStack, LongConsumer setter) {
        super(parent, "/screens/set_processing_pattern_amount.json");

        this.setter = setter;
        this.maxAmount = MAX_UNITS * currentStack.what().getAmountPerUnit();

        widgets.addButton("save", GuiText.Set.text(), this::confirm);
        widgets.add("back", new TabButton(Icon.BACK, getMenu().getHost().getMainMenuIcon().getHoverName(),
                btn -> returnToParent()));

        this.amount = widgets.addNumberEntryWidget("amountToStock", NumberEntryType.of(currentStack.what()));
        this.amount.setLongValue(currentStack.amount());
        this.amount.setMaxValue(maxAmount);
        this.amount.setTextFieldStyle(style.getWidget("amountToStockInput"));
        this.amount.setMinValue(0);
        this.amount.setHideValidationIcon(true);
        this.amount.setOnConfirm(this::confirm);

        addClientSideSlot(new ClientDisplaySlot(currentStack), SlotSemantics.MACHINE_OUTPUT);
    }

    @Override
    protected void init() {
        super.init();

        // The screen JSON includes the toolbox, but we don't actually have a need for it here
        setSlotsHidden(SlotSemantics.TOOLBOX, true);
    }

    private void confirm() {
        this.amount.getLongValue().ifPresent(newAmount -> {
            setter.accept(Longs.constrainToRange(newAmount, 0, maxAmount));
            returnToParent();
        });
    }
}
