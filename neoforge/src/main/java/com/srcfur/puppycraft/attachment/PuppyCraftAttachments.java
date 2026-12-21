package com.srcfur.puppycraft.attachment;

import com.mojang.serialization.Codec;
import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.PuppyCraftCommon;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;
import java.util.UUID;

@Mod(Constants.MOD_ID)
public class PuppyCraftAttachments {
    public PuppyCraftAttachments(IEventBus bus){
        Attachments.register(bus);
    }
    public static final DeferredRegister<AttachmentType<?>> Attachments = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Constants.MOD_ID);
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> IsCaretaker = Attachments.register("caretaker",
            ()-> AttachmentType.<Boolean>builder(()->false).serialize(Codec.BOOL.fieldOf("caretaker")).sync(ByteBufCodecs.BOOL).copyOnDeath().build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<List<UUID>>> CaretakerBlacklist = Attachments.register("caretakerlist", ()-> AttachmentType.<List<UUID>>builder(()->List.of())
            .serialize(UUIDUtil.CODEC.listOf().fieldOf("caretakerlist")).copyOnDeath().build());

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<UUID>> BeingHeldBy = Attachments.register("caretakerholder", ()-> AttachmentType.<UUID>builder(UUID::randomUUID)
            .serialize(UUIDUtil.CODEC.fieldOf("caretakerholder")).sync(UUIDUtil.STREAM_CODEC).build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> IsBeingHeld = Attachments.register("isbeingheld", ()->
            AttachmentType.builder(()->false).serialize(Codec.BOOL.fieldOf("isbeingheld")).sync(ByteBufCodecs.BOOL).build());

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> Bladder = registerInteger("bladder", 0);
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> Bowels = registerInteger("bowels", 0);
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> BladderSize = registerInteger("bladdersize", 300);
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> BowelSize = registerInteger("bowelsize", 600);

    private static DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> registerInteger(String name, int standard){
        return Attachments.register(name, ()-> AttachmentType.<Integer>builder(()->standard).sync(ByteBufCodecs.INT).serialize(Codec.INT.fieldOf(name)).build());
    }
}
