package com.srcfur.puppycraft.block;

import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.fluid.PuppyCraftFluids;
import com.srcfur.puppycraft.utility.BlockHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

public class PuppyCraftBlocks {
    public static final BlockHelper<DiaperBagBlock> DiaperBag = createHelper("diaper_bag", ()->new DiaperBagBlock(ezKey("diaper_bag").noOcclusion()));
    public static final BlockHelper<PuppyPadBlock> PuppyPad = createHelper("puppy_pad", ()->new PuppyPadBlock(ezKey("puppy_pad").randomTicks().noOcclusion()));
    public static final BlockHelper<Block> RawSalt = createHelper("seasalt", ()->new Block(ezKey("seasalt").destroyTime(0.75f)));
    public static final BlockHelper<LiquidBlock> Youth = createHelper("youth", ()->new TransientLiquidBlock(PuppyCraftFluids.Youth.get(),
            BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).setId(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath(Constants.MOD_ID, "youth")))));

    public static final BlockHelper<BedBlock> WhiteCrib = createHelper("white_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("white_crib")));
    public static final BlockHelper<BedBlock> OrangeCrib = createHelper("orange_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("orange_crib")));
    public static final BlockHelper<BedBlock> MagentaCrib = createHelper("magenta_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("magenta_crib")));
    public static final BlockHelper<BedBlock> LightBlueCrib = createHelper("light_blue_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("light_blue_crib")));
    public static final BlockHelper<BedBlock> YellowCrib = createHelper("yellow_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("yellow_crib")));
    public static final BlockHelper<BedBlock> LimeCrib = createHelper("lime_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("lime_crib")));
    public static final BlockHelper<BedBlock> PinkCrib = createHelper("pink_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("pink_crib")));
    public static final BlockHelper<BedBlock> GrayCrib = createHelper("gray_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("gray_crib")));
    public static final BlockHelper<BedBlock> LightGrayCrib = createHelper("light_gray_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("light_gray_crib")));
    public static final BlockHelper<BedBlock> CyanCrib = createHelper("cyan_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("cyan_crib")));
    public static final BlockHelper<BedBlock> PurpleCrib = createHelper("purple_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("purple_crib")));
    public static final BlockHelper<BedBlock> BlueCrib = createHelper("blue_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("blue_crib")));
    public static final BlockHelper<BedBlock> BrownCrib = createHelper("brown_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("brown_crib")));
    public static final BlockHelper<BedBlock> GreenCrib = createHelper("green_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("green_crib")));
    public static final BlockHelper<BedBlock> RedCrib = createHelper("red_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("red_crib")));
    public static final BlockHelper<BedBlock> BlackCrib = createHelper("black_crib", ()->new CribBlock(DyeColor.WHITE, ezKey("black_crib")));

    public static final BlockHelper<DiaperPailBlock> DiaperPail = createHelper("diaper_pail", ()->new DiaperPailBlock(ezKey("diaper_pail").noOcclusion()));

    private static BlockBehaviour.Properties ezKey(String name){
        return BlockBehaviour.Properties.of().setId(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)));
    }
    private static <T extends Block> BlockHelper<T> createHelper(String name, Supplier<T> supplier){
        return new BlockHelper<T>(Identifier.fromNamespaceAndPath(Constants.MOD_ID, name), supplier);
    }
}
