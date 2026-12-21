package com.srcfur.puppycraft.item;

import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.block.PuppyCraftBlocks;
import com.srcfur.puppycraft.datacomponent.PuppyCraftDataComponents;
import com.srcfur.puppycraft.fluid.PuppyCraftFluids;
import com.srcfur.puppycraft.item.diaper.DiaperFamilies;
import com.srcfur.puppycraft.item.diaper.DiaperItem;
import com.srcfur.puppycraft.item.diaper.DiaperTrash;
import com.srcfur.puppycraft.item.diaperbag.DiaperBag;
import com.srcfur.puppycraft.utility.BlockHelper;
import com.srcfur.puppycraft.utility.ItemHelper;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

import static com.srcfur.puppycraft.PuppyCraftCommon.*;

public class PuppyCraftItems {
    //Generics
    public static ItemHelper<Item> BabyBottle = simple("baby_bottle");
    public static ItemHelper<Item> BabyBottleOfMilk = createHelper("milk_baby_bottle",
            ()->new BabyBottle(ezKey("milk_baby_bottle").food(new FoodProperties(8, 4, true))
                    .component(PuppyCraftDataComponents.BabyBottleData.get(), new BabyBottle.BottleData(10, -30))));
    public static ItemHelper<Item> BabyBottleOfYouth = createHelper("youth_baby_bottle",
            ()->new BabyBottle(ezKey("youth_baby_bottle").food(new FoodProperties(0, 0, true))
                    .component(PuppyCraftDataComponents.BabyBottleData.get(), new BabyBottle.BottleData(0, -3000))));
    public static ItemHelper<BucketItem> BucketOfYouth = createHelper("youth_bucket", ()->new BucketItem(PuppyCraftFluids.Youth.get(), ezKey("youth_bucket")));
    public static ItemHelper<Item> CheapAbsorbentPolymer = simple("cheapdiapersap");
    public static ItemHelper<Item> CheapDiaperCore = simple("cheapdiapercore");
    public static ItemHelper<Item> DiaperBackSheet = simple("clothbacksheet");
    public static ItemHelper<DiaperBag> DiaperBag = createHelper("diaper_bag", ()->new DiaperBag(ezKey("diaper_bag").stacksTo(1)));
    public static ItemHelper<Item> DiaperTrash = createHelper("balled_diaper", ()->new DiaperTrash(ezKey("balled_diaper").stacksTo(1)));
    public static ItemHelper<LaxativeCookie> LaxativeCookie = createHelper("laxative_cookie", ()->new LaxativeCookie(ezKey("laxative_cookie").food(new FoodProperties(10, 10, true))));
    public static ItemHelper<Item> NormalDiaperCore = simple("diapercore");
    public static ItemHelper<Item> PremiumDiaperCore = simple("threediapercore");
    public static ItemHelper<MaturityGem> GEM_OF_MATURITY = createHelper("gem_of_maturity", ()->new MaturityGem(ezKey("gem_of_maturity")));
    public static ItemHelper<BlockItem> PuppyPad = block("puppy_pad", PuppyCraftBlocks.PuppyPad);
    public static ItemHelper<Item> RawSalt = simple("raw_salt");
    public static ItemHelper<Item> Salt = simple("salt");
    public static ItemHelper<BlockItem> SeaSalt = block("seasalt", PuppyCraftBlocks.RawSalt);
    public static ItemHelper<Item> SuperAbsorbentPolymer = simple("diapersap");
    public static ItemHelper<Item> WoodPulp = simple("woodpulp");

