package dev.hipscabbard;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;

public class ScabbardFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {

    public ScabbardFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
    }

    @Override
    public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                       PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (!(state instanceof ScabbardHolder holder) || !holder.hipscabbard$isActive()) {
            return;
        }

        ScabbardConfig config = ScabbardConfig.get();
        float sign = config.isRight() ? -1.0f : 1.0f; // model +x is the player's left

        matrices.push();

        // Follow the body (sneaking tilt, etc.). Same maths as ModelPart's own transform.
        ModelPart body = this.getContextModel().body;
        matrices.translate(body.originX / 16.0f, body.originY / 16.0f, body.originZ / 16.0f);
        if (body.pitch != 0.0f || body.yaw != 0.0f || body.roll != 0.0f) {
            matrices.multiply(new Quaternionf().rotationZYX(body.roll, body.yaw, body.pitch));
        }

        matrices.translate(sign * config.offsetX / 16.0f, config.offsetY / 16.0f, config.offsetZ / 16.0f);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(config.rotX));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(sign * config.rotY));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(sign * config.rotZ));
        matrices.scale(config.scale, config.scale, config.scale);

        holder.hipscabbard$getItemState().render(matrices, queue, light, OverlayTexture.DEFAULT_UV, 0);

        matrices.pop();
    }
}
