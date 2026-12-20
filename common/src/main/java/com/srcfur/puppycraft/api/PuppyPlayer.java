package com.srcfur.puppycraft.api;

import com.srcfur.badhygiene.BadHygieneCommon;
import com.srcfur.badhygiene.api.AbstractHygienePlayer;
import com.srcfur.badhygiene.component.BadHygieneDataComponents;
import com.srcfur.badhygiene.effect.BadHygieneEffects;
import com.srcfur.puppycraft.PuppyCraftCommon;
import com.srcfur.puppycraft.datacomponent.PuppyCraftDataComponents;
import com.srcfur.puppycraft.item.diaper.DiaperData;
import com.srcfur.puppycraft.item.diaper.DiaperItem;
import eu.pb4.trinkets.api.TrinketSlotAccess;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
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

    public abstract void setMaturity(int maturity);
    public abstract int getMaturity();

    public abstract void setIsCaretaker(boolean cg);
    public abstract boolean isCaretaker();

    public abstract void setBlacklistedCaretaker(Player plr, boolean state);
    public abstract Set<UUID> blacklistedCaretakers();

    public abstract void setBeingHeld(Optional<Player> plr);
    public abstract boolean isBeingHeld();

    public boolean canTakeCareOf(Player little){
        return PuppyCraftCommon.API.getPuppyPlayer(little).canBeTakenCareOf(getPlayer()) && isCaretaker();
    }

    public boolean canBeTakenCareOf(Player carer){
        return !blacklistedCaretakers().contains(carer.getUUID()) && !isCaretaker();
    }

    public Player getPlayer(){
        return player;
    }
    public AbstractHygienePlayer getHygiene(){
        return BadHygieneCommon.API.getHygienePlayer(player);
    }
    public Optional<ItemStack> getDiaper() {
        Player plr = player;
        for(TrinketSlotAccess slot :
                TrinketsApi.getAttachment(player).allEquipped(true)){
            if(slot.get().getItem() instanceof DiaperItem)
                return Optional.of(slot.get());
        }
        return Optional.empty();
    }
    public boolean peeSelf(boolean affectMaturity){
        if(getHygiene().getBladder() > 5)
            impactMaturity(-75); //Base maturity loss relatively low
        if(getDiaper().isEmpty()) return false;
        if(getHygiene().getBladder() > 5)
            impactMaturity(-175); //Big babies obviously use their diapers :P
        ItemStack diaper = getDiaper().get();
        diaper.setDamageValue(Math.min(diaper.getDamageValue() + getHygiene().getBladder(), diaper.getMaxDamage()));
        DiaperData data = diaper.getOrDefault(PuppyCraftDataComponents.UsedDiaperData.get(), new DiaperData("", "", false, false, false));
        diaper.set(PuppyCraftDataComponents.UsedDiaperData.get(), new DiaperData(getPlayer().getGameProfile().name(), diaper.getItemName().getString(), true, data.wasSoiled(), diaper.getDamageValue() == diaper.getMaxDamage()));
        if(diaper.getDamageValue() == diaper.getMaxDamage() && getHygiene().getBladder() > 5)
            player.sendSystemMessage(Component.empty().append(diaper.getDisplayName()).append(Component.literal(" is full...")));
        else
            return true;
        return false;
    }
    public boolean poopSelf(){
        impactMaturity(-500); //Pooping yourself is kinda baby
        if(getDiaper().isEmpty()) return false;
        impactMaturity(-1000); //Big babies would fill their diapers!
        ItemStack diaper = getDiaper().get();
        diaper.set(BadHygieneDataComponents.Soiled.get(), true);
        getHygiene().impactHygiene(-1000);
        DiaperData data = diaper.getOrDefault(PuppyCraftDataComponents.UsedDiaperData.get(), new DiaperData("", "", false, false, false));
        diaper.set(PuppyCraftDataComponents.UsedDiaperData.get(), new DiaperData(getPlayer().getGameProfile().name(), diaper.getItemName().getString(), data.wasWet(), true, data.wasFull()));
        for(Player player1 : player.level().players()){
            if(player1.position().distanceTo(player.position()) > 8) continue;
            player1.sendSystemMessage(Component.empty().append(player.getDisplayName()).append(" soils their ").append(diaper.getDisplayName()));
        }
        return true;
    }
    public void impactMaturity(int score){
        if(isCaretaker())
            return; //Caretakers are considered mature, no matter what they do :3. (This also allows as a way for ab's to unenroll in this system!)
        setMaturity(Math.clamp(getMaturity() + score, PuppyCraftCommon.MinimumMaturity, PuppyCraftCommon.MaximumMaturity));
        if(score > 0 || getMaturity() > 10000)return;
        int inconduration = 1200;
        inconduration += (10 - getMaturity() / 1000) * 1200;
        player.addEffect(new MobEffectInstance(BadHygieneEffects.Incontinence, inconduration));
    }
    public BedwettingResult sleepBedwettingResult(Level level){
        PuppyCraftAPI api = PuppyCraftCommon.API;
        if(getHygiene().getBladderFullness() > 0.7f){
            if(getMaturity() < api.MATURITY_TEEN)
                return level.getRandom().nextInt(1, getMaturity() < api.MATURITY_TODDLER ? 7 : 10) > 5 ? BedwettingResult.HeavyWetter : BedwettingResult.QuietPee;
            else
                return BedwettingResult.FullBladderWakeUp;
        }
        if(getMaturity() > api.MATURITY_TEEN && getMaturity() < api.MATURITY_ADULT){
            if(level.getRandom().nextInt(1,10) > 7){
                return BedwettingResult.WetDream;
            }
        }
        if(getMaturity() < api.MATURITY_ADULT){
            if(level.getRandom().nextInt(1, 10) > (getMaturity() < api.MATURITY_TEEN ? 6 : 8)){
                return getMaturity() < api.MATURITY_KID ? BedwettingResult.QuietPee : BedwettingResult.WakeupWetting;
            }
        }
        return BedwettingResult.DryNight;
    }
}
