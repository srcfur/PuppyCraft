package com.srcfur.puppycraft.mixin.client;

import com.srcfur.puppycraft.runtimegen.RuntimeModels;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.client.resources.model.cuboid.CuboidModel;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Mixin(ModelManager.class)
public class ModelManagerMixin {
    @Inject(method = "loadBlockModels", at = @At("RETURN"), cancellable = true)
    private static void runtimemodels$addModels(
            ResourceManager manager, Executor executor,
            CallbackInfoReturnable<CompletableFuture<Map<Identifier, UnbakedModel>>> cir) {
        cir.setReturnValue(cir.getReturnValue().thenApply(loaded -> {
            Map<Identifier, UnbakedModel> result = new HashMap<>(loaded);
            RuntimeModels.models().forEach((id, json) -> {
                if (result.containsKey(id)) return;
                try {
                    result.put(id, CuboidModel.fromStream(new StringReader(json.get().toString())));
                } catch (RuntimeException e) {
                    System.err.println("Bad runtime model " + id + ": " + e.getMessage());
                }
            });
            return result;
        }));
    }
}