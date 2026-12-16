package dev.graxbey.spiderpatoto.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

/** A minimal 2x3x2-pixel potato prism. */
public final class PotatoModel extends EntityModel<LivingEntity> {
    public static final int TEXTURE_WIDTH = 16;
    public static final int TEXTURE_HEIGHT = 16;
    public static final int WIDTH_PIXELS = 2;
    public static final int DEPTH_PIXELS = 3;
    public static final int HEIGHT_PIXELS = 2;

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation("spider_patoto", "potato"), "main");

    public PotatoModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        mesh.getRoot().addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 0).addBox(
                        -WIDTH_PIXELS / 2.0F,
                        -HEIGHT_PIXELS,
                        -DEPTH_PIXELS / 2.0F,
                        WIDTH_PIXELS,
                        HEIGHT_PIXELS,
                        DEPTH_PIXELS
                ),
                PartPose.ZERO
        );
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    @Override
    public void setupAnim(LivingEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        // Intentionally static: the first potato body has no limbs or animation.
    }
}
