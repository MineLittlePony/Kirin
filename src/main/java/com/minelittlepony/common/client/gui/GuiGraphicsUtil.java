package com.minelittlepony.common.client.gui;

import com.mojang.blaze3d.platform.cursor.CursorType;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;

public interface GuiGraphicsUtil {
    /**
     * Returns a copy of the provided extractor with a changed mouse position
     *
     * @implNote This method returns a new extractor that maintains its own pose and scissor stack separate from the main one.
     */
    static GuiGraphicsExtractor copyWithMouse(GuiGraphicsExtractor extractor, int mouseX, int mouseY) {
        GuiGraphicsExtractor copy = new GuiGraphicsExtractor(Minecraft.getInstance(), extractor.guiRenderState, mouseX, mouseY) {
            @Override
            public void requestCursor(final CursorType cursorType) {
                super.requestCursor(cursorType);
                extractor.requestCursor(cursorType);
            }
        };
        copy.pose().set(extractor.pose());
        ScreenRectangle scissor = extractor.scissorStack.peek();
        if (scissor != null) {
            copy.scissorStack.push(scissor);
        }

        return copy;
    }
}
