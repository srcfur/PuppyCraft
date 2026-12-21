package com.srcfur.puppycraft.api;

import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.PuppyCraftCommon;
import com.srcfur.puppycraft.datacomponent.PuppyCraftDataComponents;
import com.srcfur.puppycraft.item.PuppyCraftItemTags;
import com.srcfur.puppycraft.item.diaper.DiaperItem;
import com.srcfur.puppycraft.item.diaper.UsedDiaperData;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public abstract class PuppyPlayer {
    private Player player;
    public PuppyPlayer(Player plr){
        player = plr;
    }
    public static PuppyPlayer of(Player plr){
        return PuppyCraftCommon.API.getPuppyPlayer(plr);
    }

    public abstract void setIsCaretaker(boolean cg);
    public abstract boolean isCaretaker();

    public abstract void setBlacklistedCaretaker(Player plr, boolean state);
    public abstract Set<UUID> blacklistedCaretakers();

    public abstract void setBeingHeld(Optional<Player> plr);
    public abstract boolean isBeingHeld();

    public abstract void setBladder(int bladder);
    public abstract int getBladder();
    public abstract void setBowels(int bowels);
    public abstract int getBowels();
    public abstract void setBladderSize(int bladderSize);
    public abstract int getBladderSize();
    public abstract void setBowelSize(int bowelSize);
    public abstract int getBowelSize();

    //Right now just sends system message, but we want a story log eventually :3
    public void postToStoryLog(Component message){
        getPlayer().sendSystemMessage(Component.empty().append(Component.translatable("puppycraft.dev.storyprefix").append(message)));
    }

    public boolean canTakeCareOf(Player little){
        return PuppyCraftCommon.API.getPuppyPlayer(little).canBeTakenCareOf(getPlayer()) && isCaretaker();
    }

    public boolean canBeTakenCareOf(Player carer){
        return !blacklistedCaretakers().contains(carer.getUUID()) && !isCaretaker();
    }

    public Player getPlayer(){
        return player;
    }
    public ItemStack getDiaper() {
        Player plr = player;
        ItemStack stack = plr.getItemBySlot(EquipmentSlot.LEGS);
        if(stack.is(PuppyCraftItemTags.DIAPERS) || stack.getItem() instanceof DiaperItem)
            return stack;
        return ItemStack.EMPTY;
    }
    public void setDiaper(ItemStack stack) {

    }
    public boolean peeSelf() {
        if(getDiaper().isEmpty()) return false;
        ItemStack diaper = getDiaper();
        diaper.setDamageValue(Math.min(diaper.getDamageValue() + getBladder(), diaper.getMaxDamage()));
        UsedDiaperData data = diaper.getOrDefault(PuppyCraftDataComponents.UsedDiaperData.get(), new UsedDiaperData("", "", false, false, false));
        diaper.set(PuppyCraftDataComponents.UsedDiaperData.get(), new UsedDiaperData(getPlayer().getGameProfile().name(), diaper.getItemName().getString(), true, data.wasSoiled(), diaper.getDamageValue() == diaper.getMaxDamage()));

        DiaperItem.DiaperData diaperdata = diaper.getOrDefault(PuppyCraftDataComponents.DiaperData.get(), DiaperItem.DEFAULT_DIAPER_DATA);
        int remainingUrine = getBladder() - diaperdata.UrineCapacity() + diaperdata.Urine();
        diaper.set(PuppyCraftDataComponents.DiaperData.get(), diaperdata.AddUrine(getBladder()));

        if(remainingUrine > 0){
            if(getBladder() > 5){
                postToStoryLog(Component.empty().append(diaper.getItemName()).append(Component.literal(" is full...")));
            }
            return true;
        }
        return false;
    }
    public boolean poopSelf(){
        if(getDiaper().isEmpty()) return false;
        ItemStack diaper = getDiaper();
        UsedDiaperData data = diaper.getOrDefault(PuppyCraftDataComponents.UsedDiaperData.get(), new UsedDiaperData("", "", false, false, false));
        diaper.set(PuppyCraftDataComponents.UsedDiaperData.get(), new UsedDiaperData(getPlayer().getGameProfile().name(), diaper.getItemName().getString(), data.wasWet(), true, data.wasFull()));



        for(Player player1 : player.level().players()){
            if(player1.position().distanceTo(player.position()) > 8) continue;
            PuppyCraftCommon.API.getPuppyPlayer(player1)
                    .postToStoryLog(Component.empty().append(player.getDisplayName()).append(" soils their ").append(diaper.getDisplayName()));
        }
        return true;
    }
    public BedwettingResult sleepBedwettingResult(Level level){
        PuppyCraftAPI api = PuppyCraftCommon.API;
        return BedwettingResult.DryNight;
    }

    public float getBladderFullness() {
        return (float)getBladder() / (float)getBladderSize();
    }
}
