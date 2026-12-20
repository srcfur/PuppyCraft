package com.srcfur.puppycraft.block.entity;

import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.block.PuppyCraftBlocks;
import com.srcfur.puppycraft.utility.BlockEntityHelper;
import com.srcfur.puppycraft.utility.BlockHelper;
import com.srcfur.puppycraft.utility.ItemHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class PuppyCraftBlockEntities {
    public static final BlockEntityHelper<DiaperBagEntity> DiaperBag = createHelper("diaperbag", DiaperBagEntity::new, List.of(PuppyCraftBlocks.DiaperBag));
    public static final BlockEntityHelper<CribEntity> Crib = createHelper("crib", CribEntity::new, List.of(
            PuppyCraftBlocks.WhiteCrib,
            PuppyCraftBlocks.OrangeCrib,
            PuppyCraftBlocks.MagentaCrib,
            PuppyCraftBlocks.LightBlueCrib,
            PuppyCraftBlocks.YellowCrib,
            PuppyCraftBlocks.LimeCrib,
            PuppyCraftBlocks.PinkCrib,
            PuppyCraftBlocks.GrayCrib,
            PuppyCraftBlocks.LightGrayCrib,
            PuppyCraftBlocks.CyanCrib,
            PuppyCraftBlocks.PurpleCrib,
            PuppyCraftBlocks.BlueCrib,
            PuppyCraftBlocks.BrownCrib,
            PuppyCraftBlocks.GreenCrib,
            PuppyCraftBlocks.RedCrib,
            PuppyCraftBlocks.BlackCrib));
    public static final BlockEntityHelper<DiaperPailEntity> DiaperPail = createHelper("diaperpail", DiaperPailEntity::new, List.of(PuppyCraftBlocks.DiaperPail));
    private static <R extends BlockEntity> BlockEntityHelper<R> createHelper(String name, BiFunction<BlockPos, BlockState, R> factory, List<BlockHelper<?>> blocks){
        return new BlockEntityHelper<>(Identifier.fromNamespaceAndPath(Constants.MOD_ID, name), factory, blocks);
    }
}
