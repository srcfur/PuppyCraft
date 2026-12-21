package com.srcfur.puppycraft.mixin;

import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.api.PuppyPlayer;
import com.srcfur.puppycraft.client.DiaperRenderLayer;
import com.srcfur.puppycraft.client.PuppyCraftAvatarAccess;
import com.srcfur.puppycraft.datacomponent.PuppyCraftDataComponents;
import com.srcfur.puppycraft.item.diaper.DiaperItem;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
    @Inject(
            method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At("TAIL"))
    private void puppycraft$extract(Avatar avatar, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if(avatar instanceof Player){
            Player plr = (Player) avatar;
            ItemStack helmet = plr.getInventory().getItem(103);
            if(!helmet.isEmpty()){
                if(helmet.is(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "pacifiers")))){
                    Identifier og = BuiltInRegistries.ITEM.getKey(helmet.getItem());
                    ((PuppyCraftAvatarAccess)state).SetPacifierTexture(Optional.of(Identifier.fromNamespaceAndPath(og.getNamespace(), "entity/pacifiers/" + og.getPath())));
                }else{
                    ((PuppyCraftAvatarAccess)state).SetPacifierTexture(Optional.empty());
                }
            }else{
                ((PuppyCraftAvatarAccess)state).SetPacifierTexture(Optional.empty());
            }

            ItemStack diaper = PuppyPlayer.of(plr).getDiaper();
            ((PuppyCraftAvatarAccess)state).SetDiaperUse(0, 0);
            if(!diaper.isEmpty()){
                int version = 0;
                DiaperItem.DiaperData data = diaper.getOrDefault(PuppyCraftDataComponents.DiaperData.get(), DiaperItem.DEFAULT_DIAPER_DATA);
                try{
                    version = Math.min(data.Urine() / (data.UrineCapacity() / DiaperRenderLayer.diaper_wetness_resolution), DiaperRenderLayer.diaper_wetness_resolution - 1);
                }catch(Exception e){
                    //This exists so if it has 0 capacity, it doesn't crash the client!
                }
                ((PuppyCraftAvatarAccess)state).SetDiaperTexture(Optional.of(((DiaperItem)diaper.getItem()).DiaperTexture));
                ((PuppyCraftAvatarAccess)state).SetDiaperUse(version, 0);
            }else
                ((PuppyCraftAvatarAccess)state).SetDiaperTexture(Optional.empty());
        }
    }
}