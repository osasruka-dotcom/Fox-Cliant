package lk.foxclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * FOX CLIENT entry point.
 *
 * This starter build intentionally contains no cheats, automation, packet
 * manipulation, anti-cheat bypasses, or gameplay advantages.
 */
public final class FoxClient implements ClientModInitializer {
    public static final String MOD_ID = "fox_client";
    public static final Logger LOGGER = LoggerFactory.getLogger("FOX CLIENT");

    private static FoxConfig config;

    @Override
    public void onInitializeClient() {
        config = FoxConfig.load();
        ClientTickEvents.END_CLIENT_TICK.register(FoxClient::onClientTick);
        LOGGER.info("FOX CLIENT v1.0 initialized. HUD enabled: {}", config.isHudEnabled());
    }

    private static void onClientTick(MinecraftClient client) {
        // Client-side update hook for future HUD modules.
        // Keep this lightweight; do not perform file I/O every tick.
    }

    public static FoxConfig config() {
        return config;
    }
}
