package com.robertx22.library_of_exile.gui;

import com.robertx22.library_of_exile.main.Ref;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class HelpButton extends ImageButton {

    static ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(Ref.MODID, "textures/gui/spell_help.png");

    public HelpButton(int x, int y) {
        super(x, y, 20, 20, new WidgetSprites(ID, ID),
                action -> {

                });
        setTooltip(Tooltip.create(Component.literal("test button text")));

    }

    @Override
    public void renderWidget(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        super.renderWidget(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
    }


/*
    public boolean isInside(int x, int y) {
        return GuiUtils.isInRect(this.x, this.y, 20, 20, x, y);
    }

 */

    // todo
    /*
    @Override
    public void renderToolTip(GuiGraphics matrices, int mouseX, int mouseY) {
        if (isInside(mouseX, mouseY)) {
            GuiUtils.renderTooltip(matrices, tooltip, mouseX, mouseY);
        }
    }

     */
}
