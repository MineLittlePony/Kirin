package com.minelittlepony.common.client.gui.sprite;

import com.minelittlepony.common.client.gui.dimension.Bounds;
import com.minelittlepony.common.client.gui.dimension.IBounded;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface ISprite extends IBounded {

    ISprite EMPTY = (_, _, _, _) -> {};

    default void render(GuiGraphicsExtractor context, int x, int y) {
        render(context, x, y, 1);
    }

    void render(GuiGraphicsExtractor context, int x, int y, float alpha);

    @Override
    default Bounds getBounds() {
        return Bounds.empty();
    }

    @Override
    default void setBounds(Bounds bounds) {

    }
}
