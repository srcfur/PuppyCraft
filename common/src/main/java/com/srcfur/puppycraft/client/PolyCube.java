package com.srcfur.puppycraft.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import org.joml.Vector3fc;

import java.util.List;
import java.util.Set;

public class PolyCube extends ModelPart.Cube {
    private final ModelPart.Polygon[] polys;
    public PolyCube(List<ModelPart.Polygon> polyset) {
        super(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, 0, 0, Set.of());
        polys = polyset.toArray(new ModelPart.Polygon[0]);
    }
    @Override
    public void compile(PoseStack.Pose pose, VertexConsumer buffer, int light, int overlay, int color) {
        for (ModelPart.Polygon poly : polys) {
            Vector3fc n = poly.normal();
            for (ModelPart.Vertex v : poly.vertices()) {
                buffer.addVertex(pose, v.worldX(), v.worldY(), v.worldZ())
                        .setColor(color)
                        .setUv(v.u(), v.v())
                        .setOverlay(overlay)
                        .setLight(light)
                        .setNormal(pose, n.x(), n.y(), n.z());
            }
        }
    }
}
