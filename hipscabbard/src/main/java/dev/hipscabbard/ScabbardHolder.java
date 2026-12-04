package dev.hipscabbard;

import net.minecraft.client.render.item.ItemRenderState;

/** Implemented onto PlayerEntityRenderState by a mixin. */
public interface ScabbardHolder {
    ItemRenderState hipscabbard$getItemState();

    boolean hipscabbard$isActive();

    void hipscabbard$setActive(boolean active);
}
