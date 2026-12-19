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
    public void setMaturity(int maturity) {
        getPlayer().setData(PuppyCraftAttachments.Maturity.get(), maturity);
    }

    @Override
    public int getMaturity() {
        return getPlayer().getData(PuppyCraftAttachments.Maturity.get());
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

}
