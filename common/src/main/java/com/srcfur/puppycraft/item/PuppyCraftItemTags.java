package com.srcfur.puppycraft.item;

import com.srcfur.puppycraft.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class PuppyCraftItemTags {
    public static final TagKey<Item> DIAPERS = TagKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath(Constants.MOD_ID, "diapers")
    );
}
