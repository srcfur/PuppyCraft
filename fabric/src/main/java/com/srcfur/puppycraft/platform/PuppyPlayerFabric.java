package com.srcfur.puppycraft.platform;

import com.srcfur.puppycraft.PuppyCraftCommon;
import com.srcfur.puppycraft.api.PuppyPlayer;
import com.srcfur.puppycraft.attachment.PuppyCraftAttachments;
import net.minecraft.world.entity.player.Player;

import java.util.*;

public class PuppyPlayerFabric extends PuppyPlayer {
    public PuppyPlayerFabric(Player plr) {
        super(plr);
    }

    @Override
    public void setIsCaretaker(boolean cg) {
        getPlayer().setAttached(PuppyCraftAttachments.IsCaregiver, cg);
    }

    @Override
    public boolean isCaretaker() {
        return getPlayer().getAttachedOrGet(PuppyCraftAttachments.IsCaregiver, ()->false);
    }

    @Override
    public void setBlacklistedCaretaker(Player plr, boolean state) {
        Set<UUID> idset = new HashSet<>(getPlayer().getAttachedOrElse(PuppyCraftAttachments.CaretakerBlacklist, List.of()));
        if(idset.contains(plr.getUUID()) != state){
            if(state){
                idset.add(plr.getUUID());
            }else{
                idset.remove(plr.getUUID());
            }
        }
        plr.setAttached(PuppyCraftAttachments.CaretakerBlacklist, idset.stream().toList());
    }

    @Override
    public Set<UUID> blacklistedCaretakers() {
        return new HashSet<>(getPlayer().getAttachedOrElse(PuppyCraftAttachments.CaretakerBlacklist, List.of()));
    }

    @Override
    public void setBeingHeld(Optional<Player> plr) {
        if(plr.isEmpty()){
            getPlayer().setAttached(PuppyCraftAttachments.IsBeingHeld, false);
            return;
        }
        getPlayer().setAttached(PuppyCraftAttachments.IsBeingHeld, true);
        getPlayer().setAttached(PuppyCraftAttachments.BeingHeldBy, plr.get().getUUID());
    }

    @Override
    public boolean isBeingHeld() {
        return getPlayer().getAttachedOrElse(PuppyCraftAttachments.IsBeingHeld, false);
    }

    @Override
    public void setBladder(int bladder) {
        getPlayer().setAttached(PuppyCraftAttachments.BladderSize, bladder);
    }

    @Override
    public int getBladder() {
        return getPlayer().getAttachedOrElse(PuppyCraftAttachments.Bladder, 0);
    }

    @Override
    public void setBowels(int bowels) {
        getPlayer().setAttached(PuppyCraftAttachments.Bowel, bowels);
    }

    @Override
    public int getBowels() {
        return getPlayer().getAttachedOrElse(PuppyCraftAttachments.Bowel, 0);
    }

    @Override
    public void setBladderSize(int bladderSize) {
        getPlayer().setAttached(PuppyCraftAttachments.BladderSize, bladderSize);
    }

    @Override
    public int getBladderSize() {
        return getPlayer().getAttachedOrElse(PuppyCraftAttachments.BladderSize, 300);
    }

    @Override
    public void setBowelSize(int bowelSize) {
        getPlayer().setAttached(PuppyCraftAttachments.BowelSize, bowelSize);
    }

    @Override
    public int getBowelSize() {
        return getPlayer().getAttachedOrElse(PuppyCraftAttachments.BowelSize, 600);
    }
}
