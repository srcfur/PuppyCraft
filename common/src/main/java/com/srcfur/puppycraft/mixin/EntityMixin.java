package com.srcfur.puppycraft.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "getPassengerAttachmentPoint", at = @At("HEAD"), cancellable = true)
    private void puppycraft$carryOffset(Entity passenger, EntityDimensions dimensions, float scale,
                                        CallbackInfoReturnable<Vec3> cir) {
        Entity self = (Entity) (Object) this;
        if (!(self instanceof Player carrier) || !(passenger instanceof Player)) return;

        // local offset: x = right, y = up, z = forward (from the carrier's point of view)
        Vec3 local = new Vec3(0.0, dimensions.height() * 0.55, 0.6).scale(scale);

        // vanilla rotates attachment points by yaw; since we replace it, do it ourselves
        cir.setReturnValue(local.yRot(-carrier.yBodyRot * ((float) Math.PI / 180F)));
    }

    @Inject(method = "onPassengerTurned", at = @At("HEAD"))
    private void puppycraft$lockRiderBody(Entity passenger, CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (self instanceof Player carrier && passenger instanceof Player) {
            passenger.setYBodyRot(carrier.yBodyRot);
        }
    }
}