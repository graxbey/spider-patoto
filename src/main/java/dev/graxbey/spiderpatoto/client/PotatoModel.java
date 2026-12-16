package dev.graxbey.spiderpatoto.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * The first Spider Patoto body mesh.
 *
 * The body is intentionally one cuboid: 2 skin pixels wide, 2 deep and
 * 3 high. Minecraft's model unit is 1/16 of a block, matching one texel
 * on the vanilla potato item palette, kept on a 16x16 pixel atlas.
 *
 * This class defines the mesh only; attaching it to the player renderer is
 * a separate client-rendering step.
 */
public final class PotatoModel extends EntityModel<EntityRenderState> {
    public static final int TEXTURE_WIDTH = 16;
    public static final int TEXTURE_HEIGHT = 16;

    public static final int WIDTH_PIXELS = 2;
    public static final int DEPTH_PIXELS = 3;
    public static final int HEIGHT_PIXELS = 2;
    public static final float BLOCK_UNITS_PER_PIXEL = 1.0F / 16.0F;

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath("spider_patoto", "potato"), "main");

    public PotatoModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();

        // Centered on X/Z; extends two pixels upward from the model origin.
        mesh.getRoot().addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(
                                -WIDTH_PIXELS / 2.0F,
                                -HEIGHT_PIXELS,
                                -DEPTH_PIXELS / 2.0F,
                                WIDTH_PIXELS,
                                HEIGHT_PIXELS,
                                DEPTH_PIXELS
                        ),
                net.minecraft.client.model.geom.PartPose.ZERO
        );

        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    @Override
    public void setupAnim(EntityRenderState state) {
        // The first version is deliberately static: no limbs or animation.
    }
}