    public static ItemHelper<BlockItem> WhiteCrib = block("white_crib", PuppyCraftBlocks.WhiteCrib);
    public static ItemHelper<BlockItem> OrangeCrib = block("orange_crib", PuppyCraftBlocks.OrangeCrib);
    public static ItemHelper<BlockItem> MagentaCrib = block("magenta_crib", PuppyCraftBlocks.MagentaCrib);
    public static ItemHelper<BlockItem> LightBlueCrib = block("light_blue_crib", PuppyCraftBlocks.LightBlueCrib);
    public static ItemHelper<BlockItem> YellowCrib = block("yellow_crib", PuppyCraftBlocks.YellowCrib);
    public static ItemHelper<BlockItem> LimeCrib = block("lime_crib", PuppyCraftBlocks.LimeCrib);
    public static ItemHelper<BlockItem> PinkCrib = block("pink_crib", PuppyCraftBlocks.PinkCrib);
    public static ItemHelper<BlockItem> GrayCrib = block("gray_crib", PuppyCraftBlocks.GrayCrib);
    public static ItemHelper<BlockItem> LightGrayCrib = block("light_gray_crib", PuppyCraftBlocks.LightGrayCrib);
    public static ItemHelper<BlockItem> CyanCrib = block("cyan_crib", PuppyCraftBlocks.CyanCrib);
    public static ItemHelper<BlockItem> PurpleCrib = block("purple_crib", PuppyCraftBlocks.PurpleCrib);
    public static ItemHelper<BlockItem> BlueCrib = block("blue_crib", PuppyCraftBlocks.BlueCrib);
    public static ItemHelper<BlockItem> BrownCrib = block("brown_crib", PuppyCraftBlocks.BrownCrib);
    public static ItemHelper<BlockItem> GreenCrib = block("green_crib", PuppyCraftBlocks.GreenCrib);
    public static ItemHelper<BlockItem> RedCrib = block("red_crib", PuppyCraftBlocks.RedCrib);
    public static ItemHelper<BlockItem> BlackCrib = block("black_crib", PuppyCraftBlocks.BlackCrib);

    public static ItemHelper<BlockItem> DiaperPail = block("diaper_pail", PuppyCraftBlocks.DiaperPail);

    //Diapers
    public static ItemHelper<DiaperItem> BunnyHoppsDiaper = diaper("bunnyhoppsdiaper", "bunnyhopps", DiaperFamilies.BUNNYHOPPS, DiaperCapacityMega);
    public static ItemHelper<DiaperItem> CheapDiaper = diaper("cheapdiaper", "cheap", DiaperFamilies.CHEAP, DiaperCapacityCheap);
    public static ItemHelper<DiaperItem> MedicalDiaper = diaper("medicaldiaper", "medical", DiaperFamilies.MEDICAL, DiaperCapacityMedical);
    public static ItemHelper<DiaperItem> ClothDiaper = diaper("clothdiaper", "cloth", DiaperFamilies.Generic, DiaperCapacityCheap);
    public static ItemHelper<DiaperItem> MegaMaxDiaper = diaper("megamaxdiaper", "mega", DiaperFamilies.MEGAMAX, DiaperCapacityMega);
    public static ItemHelper<DiaperItem> PullUpDiaper = diaper("pullupdiaper", "pullup", DiaperFamilies.PULLUPS, 2 * (DiaperCapacityMedical / 3));
    public static ItemHelper<DiaperItem> SubspaceDiaper = diaper("subspacediaper", "subspace", DiaperFamilies.PHIGHTING, DiaperCapacityMega);

    public static ItemHelper<Item> PiddlePacifier = createHelper("piddle_pacifier", ()->
            new PiddlePantsPacifier(ezKey("piddle_pacifier")
                    .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD)
                            .setEquipSound(SoundEvents.ARMOR_EQUIP_GENERIC)
                            .setDamageOnHurt(false)
                            .setAsset(ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "piddle_pacifier")))
                            .build())));

    private static ItemHelper<Item> simple(String name){
        return createHelper(name, ()->new Item(ezKey(name)));
    }
    private static ItemHelper<DiaperItem> diaper(String name, String texture, DiaperFamilies family, int health) { return createHelper(name,
            ()-> new DiaperItem(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "textures/models/armor/diapers/" + texture + ".png"), family, ezKey(name)
                    .component(PuppyCraftDataComponents.DiaperData.get(), new DiaperItem.DiaperData(health, 0))
                    .component(DataComponents.MAX_DAMAGE, health)
                    .equippable(EquipmentSlot.LEGS).stacksTo(1))); }
    private static ItemHelper<BlockItem> block(String name, BlockHelper<? extends Block> blockHelper){
        return createHelper(name, ()->new BlockItem(blockHelper.get(), ezKey(name)));
    }
    private static Item.Properties ezKey(String name){
        return new Item.Properties().setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)));
    }
    private static <T extends Item>ItemHelper<T> createHelper(String name, Supplier<T> supplier){
        return new ItemHelper<T>(Identifier.fromNamespaceAndPath(Constants.MOD_ID, name), supplier);
    }
}
