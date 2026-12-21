package com.srcfur.puppycraft.item.diaper;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.srcfur.puppycraft.datacomponent.PuppyCraftDataComponents;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class DiaperItem extends Item {

    public record DiaperData(int UrineCapacity, int FecesCapacity, int Urine, int Feces){
        public DiaperData(int UrineCapacity, int FecesCapacity) {
            this(UrineCapacity, FecesCapacity, 0, 0);
        }
        public DiaperData AddUrine(int urine){
            return new DiaperData(UrineCapacity, FecesCapacity, Math.min(Urine + urine, UrineCapacity), Feces);
        }
        public DiaperData AddFeces(int feces){
            return new DiaperData(UrineCapacity, FecesCapacity, Urine, Math.min(Feces + feces, FecesCapacity));
        }
    }

    //private static long lastDiaperChangeRequestTick = 0;
    public Identifier DiaperTexture;
    public DiaperFamilies Family;
    public DiaperItem(Identifier texture, DiaperFamilies family, Properties properties) {
        super(properties);
        DiaperTexture = texture;
        Family = family;
    }

    public static final Codec<UsedDiaperData> USED_DIAPER_DATA_CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.STRING.fieldOf("lastuser").forGetter(UsedDiaperData::lastusername),
                    Codec.STRING.fieldOf("diaper").forGetter(UsedDiaperData::diaper),
                    Codec.BOOL.fieldOf("waswet").forGetter(UsedDiaperData::wasWet),
                    Codec.BOOL.fieldOf("wassoiled").forGetter(UsedDiaperData::wasSoiled),
                    Codec.BOOL.fieldOf("wasfull").forGetter(UsedDiaperData::wasFull)).apply(instance, UsedDiaperData::new));

    public static final Codec<DiaperData> DIAPER_DATA_CODEC = RecordCodecBuilder.create(instance->
            instance.group(
                    Codec.INT.fieldOf("urine_capacity").forGetter(DiaperData::UrineCapacity),
                    Codec.INT.fieldOf("feces_capacity").forGetter(DiaperData::FecesCapacity),
                    Codec.INT.fieldOf("urine").forGetter(DiaperData::Urine),
                    Codec.INT.fieldOf("feces").forGetter(DiaperData::Feces)
            ).apply(instance, DiaperData::new));

    public static final StreamCodec<ByteBuf, UsedDiaperData> USED_DIAPER_DATA_STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, UsedDiaperData::lastusername,
            ByteBufCodecs.STRING_UTF8, UsedDiaperData::diaper,
            ByteBufCodecs.BOOL, UsedDiaperData::wasWet,
            ByteBufCodecs.BOOL, UsedDiaperData::wasSoiled,
            ByteBufCodecs.BOOL, UsedDiaperData::wasFull,
            UsedDiaperData::new
    );
    public static final StreamCodec<ByteBuf, DiaperData> DIAPER_DATA_STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, DiaperData::UrineCapacity,
            ByteBufCodecs.INT, DiaperData::FecesCapacity,
            ByteBufCodecs.INT, DiaperData::Urine,
            ByteBufCodecs.INT, DiaperData::Feces,
            DiaperData::new
    );
    public static final DiaperData DEFAULT_DIAPER_DATA = new DiaperData(0,0);

    @Override
    public void inventoryTick(@NonNull ItemStack itemStack, @NonNull ServerLevel level, @NonNull Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);
        if(owner instanceof Player plr && slot == null && itemStack.getDamageValue() > 0){
            Inventory inv = plr.getInventory();
            for (int i = 0; i < inv.getContainerSize(); i++) {
                if (inv.getItem(i) == itemStack) { // identity check: this is the exact stack being ticked
                    ItemStack trashstack = new ItemStack(PuppyCraftItems.DiaperTrash.get(), 1);
                    trashstack.set(PuppyCraftDataComponents.UsedDiaperData.get(),
                            itemStack.getOrDefault(PuppyCraftDataComponents.UsedDiaperData.get(), new UsedDiaperData("Nobody", "Pamper", false, false, false)));
                    inv.setItem(i, trashstack);
                    return;
                }
            }
        }
    }
}
