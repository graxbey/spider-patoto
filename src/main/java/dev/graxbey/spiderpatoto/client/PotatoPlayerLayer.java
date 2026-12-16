package dev.graxbey.spiderpatoto.client;

import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayerParent;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.model.EntityModelSet;
import com.mojang.blaze3d.vertex.PoseStack;

/**
 * Renders the potato body in the normal player render pipeline.
 */
public final class PotatoPlayerLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath("spider_patoto", "textures/entity/potato.png");

    private final PotatoModel potatoModel;

    public PotatoPlayerLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent, EntityModelSet models) {
        super(parent);
        this.potatoModel = new PotatoModel(models.bakeLayer(PotatoModel.LAYER_LOCATION));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords,
                       AvatarRenderState state, float yRot, float xRot) {
        renderColoredCutoutModel(potatoModel, TEXTURE, poseStack, collector, lightCoords, state, -1, 0);
    }
}
