package com.srcfur.puppycraft.item.diaper;

import com.srcfur.puppycraft.datacomponent.PuppyCraftDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class DiaperTrash extends Item {
    public DiaperTrash(Properties properties) {
        super(properties);
    }

    @Override
    public Component getName(ItemStack itemStack) {
        UsedDiaperData data = itemStack.getOrDefault(PuppyCraftDataComponents.UsedDiaperData.get(), new UsedDiaperData("NULL", "NOTHING", false, false, false));
        String flavoradditive = "";
        if(data.wasWet())
            flavoradditive = "wet";
        if(data.wasFull())
            flavoradditive = "full";
        if(data.wasSoiled())
            flavoradditive = "soil";
        if(data.wasWet() && data.wasSoiled())
            flavoradditive = "wetnsoil";
        if(data.wasFull() && data.wasSoiled())
            flavoradditive = "packed";
        return Component.empty()
                .append(Component.literal(data.lastusername()))
                .append(Component.translatable("puppycraft.flavor.olddiaper" + flavoradditive))
                .append(Component.literal(data.diaper()));
    }
}
