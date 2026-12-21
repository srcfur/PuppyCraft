package com.srcfur.puppycraft.item;

import com.srcfur.puppycraft.PuppyCraftCommon;
import com.srcfur.puppycraft.api.PuppyPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class LaxativeCookie extends Item {
    public LaxativeCookie(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity entity) {
        if(entity instanceof Player){
            PuppyPlayer plr = PuppyPlayer.of((Player) entity);
            plr.setBowels(plr.getBowelSize() + 1);
            plr.setBladder(plr.getBladderSize() + 1);
        }
        return super.finishUsingItem(itemStack, level, entity);
    }
}
