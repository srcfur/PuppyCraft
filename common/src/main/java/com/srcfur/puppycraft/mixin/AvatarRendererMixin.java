package com.srcfur.puppycraft.mixin;

import com.srcfur.badhygiene.BadHygieneCommon;
import com.srcfur.badhygiene.client.BadHygieneAvatarAccess;
import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.client.PuppyCraftAvatarAccess;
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
            if(helmet.isEmpty()){
                ((PuppyCraftAvatarAccess)state).SetPacifierTexture(Optional.empty());
                return;
            }
            if(helmet.is(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "pacifiers")))){
                Identifier og = BuiltInRegistries.ITEM.getKey(helmet.getItem());
                ((PuppyCraftAvatarAccess)state).SetPacifierTexture(Optional.of(Identifier.fromNamespaceAndPath(og.getNamespace(), "entity/pacifiers/" + og.getPath())));
            }else{
                ((PuppyCraftAvatarAccess)state).SetPacifierTexture(Optional.empty());
            }
        }
    }
}