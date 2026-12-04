package dev.hipscabbard;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HipScabbardClient implements ClientModInitializer {
    public static final String MOD_ID = "hipscabbard";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        ScabbardConfig.get(); // creates the config file on first launch

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register(
                (entityType, entityRenderer, registrationHelper, context) -> {
                    if (entityRenderer instanceof PlayerEntityRenderer<?> playerRenderer) {
                        registrationHelper.register(new ScabbardFeatureRenderer(playerRenderer));
                    }
                });
    }
}
