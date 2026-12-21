package com.srcfur.puppycraft.runtimegen;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.resources.Identifier;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public final class RuntimeSprites {
    private static final Map<Identifier, Supplier<NativeImage>> SPRITES = new ConcurrentHashMap<>();

    public static void register(Identifier id, Supplier<NativeImage> image) {
        SPRITES.put(id, image);
    }

    public static Map<Identifier, Supplier<NativeImage>> all() {
        return new LinkedHashMap<>(SPRITES);
    }

    private RuntimeSprites() {}
}
