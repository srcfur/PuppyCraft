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
    public void setMaturity(int maturity) {
        getPlayer().setAttached(PuppyCraftAttachments.Maturity, maturity);
    }

    @Override
    public int getMaturity() {
        return getPlayer().getAttachedOrGet(PuppyCraftAttachments.Maturity, ()-> PuppyCraftCommon.DefaultMaturity);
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
}
