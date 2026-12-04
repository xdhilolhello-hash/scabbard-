package dev.hipscabbard.mixin;

import dev.hipscabbard.ScabbardExtractor;
import dev.hipscabbard.ScabbardHolder;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    @Inject(
            method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL")
    )
    private void hipscabbard$extract(LivingEntity entity, LivingEntityRenderState state, float tickProgress, CallbackInfo ci) {
        if (state instanceof ScabbardHolder holder) {
            ScabbardExtractor.extract(entity, holder);
        }
    }
}
