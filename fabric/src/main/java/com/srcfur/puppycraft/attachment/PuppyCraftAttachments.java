package com.srcfur.puppycraft.attachment;

import com.mojang.serialization.Codec;
import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.PuppyCraftCommon;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.UUID;

public class PuppyCraftAttachments {
    public static AttachmentType<Boolean> IsCaregiver;
    public static AttachmentType<List<UUID>> CaretakerBlacklist;
    public static AttachmentType<UUID> BeingHeldBy;
    public static AttachmentType<Boolean> IsBeingHeld;

    public static AttachmentType<Integer> Bladder;
    public static AttachmentType<Integer> Bowel;
    public static AttachmentType<Integer> BladderSize;
    public static AttachmentType<Integer> BowelSize;

    public static void initialize(){
        IsCaregiver = AttachmentRegistry.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "iscaregiver"),
                builder->builder.initializer(()->false)
                        .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
                        .persistent(Codec.BOOL)
                        .copyOnDeath());
        IsBeingHeld = AttachmentRegistry.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "isbeingheld"),
                builder->builder.initializer(()->false)
                        .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
                        .persistent(Codec.BOOL)
                        .copyOnDeath());
        CaretakerBlacklist = AttachmentRegistry.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "caretakerblacklist"),
                builder->builder.initializer(()->List.of())
                        .persistent(UUIDUtil.CODEC.listOf())
                        .copyOnDeath());
        BeingHeldBy = AttachmentRegistry.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "beingheldby"),
                builder-> builder.initializer(()->UUID.randomUUID())
                        .persistent(UUIDUtil.CODEC));

        Bladder = RegisterInteger("bladder", 0);
        Bowel = RegisterInteger("bowels", 0);
        BladderSize = RegisterInteger("bladdersize", 300);
        BowelSize = RegisterInteger("bowelsize", 600);
    }
    private static AttachmentType<Integer> RegisterInteger(String name, int standard){
        return AttachmentRegistry.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, name),
                builder->builder.initializer(()->standard).persistent(Codec.INT).syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.all()));
    }
}
