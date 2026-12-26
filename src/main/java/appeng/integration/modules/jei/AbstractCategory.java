package appeng.integration.modules.jei;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;

abstract class AbstractCategory<T> implements IRecipeCategory<T> {
    protected static final int TEXT_COLOR = 0x7E7E7E;

    private final RecipeType<T> type;
    private final Component title;
    private final IDrawable icon;
    private final int width;
    private final int height;

    AbstractCategory(RecipeType<T> type, Component title, IDrawable icon, int width, int height) {
        this.type = type;
        this.title = title;
        this.icon = icon;
        this.width = width;
        this.height = height;
    }

    @Override
    public RecipeType<T> getRecipeType() {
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
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    protected static void drawCentered(GuiGraphics guiGraphics, Component text, int centerX, int y) {
        var font = Minecraft.getInstance().font;
        guiGraphics.drawString(font, text, centerX - font.width(text) / 2, y, TEXT_COLOR, false);
    }
}
