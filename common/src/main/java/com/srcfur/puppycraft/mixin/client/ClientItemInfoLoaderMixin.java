package com.srcfur.puppycraft.mixin.client;

import com.mojang.serialization.JsonOps;
import com.srcfur.puppycraft.runtimegen.RuntimeModels;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.resources.model.ClientItemInfoLoader;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Mixin(ClientItemInfoLoader.class)
public class ClientItemInfoLoaderMixin {
    @Inject(method = "scheduleLoad", at = @At("RETURN"), cancellable = true)
    private static void runtimemodels$addItems(
            ResourceManager manager, Executor executor,
            CallbackInfoReturnable<CompletableFuture<ClientItemInfoLoader.LoadedClientInfos>> cir) {
        cir.setReturnValue(cir.getReturnValue().thenApply(loaded -> {
            Map<Identifier, ClientItem> result = new HashMap<>(loaded.contents());
            RuntimeModels.items().forEach((id, json) -> {
                // Real resource pack files win over generated ones.
                if (result.containsKey(id)) return;
                ClientItem.CODEC.parse(JsonOps.INSTANCE, json.get())
                        .ifSuccess(item -> result.put(id, item))
                        .ifError(e -> System.err.println("Bad runtime item " + id + ": " + e.message()));
            });
            return new ClientItemInfoLoader.LoadedClientInfos(result);
        }));
    }
}