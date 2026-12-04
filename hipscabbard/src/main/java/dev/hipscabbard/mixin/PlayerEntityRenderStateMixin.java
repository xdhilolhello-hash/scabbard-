package dev.hipscabbard.mixin;

import dev.hipscabbard.ScabbardHolder;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PlayerEntityRenderState.class)
public class PlayerEntityRenderStateMixin implements ScabbardHolder {
    @Unique
    private final ItemRenderState hipscabbard$itemState = new ItemRenderState();
    @Unique
    private boolean hipscabbard$active;

    @Override
    public ItemRenderState hipscabbard$getItemState() {
        return this.hipscabbard$itemState;
    }

    @Override
    public boolean hipscabbard$isActive() {
        return this.hipscabbard$active;
    }

    @Override
    public void hipscabbard$setActive(boolean active) {
        this.hipscabbard$active = active;
    }
}
