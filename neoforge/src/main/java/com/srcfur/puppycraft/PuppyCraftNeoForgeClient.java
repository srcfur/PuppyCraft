package com.srcfur.puppycraft;

import com.srcfur.puppycraft.client.DiaperRenderLayer;
import com.srcfur.puppycraft.fluid.PuppyCraftFluids;
import com.srcfur.puppycraft.fluid.YouthFluid;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class PuppyCraftNeoForgeClient {
    public PuppyCraftNeoForgeClient(IEventBus bus){
        bus.addListener(PuppyCraftNeoForgeClient::onRegisterFluidModels);
        bus.addListener(PuppyCraftNeoForgeClient::addLayers);
        bus.addListener(PuppyCraftNeoForgeClient::onClientSetup);
        DiaperRenderLayer.GenerateDiaperModels();
    }
    static void onRegisterFluidModels(RegisterFluidModelsEvent event){
        event.register(YouthFluid.getModel(), PuppyCraftFluids.Youth.get(), PuppyCraftFluids.Flowing_Youth.get());
    }

    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (var skin : event.getSkins()) { // "default" and "slim"
            if (event.getPlayerRenderer(skin) instanceof AvatarRenderer<?> r) {
                r.addLayer(new DiaperRenderLayer(r));
            }
        }
    }
    public static void onClientSetup(FMLClientSetupEvent event) {
        Minecraft.getInstance().execute(PuppyCraftCommon::generateTexturesForCustomDiapers);
    }
}
