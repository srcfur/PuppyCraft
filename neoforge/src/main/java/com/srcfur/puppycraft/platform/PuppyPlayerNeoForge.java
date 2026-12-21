package com.srcfur.puppycraft.platform;

import com.srcfur.puppycraft.api.PuppyPlayer;
import com.srcfur.puppycraft.attachment.PuppyCraftAttachments;
import net.minecraft.world.entity.player.Player;

import java.util.*;

public class PuppyPlayerNeoForge extends PuppyPlayer {
    public PuppyPlayerNeoForge(Player plr) {
        super(plr);
    }

    @Override
    public void setIsCaretaker(boolean cg) {
        getPlayer().setData(PuppyCraftAttachments.IsCaretaker, cg);
    }

    @Override
    public boolean isCaretaker() {
        return getPlayer().getData(PuppyCraftAttachments.IsCaretaker);
    }

    @Override
    public void setBlacklistedCaretaker(Player plr, boolean state) {
        Set<UUID> idset = new HashSet<>(getPlayer().getData(PuppyCraftAttachments.CaretakerBlacklist));
        if(idset.contains(plr.getUUID()) != state){
            if(state){
                idset.add(plr.getUUID());
            }else{
                idset.remove(plr.getUUID());
            }
        }
        plr.setData(PuppyCraftAttachments.CaretakerBlacklist, idset.stream().toList());
    }

    @Override
    public Set<UUID> blacklistedCaretakers() {
        return Set.copyOf(getPlayer().getData(PuppyCraftAttachments.CaretakerBlacklist));
    }

    @Override
    public void setBeingHeld(Optional<Player> plr) {
        if(plr.isEmpty()){
            getPlayer().setData(PuppyCraftAttachments.IsBeingHeld, false);
            return;
        }
        getPlayer().setData(PuppyCraftAttachments.IsBeingHeld, true);
        getPlayer().setData(PuppyCraftAttachments.BeingHeldBy, plr.get().getUUID());
    }

    @Override
    public boolean isBeingHeld() {
        return getPlayer().getData(PuppyCraftAttachments.IsBeingHeld);
    }

    @Override
    public void setBladder(int bladder) {
        getPlayer().setData(PuppyCraftAttachments.Bladder, bladder);
    }

    @Override
    public int getBladder() {
        return getPlayer().getData(PuppyCraftAttachments.Bladder);
    }

    @Override
    public void setBowels(int bowels) {
        getPlayer().setData(PuppyCraftAttachments.Bowels, bowels);
    }

    @Override
    public int getBowels() {
        return getPlayer().getData(PuppyCraftAttachments.Bowels);
    }

    @Override
    public void setBladderSize(int bladderSize) {
        getPlayer().setData(PuppyCraftAttachments.BladderSize, bladderSize);
    }

    @Override
    public int getBladderSize() {
        return getPlayer().getData(PuppyCraftAttachments.BladderSize);
    }

    @Override
    public void setBowelSize(int bowelSize) {
        getPlayer().setData(PuppyCraftAttachments.BowelSize, bowelSize);
    }

    @Override
    public int getBowelSize() {
        return getPlayer().getData(PuppyCraftAttachments.BowelSize);
    }

}
