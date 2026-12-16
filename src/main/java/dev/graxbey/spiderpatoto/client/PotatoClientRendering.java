package dev.graxbey.spiderpatoto.client;

import dev.graxbey.spiderpatoto.SpiderPatoto;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Hooks the cuboid into both standard and slim player skin renderers.
 */
@Mod.EventBusSubscriber(modid = SpiderPatoto.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class PotatoClientRendering {
    private PotatoClientRendering() {
    }

    @SubscribeEvent
    public static void registerPotatoLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(PotatoModel.LAYER_LOCATION, PotatoModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void attachPotatoToPlayerRenderers(EntityRenderersEvent.AddLayers event) {
        EntityModelSet models = event.getEntityModels();

        for (PlayerModelType skinType : event.getSkins()) {
            AvatarRenderer<?> renderer = event.getPlayerRenderer(skinType);
            if (renderer == null) {
                continue;
            }

            // The potato is the whole body, so hide the vanilla humanoid mesh.
            renderer.getModel().root().visible = false;
            addLayer(renderer, models);
        }
    }

    private static <T extends net.minecraft.world.entity.Avatar & net.minecraft.client.entity.ClientAvatarEntity>
    void addLayer(AvatarRenderer<T> renderer, EntityModelSet models) {
        renderer.addLayer(new PotatoPlayerLayer(renderer, models));
    }
}
