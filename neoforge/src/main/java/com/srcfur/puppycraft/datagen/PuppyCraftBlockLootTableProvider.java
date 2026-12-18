package com.srcfur.puppycraft.datagen;


import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.block.PuppyCraftBlocks;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.HashSet;
import java.util.Set;

public class PuppyCraftBlockLootTableProvider extends BlockLootSubProvider {
    protected PuppyCraftBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }
    @Override
    protected void generate() {
        add(PuppyCraftBlocks.RawSalt.get(),
                block -> createMultipleOreDrops(PuppyCraftBlocks.RawSalt.get(), PuppyCraftItems.RawSalt.get(), 2, 5));
        for(int i = 0; i < DyeColor.values().length; i++){
            Block cribblock = registries.lookupOrThrow(BuiltInRegistries.BLOCK.key()).getOrThrow(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath(Constants.MOD_ID, DyeColor.values()[i].getName() + "_crib"))).value();
            Item cribitem = registries.lookupOrThrow(BuiltInRegistries.ITEM.key()).getOrThrow(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(Constants.MOD_ID, DyeColor.values()[i].getName() + "_crib"))).value();
            add(cribblock, createSingleItemTable(cribitem));
        }
    }
    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))));
    }
    @Override
    protected Iterable<Block> getKnownBlocks() {
        Set<Block> blocks = new HashSet<>();
        blocks.add(PuppyCraftBlocks.RawSalt.get());
        for(int i = 0; i < DyeColor.values().length; i++){
            Block cribblock = registries.lookupOrThrow(BuiltInRegistries.BLOCK.key()).getOrThrow(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath(Constants.MOD_ID, DyeColor.values()[i].getName() + "_crib"))).value();
            blocks.add(cribblock);
        }
        return blocks::iterator;
    }
}
