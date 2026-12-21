package com.srcfur.puppycraft.item;

import com.srcfur.puppycraft.PuppyCraftCommon;
import com.srcfur.puppycraft.api.PuppyPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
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
            if(slot == EquipmentSlot.HEAD){
                if(plr.getBladder() > 0){
                    if(!level.isClientSide()){
                        plr.peeSelf();
                        plr.setBladder(0);
                    }
                    else if(lastTickThatHadLeakNotice < level.getGameTime() + 300 && level.getRandom().nextInt(10) > 7){
                        plr.getPlayer().sendOverlayMessage(Component.translatable("puppycraft.flavor.dribblepee" + level.getRandom().nextInt(5)));
                        lastTickThatHadLeakNotice = level.getGameTime();
                    }
                }
            }
        }
    }
}
