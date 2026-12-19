package com.srcfur.puppycraft.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.srcfur.badhygiene.BadHygieneConstants;
import com.srcfur.badhygiene.client.BadHygieneAvatarAccess;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class PacifierRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    public PacifierRenderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords,
                       AvatarRenderState state, float yRot, float xRot) {
        if (state.isInvisible) return;
        if (!((PuppyCraftAvatarAccess)state).ShouldDrawPacifier()) return;

        collector.order(1).submitModel(
                getParentModel(),                          // already posed from the render state
                state,
                poseStack,
                RenderTypes.entityTranslucent(((PuppyCraftAvatarAccess)state).PacifierTexture()),    // alpha-blended
                lightCoords,
                OverlayTexture.NO_OVERLAY,
                -1,                                        // ARGB tint; use e.g. 0x80FFFFFF for 50% opacity overall
                null,                                      // no sprite
                state.outlineColor,
                null                                       // no crumbling overlay
        );
    }
}