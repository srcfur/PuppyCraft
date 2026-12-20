package com.srcfur.puppycraft.item.diaper;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.srcfur.badhygiene.BadHygieneCommon;
import com.srcfur.badhygiene.component.BadHygieneDataComponents;
import com.srcfur.puppycraft.PuppyCraftCommon;
import com.srcfur.puppycraft.api.PuppyCraftAPI;
import com.srcfur.puppycraft.datacomponent.PuppyCraftDataComponents;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import eu.pb4.trinkets.api.TrinketSlotAccess;
import eu.pb4.trinkets.api.callback.TrinketCallback;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class DiaperItem extends Item implements TrinketCallback {
    private static long lastDiaperChangeRequestTick = 0;
    public String DiaperTexture;
    public DiaperFamilies Family;
    public DiaperItem(String texture, DiaperFamilies family, Properties properties) {
        super(properties);
        DiaperTexture = texture;
        Family = family;
    }

    public static final Codec<DiaperData> DIAPER_DATA_CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.STRING.fieldOf("lastuser").forGetter(DiaperData::lastusername),
                    Codec.STRING.fieldOf("diaper").forGetter(DiaperData::diaper),
                    Codec.BOOL.fieldOf("waswet").forGetter(DiaperData::wasWet),
                    Codec.BOOL.fieldOf("wassoiled").forGetter(DiaperData::wasSoiled),
                    Codec.BOOL.fieldOf("wasfull").forGetter(DiaperData::wasFull)).apply(instance, DiaperData::new));
    public static final StreamCodec<ByteBuf, DiaperData> DIAPER_DATA_STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, DiaperData::lastusername,
            ByteBufCodecs.STRING_UTF8, DiaperData::diaper,
            ByteBufCodecs.BOOL, DiaperData::wasWet,
            ByteBufCodecs.BOOL, DiaperData::wasSoiled,
            ByteBufCodecs.BOOL, DiaperData::wasFull,
            DiaperData::new
    );

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);
        if(owner instanceof Player && slot == null && itemStack.getDamageValue() > 0){
            Player plr = (Player) owner;
            Inventory inv = plr.getInventory();
            for (int i = 0; i < inv.getContainerSize(); i++) {
                if (inv.getItem(i) == itemStack) { // identity check: this is the exact stack being ticked
                    ItemStack trashstack = new ItemStack(PuppyCraftItems.DiaperTrash.get(), 1);
                    trashstack.set(PuppyCraftDataComponents.UsedDiaperData.get(),
                            itemStack.getOrDefault(PuppyCraftDataComponents.UsedDiaperData.get(), new DiaperData("Nobody", "Pamper", false, false, false)));
                    inv.setItem(i, trashstack);
                    return;
                }
            }
        }
    }

    //We do the below so that the normal soiling decay can take place!
    @Override
    public void tick(ItemStack stack, TrinketSlotAccess slot, LivingEntity entity) {
        TrinketCallback.super.tick(stack, slot, entity);
        if(!entity.level().isClientSide()){
            inventoryTick(stack, (ServerLevel) entity.level(), entity, null);
        };
        if(!(entity instanceof Player))return;
        Player plr = (Player) entity;
        if(plr.level().getGameTime() % 20 == 0 && stack.getOrDefault(BadHygieneDataComponents.Soiled.get(), false)){
            PuppyCraftCommon.API.getPuppyPlayer(plr).impactMaturity(-10);
            BadHygieneCommon.API.getHygienePlayer(plr).impactHygiene(-1);
            if(plr.level().isClientSide() && plr == Minecraft.getInstance().player && plr.level().getGameTime() - lastDiaperChangeRequestTick > 20 * 60 * 3){
                lastDiaperChangeRequestTick = plr.level().getGameTime();
                plr.sendSystemMessage(Component.literal("I should probably change my ").append(stack.getDisplayName()));
            }
        }
    }
}
