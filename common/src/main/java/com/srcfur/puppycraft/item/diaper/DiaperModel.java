package com.srcfur.puppycraft.item.diaper;

import com.srcfur.puppycraft.client.PolyCube;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.Direction;
import org.joml.*;

import java.lang.Math;
import java.util.*;

public class DiaperModel extends Model<LivingEntityRenderState> {
    private static float ptw(float pixels){
        return pixels / 2f;
    }
    private static final float WAIST_BUFFER = 0.2f; //The amount of space the diaper's wings sit off the waist!
    private static final float DIAPER_THICKNESS = 2.5f;
    private static final float DIAPER_WIDTH = 2.5f;
    private static final float DIAPER_LIP_HEIGHT = 7.5f;
    private static final float DIAPER_HEIGHT = 5;

    private static final float TEX_SIZE = 64;

    public DiaperModel(float Droop) {
        PolyCube diapercore = new PolyCube(Arrays.stream(createDiaperCore(Droop, 0.8f, 1, true, 3, 5)).toList());
        ModelPart.Polygon diaperface = new ModelPart.Polygon(new ModelPart.Vertex[]{
                new ModelPart.Vertex(-DIAPER_WIDTH, DIAPER_LIP_HEIGHT, -DIAPER_THICKNESS, 0, 0),
                new ModelPart.Vertex(DIAPER_WIDTH, DIAPER_LIP_HEIGHT, -DIAPER_THICKNESS, 1, 0),
                new ModelPart.Vertex(DIAPER_WIDTH, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, -DIAPER_THICKNESS, 1, 1),
                new ModelPart.Vertex(-DIAPER_WIDTH, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, -DIAPER_THICKNESS, 0, 1),
        }, 9, 0, 25, 15,
                64, 64, false, Direction.NORTH);
        ModelPart.Polygon diaperback = new ModelPart.Polygon(new ModelPart.Vertex[]{
                new ModelPart.Vertex(-DIAPER_WIDTH, DIAPER_LIP_HEIGHT, DIAPER_THICKNESS, 1, 0),
                new ModelPart.Vertex(DIAPER_WIDTH, DIAPER_LIP_HEIGHT, DIAPER_THICKNESS, 0, 0),
                new ModelPart.Vertex(DIAPER_WIDTH, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, DIAPER_THICKNESS, 0, 1),
                new ModelPart.Vertex(-DIAPER_WIDTH, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, DIAPER_THICKNESS, 1, 1),
        }, 9, 64, 25, 46,
                64, 64, false, Direction.SOUTH);

        PolyCube leftDiaperWing = generateWing(1, new float[] {
                26, 64, 30, 46,
                30, 46, 34, 64,
                30, 46, 34, 64,
                34, 15, 30, 0,
                26, 0, 30, 15
        });
        PolyCube rightDiaperWing = generateWing(-1, new float[] {
                26, 64, 30, 46,
                30, 46, 34, 64,
                30, 46, 34, 64,
                34, 15, 30, 0,
                26, 0, 30, 15
        });

        ModelPart diaper = new ModelPart(List.of(new PolyCube(List.of(diaperface, diaperback)), leftDiaperWing, rightDiaperWing, diapercore), Map.of());
        super(diaper, RenderTypes::entitySolid);
    }

