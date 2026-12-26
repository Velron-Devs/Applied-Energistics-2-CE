package appeng.integration.modules.jei;

import java.util.ArrayList;
import java.util.List;

import com.google.common.base.Splitter;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;

import appeng.api.config.CondenserOutput;
import appeng.api.implementations.items.IStorageComponent;
import appeng.blockentity.misc.CondenserBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.localization.ButtonToolTips;
import appeng.integration.modules.emi.EmiText;

class CondenserCategory extends AbstractCategory<CondenserOutput> {
    static final RecipeType<CondenserOutput> TYPE = RecipeType.create(AppEng.MOD_ID, "condenser",
            CondenserOutput.class);

    private final IDrawable background;
    private final IDrawable progress;
    private final IDrawable trashButton;
    private final IDrawable slotIcon;
    private final IDrawable matterBallIcon;
    private final IDrawable singularityIcon;

    CondenserCategory(IGuiHelper helper) {
        super(TYPE, EmiText.CATEGORY_CONDENSER.text(), helper.createDrawableItemLike(AEBlocks.CONDENSER), 96, 48);
        var texture = AppEng.makeId("textures/guis/condenser.png");
        var states = AppEng.makeId("textures/guis/states.png");
        this.background = helper.createDrawable(texture, 48, 25, 96, 48);
        this.progress = helper.drawableBuilder(texture, 176, 0, 6, 18)
                .buildAnimated(40, IDrawableAnimated.StartDirection.BOTTOM, false);
        this.trashButton = helper.createDrawable(states, 241, 81, 14, 14);
        this.slotIcon = helper.createDrawable(states, 240, 240, 16, 16);
        this.matterBallIcon = helper.createDrawable(states, 16, 112, 14, 14);
        this.singularityIcon = helper.createDrawable(states, 32, 112, 14, 14);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, CondenserOutput type, IFocusGroup focuses) {
        builder.addOutputSlot(57, 27).addItemStack(getOutput(type));
        builder.addInputSlot(53, 1).addItemStacks(getViableStorageComponents(type));
    }

    @Override
    public void draw(CondenserOutput type, IRecipeSlotsView slots, GuiGraphics guiGraphics, double mouseX,
            double mouseY) {
        background.draw(guiGraphics, 0, 0);
        progress.draw(guiGraphics, 72, 0);
        trashButton.draw(guiGraphics, 4, 28);
        slotIcon.draw(guiGraphics, 80, 28);
        if (type == CondenserOutput.MATTER_BALLS) {
            matterBallIcon.draw(guiGraphics, 80, 28);
        } else if (type == CondenserOutput.SINGULARITY) {
            singularityIcon.draw(guiGraphics, 80, 28);
        }
    }

    @Override
    public void getTooltip(ITooltipBuilder tooltip, CondenserOutput type, IRecipeSlotsView slots, double mouseX,
            double mouseY) {
        if (mouseX < 80 || mouseX >= 96 || mouseY < 28 || mouseY >= 44) {
            return;
        }

        var key = switch (type) {
            case MATTER_BALLS -> ButtonToolTips.MatterBalls.getTranslationKey();
            case SINGULARITY -> ButtonToolTips.Singularity.getTranslationKey();
            default -> null;
        };
        if (key != null) {
            for (var line : Splitter.on("\n")
                    .split(Component.translatable(key, type.requiredPower).getString())) {
                tooltip.add(Component.literal(line));
            }
        }
    }

    private static ItemStack getOutput(CondenserOutput type) {
        return switch (type) {
            case MATTER_BALLS -> AEItems.MATTER_BALL.stack();
            case SINGULARITY -> AEItems.SINGULARITY.stack();
            default -> ItemStack.EMPTY;
        };
    }

    private static List<ItemStack> getViableStorageComponents(CondenserOutput output) {
        var result = new ArrayList<ItemStack>();
        addViableComponent(output, result, AEItems.CELL_COMPONENT_1K);
        addViableComponent(output, result, AEItems.CELL_COMPONENT_4K);
        addViableComponent(output, result, AEItems.CELL_COMPONENT_16K);
        addViableComponent(output, result, AEItems.CELL_COMPONENT_64K);
        addViableComponent(output, result, AEItems.CELL_COMPONENT_256K);
        for (var tier : AEItems.HIGH_TIERS) {
            addViableComponent(output, result, tier.component());
        }
        return result;
    }

    private static void addViableComponent(CondenserOutput output, List<ItemStack> result, ItemLike item) {
        var component = (IStorageComponent) item.asItem();
        double storage = component.getBytesLong(item.asItem().getDefaultInstance())
                * (double) CondenserBlockEntity.BYTE_MULTIPLIER;
        if (storage >= output.requiredPower) {
            result.add(item.asItem().getDefaultInstance());
        }
    }
}
