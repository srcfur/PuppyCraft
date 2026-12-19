package com.srcfur.puppycraft.item;

import com.srcfur.badhygiene.BadHygieneCommon;
import com.srcfur.badhygiene.api.HygieneAPI;
import com.srcfur.puppycraft.PuppyCraftCommon;
import com.srcfur.puppycraft.api.PuppyPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class PiddlePantsPacifier extends Item {
    Long lastTickThatHadLeakNotice;
    public PiddlePantsPacifier(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);
        if(owner instanceof Player){
            PuppyPlayer plr = PuppyCraftCommon.API.getPuppyPlayer((Player) owner);
            if(plr.getPlayer().getInventory().getItem(103) == itemStack){
                if(plr.getHygiene().getBladder() > 0){
                    if(!level.isClientSide()){
                        if (!BadHygieneCommon.API.onPlayerPeedSelf(plr.getPlayer())) {
                            BadHygieneCommon.API.spawnUrinePuddleOnPlayer((ServerPlayer) plr.getPlayer());
                            plr.getHygiene().impactHygiene(-2);
                            plr.getHygiene().setBladderStain(true);
                        }
                        plr.getHygiene().setBladder(0);
                    }
                    else if(lastTickThatHadLeakNotice < level.getGameTime() + 300 && level.getRandom().nextInt(10) > 7 && level.getGameTime() % 20 == 0){
                        plr.getPlayer().sendOverlayMessage(Component.translatable("puppycraft.flavor.dribblepee" + level.getRandom().nextInt(5)));
                        lastTickThatHadLeakNotice = level.getGameTime();
                    }
                }
            }
        }
    }
}
