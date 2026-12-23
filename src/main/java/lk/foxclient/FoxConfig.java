package lk.foxclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Small persistent configuration for FOX CLIENT. */
public final class FoxConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("fox-client.json");

    private boolean hudEnabled = true;
    private boolean showFps = true;
    private boolean showCoordinates = true;
    private boolean showPing = true;
    private boolean showKeystrokes = true;
    private int accentRed = 255;
    private int accentGreen = 132;
    private int accentBlue = 32;

    public static FoxConfig load() {
        try {
            if (Files.exists(FILE)) {
                FoxConfig loaded = GSON.fromJson(Files.readString(FILE), FoxConfig.class);
                if (loaded != null) return loaded;
            }
        } catch (IOException | RuntimeException exception) {
            FoxClient.LOGGER.warn("Could not read FOX CLIENT config; using defaults.", exception);
        }
        FoxConfig defaults = new FoxConfig();
        defaults.save();
        return defaults;
    }

    public void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(this));
        } catch (IOException exception) {
            FoxClient.LOGGER.error("Could not save FOX CLIENT config.", exception);
        }
    }

    public boolean isHudEnabled() { return hudEnabled; }
    public void setHudEnabled(boolean value) { hudEnabled = value; save(); }
    public boolean isShowFps() { return showFps; }
    public boolean isShowCoordinates() { return showCoordinates; }
    public boolean isShowPing() { return showPing; }
    public boolean isShowKeystrokes() { return showKeystrokes; }
    public int getAccentRed() { return accentRed; }
    public int getAccentGreen() { return accentGreen; }
    public int getAccentBlue() { return accentBlue; }
}
