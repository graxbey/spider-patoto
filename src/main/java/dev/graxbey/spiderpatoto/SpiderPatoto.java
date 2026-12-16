package dev.graxbey.spiderpatoto;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main entry point for Spider Patoto.
 *
 * Stage 1 prototype: applies a reduced scale to every player.
 * The potato appearance, camera tuning and custom movement are separate
 * follow-up tasks and are not implemented by this prototype yet.
 */
public final class SpiderPatoto implements ModInitializer {
    public static final String MOD_ID = "spider_patoto";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final double POTATO_SCALE = 0.35D;

    @Override
    public void onInitialize() {
        LOGGER.info("Spider Patoto is waking up...");

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                AttributeInstance scale = player.getAttribute(Attributes.SCALE);

                if (scale != null && Math.abs(scale.getBaseValue() - POTATO_SCALE) > 0.0001D) {
                    scale.setBaseValue(POTATO_SCALE);
                }
            }
        });
    }
}
