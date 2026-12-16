package dev.graxbey.spiderpatoto.client;

import dev.graxbey.spiderpatoto.SpiderPatoto;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Attaches the same potato body to both default and slim player skins. */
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
        for (String skinName : event.getSkins()) {
            PlayerRenderer renderer = event.getSkin(skinName);
            if (renderer == null) {
                continue;
            }
            renderer.getModel().setAllVisible(false);
            renderer.addLayer(new PotatoPlayerLayer(renderer, models));
        }
    }
}
