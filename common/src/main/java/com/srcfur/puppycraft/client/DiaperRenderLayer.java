package com.srcfur.puppycraft.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.srcfur.puppycraft.item.diaper.DiaperModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

public class DiaperRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private final DiaperModel model = new DiaperModel();

    public DiaperRenderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
        super(parent);
    }

    @Override
    public void submit(@NonNull PoseStack poseStack, @NonNull SubmitNodeCollector collector,
                       int packedLight, @NonNull AvatarRenderState state,
                       float yRot, float xRot) {
        // Only render if the player is "wearing" it (see step 5)
        // if (!shouldRender(state)) return;

        PuppyCraftAvatarAccess pcaa = ((PuppyCraftAvatarAccess) state);
        Optional<Identifier> texture = pcaa.DiaperTexture();

        if(texture.isEmpty())
            return;

        poseStack.pushPose();
        getParentModel().body.translateAndRotate(poseStack); // follow the torso

        collector.submitModel(
                model,
                state,                                   // render state
                poseStack,
                model.renderType(texture.get()),
                packedLight,
                LivingEntityRenderer.getOverlayCoords(state, 0.0F),
                -1,                                      // color (white)
                null,                                    // sprite (none)
                state.outlineColor,
                null                                     // crumbling overlay
        );

        poseStack.popPose();
    }
}
