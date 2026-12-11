package com.minelittlepony.common.client.gui;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.platform.cursor.CursorType;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.resources.Identifier;

public interface GuiGraphicsUtil {
    /**
     * Returns a copy of the provided extractor with a changed mouse position
     *
     * @implNote This method returns a new extractor that maintains its own pose and scissor stack separate from the main one.
     */
    static GuiGraphicsExtractor copyWithMouse(GuiGraphicsExtractor extractor, int mouseX, int mouseY) {
        return copyWithMouse(extractor, mouseX, mouseY, 0, 0);
    }

    /**
     * Returns a copy of the provided extractor with a changed mouse position
     *
     * @implNote This method returns a new extractor that maintains its own pose and scissor stack separate from the main one.
     */
    static GuiGraphicsExtractor copyWithMouse(GuiGraphicsExtractor extractor, int mouseX, int mouseY, int tooltipXOffset, int tooltipYOffset) {
        GuiGraphicsExtractor copy = new GuiGraphicsExtractor(Minecraft.getInstance(), extractor.guiRenderState, mouseX, mouseY) {
            @Override
            public void requestCursor(final CursorType cursorType) {
                super.requestCursor(cursorType);
                extractor.requestCursor(cursorType);
            }

            @Override
            public void tooltip(Font font, List<ClientTooltipComponent> lines, int xo, int yo, ClientTooltipPositioner positioner, @Nullable Identifier style, int linesBeforeExtraSpace) {
                super.tooltip(font, lines, xo + tooltipXOffset, yo + tooltipYOffset, positioner, style, linesBeforeExtraSpace);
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
