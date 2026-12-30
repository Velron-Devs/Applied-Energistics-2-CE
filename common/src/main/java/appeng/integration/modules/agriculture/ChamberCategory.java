package appeng.integration.modules.agriculture;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.ItemLike;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.core.localization.AgricultureText;

class ChamberCategory implements IRecipeCategory<ChamberDisplay> {
    private static final int WIDTH = 170;

    private final RecipeType<ChamberDisplay> type;
    private final Component title;
    private final IDrawable icon;
    private final boolean crop;

    ChamberCategory(IGuiHelper helper, RecipeType<ChamberDisplay> type, AgricultureText title, ItemLike machine) {
        this.type = type;
        this.title = title.text();
        this.icon = helper.createDrawableItemLike(machine);
        this.crop = title == AgricultureText.CropCategory;
    }

    @Override
    public RecipeType<ChamberDisplay> getRecipeType() {
        return type;
    }

    @Override
    public Component getTitle() {
        return title;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return 74;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, ChamberDisplay recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.CATALYST, 20, 30).addItemStack(recipe.input());

        int x = 86;
        for (var output : recipe.outputs()) {
            var slot = builder.addOutputSlot(x, 30);
            if (output.what() instanceof AEItemKey item) {
                slot.addItemStack(item.toStack((int) output.amount()));
            } else if (output.what() instanceof AEFluidKey fluid) {
                slot.addFluidStack(fluid.getFluid(), output.amount());
            }
            x += 20;
        }
    }

    @Override
    public void draw(ChamberDisplay recipe, IRecipeSlotsView slots, GuiGraphics guiGraphics, double mouseX,
            double mouseY) {
        text(guiGraphics, AgricultureText.PowerCost, 2);
        if (crop) {
            text(guiGraphics, AgricultureText.WaterCost, 12);
        }
        text(guiGraphics, AgricultureText.NotConsumed, 52);
        if (crop) {
            text(guiGraphics, AgricultureText.DropsAreExamples, 62);
        }
    }

    private static void text(GuiGraphics guiGraphics, AgricultureText text, int y) {
        var font = Minecraft.getInstance().font;
        var line = text.text();
        // Long translations get smaller, to stay inside
        var scale = Math.min(1, (WIDTH - 4F) / font.width(line));
        var pose = guiGraphics.pose();
        pose.pushPose();
        pose.translate(2, y, 0);
        pose.scale(scale, scale, 1);
        guiGraphics.drawString(font, line, 0, 0, 0x7E7E7E, false);
        pose.popPose();
    }
}