    private static PolyCube generateWing(float xMult, float[] uvs){
        float WAIST_X = (4 + WAIST_BUFFER) * xMult;
        return new PolyCube(List.of(
                new ModelPart.Polygon(
                        new ModelPart.Vertex[]{
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT, 2 + WAIST_BUFFER, 0, 0),
                                new ModelPart.Vertex(DIAPER_WIDTH * xMult, DIAPER_LIP_HEIGHT, DIAPER_THICKNESS, 1,0 ),
                                new ModelPart.Vertex(DIAPER_WIDTH * xMult, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, DIAPER_THICKNESS, 1,1),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, 2 + WAIST_BUFFER, 0,1)
                        }, uvs[0], uvs[1], uvs[2], uvs[3], 64, 64, false, Direction.SOUTH),
                new ModelPart.Polygon(
                        new ModelPart.Vertex[]{
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, 0, 0, 0),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, 2 + WAIST_BUFFER, 1,0 ),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT, 2 + WAIST_BUFFER, 1,1),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT, 0, 0,1)
                        }, uvs[4], uvs[5], uvs[6], uvs[7], 64, 64, false, Direction.SOUTH),
                new ModelPart.Polygon(
                        new ModelPart.Vertex[]{
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, 0, 0, 0),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, 2 + WAIST_BUFFER, 1,0 ),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT, 2 + WAIST_BUFFER, 1,1),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT, 0, 0,1)
                        }, uvs[8], uvs[9], uvs[10], uvs[11], 64, 64, false, Direction.SOUTH),
                new ModelPart.Polygon(
                        new ModelPart.Vertex[]{
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, -2 - WAIST_BUFFER, 0, 0),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, 0, 1,0 ),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT, 0, 1,1),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT, -2 - WAIST_BUFFER, 0,1)
                        }, uvs[12], uvs[13], uvs[14], uvs[15], 64, 64, false, Direction.SOUTH),
                new ModelPart.Polygon(
                        new ModelPart.Vertex[]{
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT, -2 - WAIST_BUFFER, 0, 0),
                                new ModelPart.Vertex(DIAPER_WIDTH * xMult, DIAPER_LIP_HEIGHT, -DIAPER_THICKNESS, 1,0 ),
                                new ModelPart.Vertex(DIAPER_WIDTH * xMult, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, -DIAPER_THICKNESS, 1,1),
                                new ModelPart.Vertex(WAIST_X, DIAPER_LIP_HEIGHT + DIAPER_HEIGHT, -2 - WAIST_BUFFER, 0,1)
                        }, uvs[16], uvs[17], uvs[18], uvs[19], 64, 64, false, Direction.SOUTH)
        ));
    }

    private static ModelPart.Polygon[] createDiaperCore(float droop, float sideDroop,
                                                        float guardRise, boolean leakguards,
                                                        int segmentsX, int segmentsZ) {
        List<ModelPart.Polygon> polygons = new ArrayList<>();
        for (int i = 0; i < segmentsX; i++) {
            float tx0 = (float) i / segmentsX, tx1 = (float) (i + 1) / segmentsX;
            for (int j = 0; j < segmentsZ; j++) {
                float tz0 = (float) j / segmentsZ, tz1 = (float) (j + 1) / segmentsZ;
                float u0 = lerp(9, 25, tx0), u1 = lerp(9, 25, tx1);
                float v0 = lerp(16, 46, tz0), v1 = lerp(16, 46, tz1);

                polygons.add(quad(
                        corePoint(tx0, tz0, droop, sideDroop, u0, v0),
                        corePoint(tx1, tz0, droop, sideDroop, u1, v0),
                        corePoint(tx1, tz1, droop, sideDroop, u1, v1),
                        corePoint(tx0, tz1, droop, sideDroop, u0, v1)));
            }
        }

        if (leakguards) {
            addLeakguard(polygons, 1, droop, sideDroop, guardRise, segmentsX, segmentsZ);
            addLeakguard(polygons, -1, droop, sideDroop, guardRise, segmentsX, segmentsZ);
        }
        return polygons.toArray(new ModelPart.Polygon[0]);
    }

    private static void addLeakguard(List<ModelPart.Polygon> out, int side, float droop,
                                     float sideDroop, float rise, int segmentsX, int segments) {
        final float thickness = 0.3F;
        final float lean = 0.4F;

        final float texU0 = 9, texU1 = 13, texV0 = 16, texV1 = 46;

        float outer = DIAPER_WIDTH;
        float inner = outer - thickness;
        float blend = thickness / (2 * DIAPER_WIDTH / segmentsX);

        for (int j = 0; j < segments; j++) {
            float tz0 = (float) j / segments, tz1 = (float) (j + 1) / segments;
            float z0 = lerp(-DIAPER_THICKNESS, DIAPER_THICKNESS, tz0);
            float z1 = lerp(-DIAPER_THICKNESS, DIAPER_THICKNESS, tz1);
            float v0 = lerp(texV0, texV1, tz0), v1 = lerp(texV0, texV1, tz1);

            float edge0 = droopY(0, tz0, droop, sideDroop);
            float edge1 = droopY(0, tz1, droop, sideDroop);
            float in0 = lerp(edge0, droopY(1F / segmentsX, tz0, droop, sideDroop), blend);
            float in1 = lerp(edge1, droopY(1F / segmentsX, tz1, droop, sideDroop), blend);
            float top0 = DIAPER_LIP_HEIGHT + DIAPER_HEIGHT - rise * (float) Math.sin(Math.PI * tz0);
            float top1 = DIAPER_LIP_HEIGHT + DIAPER_HEIGHT - rise * (float) Math.sin(Math.PI * tz1);

            addSide(out, side,
                    vertex(side * outer, edge0, z0, texU0, v0),
                    vertex(side * outer, edge1, z1, texU0, v1),
                    vertex(side * (outer - lean), top1, z1, texU1, v1),
                    vertex(side * (outer - lean), top0, z0, texU1, v0));
            addSide(out, side,
                    vertex(side * inner, in0, z0, texU0, v0),
                    vertex(side * (inner - lean), top0, z0, texU1, v0),
                    vertex(side * (inner - lean), top1, z1, texU1, v1),
                    vertex(side * inner, in1, z1, texU0, v1));
            addSide(out, side,
                    vertex(side * (inner - lean), top0, z0, texU0, v0),
                    vertex(side * (outer - lean), top0, z0, texU1, v0),
                    vertex(side * (outer - lean), top1, z1, texU1, v1),
                    vertex(side * (inner - lean), top1, z1, texU0, v1));
        }
    }

    private static void addSide(List<ModelPart.Polygon> out, int side, ModelPart.Vertex a,
                                ModelPart.Vertex b, ModelPart.Vertex c, ModelPart.Vertex d) {
        out.add(side > 0 ? quad(a, b, c, d) : quad(d, c, b, a));
    }

    private static ModelPart.Polygon quad(ModelPart.Vertex a, ModelPart.Vertex b,
                                          ModelPart.Vertex c, ModelPart.Vertex d) {
        Vector3f first = new Vector3f(c.x() - a.x(), c.y() - a.y(), c.z() - a.z());
        Vector3f second = new Vector3f(d.x() - b.x(), d.y() - b.y(), d.z() - b.z());
        Vector3f normal = first.cross(second);
        if (normal.lengthSquared() > 1.0E-8F) {
            normal.normalize();
        } else {
            normal.set(0, -1, 0);
        }
        return new ModelPart.Polygon(new ModelPart.Vertex[]{a, b, c, d}, normal);
    }

    private static ModelPart.Vertex vertex(float x, float y, float z, float u, float v) {
        return new ModelPart.Vertex(x, y, z, u / TEX_SIZE, v / TEX_SIZE);
    }

    private static ModelPart.Vertex corePoint(float tx, float tz, float droop,
                                              float sideDroop, float u, float v) {
        return vertex(
                lerp(-DIAPER_WIDTH, DIAPER_WIDTH, tx),
                droopY(tx, tz, droop, sideDroop),
                lerp(-DIAPER_THICKNESS, DIAPER_THICKNESS, tz),
                u, v);
    }

    private static float droopY(float tx, float tz, float droop, float sideDroop) {
        float acrossX = sideDroop + (1 - sideDroop) * (float) Math.sin(Math.PI * tx);
        float alongZ = (float) Math.sin(Math.PI * tz);
        return DIAPER_LIP_HEIGHT + DIAPER_HEIGHT + droop * acrossX * alongZ;
    }

    private static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }


}
