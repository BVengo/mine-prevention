package dev.bvengo.mineprevention.client.ui;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.network.chat.Component;

/** Centres a label horizontally and vertically in its bounds. */
public final class CenteredTextWidget extends StringWidget {
    public CenteredTextWidget(int x, int y, int width, int height, Component message, Font font) {
        super(x, y, width, height, message, font);
    }

    @Override
    //? if >=26.4 {
    public void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
    //?} else {
    /*public void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    *///?}
        int centreX = getX() + getWidth() / 2;
        int textY = getY() + (getHeight() - getFont().lineHeight) / 2;

        graphics.centeredText(getFont(), getMessage().getVisualOrderText(), centreX, textY, 0xFFFFFFFF);
    }
}
