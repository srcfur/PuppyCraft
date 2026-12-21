package com.srcfur.puppycraft.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.item.diaper.DiaperModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.Optional;

public class DiaperRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    public final static int diaper_wetness_resolution = 5;
    private final static int diaper_soiled_resolution = 3;
    private final static float MIN_DROOP = 1;
    private final static float MAX_DROOP = 3;
    private static DiaperModel[] modelVariations = new DiaperModel[diaper_wetness_resolution];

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
                modelVariations[pcaa.GetDiaperWet()],
                state,                                   // render state
                poseStack,
                RenderTypes.entityTranslucent(texture.get()),
                packedLight,
                LivingEntityRenderer.getOverlayCoords(state, 0.0F),
                -1,                                      // color (white)
                null,                                    // sprite (none)
                state.outlineColor,
                null                                     // crumbling overlay
        );
        collector.order(1).submitModel(
                modelVariations[pcaa.GetDiaperWet()],
                state,                                   // render state
                poseStack,
                RenderTypes.entityTranslucent(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "textures/models/armor/neodiapers/urine" + pcaa.GetDiaperWet() + ".png")),
                packedLight,
                LivingEntityRenderer.getOverlayCoords(state, 0.0F),
                -1,                                      // color (white)
                null,                                    // sprite (none)
                state.outlineColor,
                null                                     // crumbling overlay
        );

        poseStack.popPose();
    }

    public static void GenerateDiaperModels(){
        for(int i = 0; i < diaper_wetness_resolution; i++){
            modelVariations[i] = new DiaperModel(MIN_DROOP + (MAX_DROOP - MIN_DROOP) * ((float)i / (diaper_wetness_resolution - 1)));
        }
    }
}
