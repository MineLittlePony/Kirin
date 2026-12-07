package com.minelittlepony.common.client.gui;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.components.Updatable;
import net.minecraft.client.gui.components.events.GuiEventListener;

/**
 * @deprecated Use the vanilla alternative
 * @see net.minecraft.client.gui.components.Updatable
 */
@Deprecated
public interface ITickableElement extends GuiEventListener, Updatable {
    @Deprecated
    void tick();

    @Deprecated
    @Override
    default void update(DeltaTracker deltaTracker) {
        tick();
    }
}
