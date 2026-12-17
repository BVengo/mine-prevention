package dev.bvengo.mineprevention.client.ui;

import dev.bvengo.mineprevention.client.render.ItemIconRenderer;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/** Shared item presentation, tooltip and narration. Consumers define the press action. */
public abstract class ItemIconButton extends AbstractButton {
    private static final int HOVER_COLOUR = 0x80FFFFFF;

    private final Minecraft minecraft;
    private final ItemStack itemStack;

    protected ItemIconButton(Minecraft minecraft, ItemStack itemStack, int size) {
        super(0, 0, size, size, Component.empty());
        this.minecraft = Objects.requireNonNull(minecraft, "minecraft");
        this.itemStack = Objects.requireNonNull(itemStack, "itemStack");
    }

    public ItemStack getItemStack() {
        return itemStack;
    }

    @Override
    //? if >=26.4 {
    public void extractContents(GuiGraphicsExtractor graphics) {
        int mouseX = graphics.mouseX();
        int mouseY = graphics.mouseY();
    //?} else {
    /*public void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    *///?}
        if (isHovered() || isFocused()) {
            graphics.fill(getX(), getY(), getRight(), getBottom(), HOVER_COLOUR);
        }

        ItemIconRenderer.draw(graphics, itemStack, getX(), getY(), Math.min(width, height),
                width / 2.0f - 8, height / 2.0f - 8);
        if (isHovered()) {
            graphics.setTooltipForNextFrame(minecraft.font, itemStack, mouseX, mouseY);
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        output.add(NarratedElementType.TITLE, Component.translatable("narration.item", itemStack.getHoverName()));
    }
}
