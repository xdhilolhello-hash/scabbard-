package dev.hipscabbard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Config at .minecraft/config/hipscabbard.json. It is re-read automatically
 * (checked about once per second) so you can tune the pose while the game runs.
 * Offsets are in model pixels (16 = 1 block), rotations in degrees.
 */
public final class ScabbardConfig {
    public boolean enabled = true;
    /** "left" or "right" hip. */
    public String side = "left";
    public float offsetX = 8.5f;
    public float offsetY = 14.0f;
    public float offsetZ = 1.0f;
    public float rotX = 0.0f;
    public float rotY = -90.0f;
    public float rotZ = 0.0f;
    public float scale = 0.7f;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("hipscabbard.json");
    private static ScabbardConfig current = new ScabbardConfig();
    private static long lastCheck = 0L;
    private static long lastModified = -1L;

    public static ScabbardConfig get() {
        long now = System.currentTimeMillis();
        if (now - lastCheck > 1000L) {
            lastCheck = now;
            reloadIfChanged();
        }
        return current;
    }

    public boolean isRight() {
        return "right".equalsIgnoreCase(side);
    }

    private static void reloadIfChanged() {
        try {
            if (!Files.exists(PATH)) {
                Files.writeString(PATH, GSON.toJson(new ScabbardConfig()));
            }
            long modified = Files.getLastModifiedTime(PATH).toMillis();
            if (modified == lastModified) {
                return;
            }
            lastModified = modified;
            try (Reader reader = Files.newBufferedReader(PATH)) {
                ScabbardConfig loaded = GSON.fromJson(reader, ScabbardConfig.class);
                if (loaded != null) {
                    current = loaded;
                }
            }
        } catch (Exception e) {
            HipScabbardClient.LOGGER.warn("Could not read {}: {}", PATH, e.toString());
        }
    }
}
