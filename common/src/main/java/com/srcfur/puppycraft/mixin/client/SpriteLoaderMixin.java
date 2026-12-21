package com.srcfur.puppycraft.mixin.client;

import com.srcfur.puppycraft.runtimegen.RuntimeSprites;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.SpriteLoader;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.metadata.animation.FrameSize;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.ArrayList;
import java.util.List;

@Mixin(SpriteLoader.class)
public class SpriteLoaderMixin {
    @Shadow
    @Final
    private Identifier location;

    @ModifyVariable(method = "stitch", at = @At("HEAD"), argsOnly = true)
    private List<SpriteContents> runtimemodels$addSprites(List<SpriteContents> sprites) {
        if (!TextureAtlas.LOCATION_ITEMS.equals(location)) return sprites;

        List<SpriteContents> result = new ArrayList<>(sprites);
        RuntimeSprites.all().forEach((id, supplier) -> {
            // A resource pack PNG with the same id wins.
            if (result.stream().anyMatch(s -> s.name().equals(id))) return;
            var image = supplier.get();
            result.add(new SpriteContents(id, new FrameSize(image.getWidth(), image.getHeight()), image));
        });
        return result;
    }
}