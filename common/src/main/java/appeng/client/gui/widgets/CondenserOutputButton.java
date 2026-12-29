package appeng.client.gui.widgets;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import appeng.api.config.CondenserOutput;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Icon;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.GuiText;
import appeng.recipes.condenser.CondenserRecipes;

/**
 * Shows the output the matter condenser is set to and switches to the next one, or the previous one on right-click.
 */
public class CondenserOutputButton extends IconButton {

    @Nullable
    private ResourceLocation selected;

    public CondenserOutputButton(Consumer<Boolean> cycle) {
        super(button -> cycle.accept(isRightClick()));
    }

    private static boolean isRightClick() {
        return Minecraft.getInstance().screen instanceof AEBaseScreen<?> screen && screen.isHandlingRightClick();
    }

    private boolean isMissing() {
        return selected != null && CondenserRecipes.get(Minecraft.getInstance().level, selected) == null;
    }

    public void set(@Nullable ResourceLocation selected) {
        this.selected = selected;
    }

    @Override
    protected Icon getIcon() {
        if (CondenserRecipes.MATTER_BALL.equals(selected)) {
            return Icon.CONDENSER_OUTPUT_MATTER_BALL;
        } else if (CondenserRecipes.SINGULARITY.equals(selected)) {
            return Icon.CONDENSER_OUTPUT_SINGULARITY;
        }
        return isMissing() ? Icon.INVALID : Icon.CONDENSER_OUTPUT_TRASH;
    }

    @Override
    @Nullable
    protected Item getItemOverlay() {
        if (CondenserRecipes.MATTER_BALL.equals(selected) || CondenserRecipes.SINGULARITY.equals(selected)) {
            return null;
        }
        var recipe = CondenserRecipes.get(Minecraft.getInstance().level, selected);
        return recipe == null ? null : recipe.result().getItem();
    }

    @Override
    public List<Component> getTooltipMessage() {
        var lines = new ArrayList<Component>();
        lines.add(ButtonToolTips.CondenserOutput.text());

        var recipe = CondenserRecipes.get(Minecraft.getInstance().level, selected);
        if (isMissing()) {
            lines.add(GuiText.CondenserMissingRecipe.text(selected.toString()));
        } else if (recipe == null) {
            lines.add(ButtonToolTips.Trash.text());
        } else if (CondenserRecipes.MATTER_BALL.equals(selected)) {
            addLines(lines, ButtonToolTips.MatterBalls.text(CondenserOutput.MATTER_BALLS.requiredPower),
                    recipe.requiredPower());
        } else if (CondenserRecipes.SINGULARITY.equals(selected)) {
            addLines(lines, ButtonToolTips.Singularity.text(CondenserOutput.SINGULARITY.requiredPower),
                    recipe.requiredPower());
        } else {
            lines.add(recipe.result().getHoverName());
            lines.add(GuiText.CondenserRequiredPower.text(recipe.requiredPower()));
        }
        return lines;
    }

    /**
     * The built-in descriptions name the configured amount. If a datapack changed it, show the recipe's amount instead.
     */
    private static void addLines(List<Component> lines, Component description, int requiredPower) {
        var parts = description.getString().split("\\n");
        lines.add(Component.literal(parts[0]));
        var configured = description.getString().contains(Integer.toString(requiredPower));
        if (configured && parts.length > 1) {
            lines.add(Component.literal(parts[1]));
        } else {
            lines.add(GuiText.CondenserRequiredPower.text(requiredPower));
        }
    }
}
