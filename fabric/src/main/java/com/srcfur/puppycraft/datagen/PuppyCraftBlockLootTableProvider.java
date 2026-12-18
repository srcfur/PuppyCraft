package com.srcfur.puppycraft.datagen;

import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.block.PuppyCraftBlocks;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class PuppyCraftBlockLootTableProvider extends FabricBlockLootSubProvider {
    protected PuppyCraftBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        add(PuppyCraftBlocks.RawSalt.get(),
                LootTable.lootTable().withPool(applyExplosionCondition(PuppyCraftItems.RawSalt.get(), LootPool.lootPool()
                        .setRolls(new UniformGenerator(new ConstantValue(2), new ConstantValue(5)))
                        .add(LootItem.lootTableItem(PuppyCraftItems.RawSalt.get())))));
        for(int i = 0; i < DyeColor.values().length; i++){
            Block cribblock = registries.lookupOrThrow(BuiltInRegistries.BLOCK.key()).getOrThrow(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath(Constants.MOD_ID, DyeColor.values()[i].getName() + "_crib"))).value();
            Item cribitem = registries.lookupOrThrow(BuiltInRegistries.ITEM.key()).getOrThrow(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(Constants.MOD_ID, DyeColor.values()[i].getName() + "_crib"))).value();
            add(cribblock,
                    LootTable.lootTable().withPool(LootPool.lootPool().add(LootItem.lootTableItem(cribitem))));
        }
    }
    @Override
    public String getName() {
        return "blockloot";
    }
}
