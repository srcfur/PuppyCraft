package com.srcfur.puppycraft.api;

import com.srcfur.badhygiene.component.BadHygieneDataComponents;
import com.srcfur.puppycraft.item.diaper.DiaperItem;
import eu.pb4.trinkets.api.TrinketAttachment;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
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
        if(getPuppyPlayer(self).canTakeCareOf(target) && !getPuppyPlayer(target).isBeingHeld()){
            if(self.getItemInHand(hand).isEmpty()){
                if(self.isCrouching()){
                    PickUpLittle(getPuppyPlayer(self), getPuppyPlayer(target));
                }else{
                    target.sendOverlayMessage(Component.translatable("puppycraft.cg.diaperchecked"));
                    self.sendOverlayMessage(CheckLittleDiaper(getPuppyPlayer(target)));
                }
                return true;
            }else{
                if(self.getItemInHand(hand).getItem() instanceof DiaperItem){
                    self.setItemInHand(hand, ChangeLittleDiaper(getPuppyPlayer(self), getPuppyPlayer(target), self.getItemInHand(hand)));
                    return true;
                }
            }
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

    ///Returns old diaper
    public ItemStack ChangeLittleDiaper(PuppyPlayer cg, PuppyPlayer little, ItemStack diaper){
        TrinketAttachment attachment = TrinketsApi.getAttachment(little.getPlayer());
        ItemStack stack = attachment.getInventory("legs/diaper").getItem(0).copy();
        attachment.getInventory("legs/diaper").setItem(0, diaper);

        boolean isWet = diaper.getDamageValue() > 0;
        boolean isSoiled = diaper.getOrDefault(BadHygieneDataComponents.Soiled.get(), false);
        MutableComponent message = Component.empty().append(cg.getPlayer().getDisplayName());

        if(isWet && isSoiled)
            message.append(Component.translatable("puppycraft.cg.changefull"));
        else if (isWet)
            message.append(Component.translatable("puppycraft.cg.changewet"));
        else if (isSoiled)
            message.append(Component.translatable("puppycraft.cg.changesoiled"));
        else
            message.append(Component.translatable("puppycraft.cg.changedry"));

        message.append(diaper.getDisplayName());

        little.getPlayer().sendOverlayMessage(message);

        return stack;
    }

    public Component CheckLittleDiaper(PuppyPlayer little){
        Optional<ItemStack> diaper = little.getDiaper();
        if(diaper.isEmpty())
            return Component.empty().append(little.getPlayer().getDisplayName()).append(Component.translatable("puppycraft.cg.hasnodiaperon"));
        boolean isWet = diaper.get().getDamageValue() > 0;
        boolean isSoiled = diaper.get().getOrDefault(BadHygieneDataComponents.Soiled.get(), false);

        if(isWet && isSoiled)
            return Component.empty().append(little.getPlayer().getDisplayName()).append(Component.translatable("puppycraft.cg.diaperwasfull"));
        else if (isWet)
            return Component.empty().append(little.getPlayer().getDisplayName()).append(Component.translatable("puppycraft.cg.diaperwaswet"));
        else if (isSoiled)
            return Component.empty().append(little.getPlayer().getDisplayName()).append(Component.translatable("puppycraft.cg.diaperwassoiled"));
        else
            return Component.empty().append(little.getPlayer().getDisplayName()).append(Component.translatable("puppycraft.cg.diaperwasdry"));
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
