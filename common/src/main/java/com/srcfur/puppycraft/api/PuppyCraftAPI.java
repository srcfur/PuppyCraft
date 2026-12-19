package com.srcfur.puppycraft.api;

import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public abstract class PuppyCraftAPI {
    public abstract PuppyPlayer getPuppyPlayer(Player plr);
    public final int MATURITY_BABY = 0;
    public final int MATURITY_TODDLER = 3000;
    public final int MATURITY_KID = 7000;
    public final int MATURITY_TEEN = 13000;
    public final int MATURITY_ADULT = 18000;

    public boolean OnPlayerClicked(Player self, Player target, InteractionHand hand) {
        if(self.getItemInHand(hand) == ItemStack.EMPTY && getPuppyPlayer(self).canTakeCareOf(target) && !getPuppyPlayer(target).isBeingHeld()){
            PickUpLittle(getPuppyPlayer(self), getPuppyPlayer(target));
            return true;
        }
        return false;
    }

    public void LittleCarryCheck(Player little){
        if(little.isPassenger()){
            if(little.getVehicle() instanceof Player){
                Player cg = (Player) little.getVehicle();
                if(cg.getMainHandItem() != ItemStack.EMPTY){

                    getPuppyPlayer(little).setBeingHeld(Optional.empty());
                    little.stopRiding();

                    ((ServerLevel) cg.level()).getChunkSource()
                            .sendToTrackingPlayersAndSelf(cg, new ClientboundSetPassengersPacket(cg));
                }
            }else{
                getPuppyPlayer(little).setBeingHeld(Optional.empty());
            }
            return;
        }
        if(getPuppyPlayer(little).isBeingHeld())
            getPuppyPlayer(little).setBeingHeld(Optional.empty());
    }

    public static void PickUpLittle(PuppyPlayer cg, PuppyPlayer little){
        if(cg.getPlayer().level().isClientSide())
            return;
        little.getPlayer().sendSystemMessage(Component.empty()
                .append(cg.getPlayer().getName())
                .append(" scoops you up into their arms!"));
        little.setBeingHeld(Optional.of(cg.getPlayer()));
        little.getPlayer().startRiding(cg.getPlayer(), true, true);
        ((ServerLevel) cg.getPlayer().level()).getChunkSource()
                .sendToTrackingPlayersAndSelf(cg.getPlayer(), new ClientboundSetPassengersPacket(cg.getPlayer()));
    }
}
