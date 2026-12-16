package dev.graxbey.spiderpatoto;

import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Spider Patoto entry point.
 *
 * Stage 1 foundation: shrink players through Minecraft's SCALE attribute.
 * Vanilla derives the entity dimensions and eye height from this attribute,
 * so the collision box and camera height follow the smaller body.
 */
@Mod(SpiderPatoto.MOD_ID)
public final class SpiderPatoto {
    public static final String MOD_ID = "spider_patoto";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final double POTATO_SCALE = 0.35D;

    public SpiderPatoto() {
        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("Spider Patoto loaded: potato scale is {}", POTATO_SCALE);
    }

    @SubscribeEvent
    public void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }

        if (event.getEntity() instanceof Player player) {
            AttributeInstance scale = player.getAttribute(Attributes.SCALE);
            if (scale != null && Math.abs(scale.getBaseValue() - POTATO_SCALE) > 0.0001D) {
                scale.setBaseValue(POTATO_SCALE);
            }
        }
    }
}
