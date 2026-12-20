package com.srcfur.puppycraft.datacomponent;

import com.mojang.serialization.Codec;
import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.item.BabyBottle;
import com.srcfur.puppycraft.item.diaper.DiaperData;
import com.srcfur.puppycraft.item.diaper.DiaperItem;
import com.srcfur.puppycraft.item.diaperbag.DiaperBag;
import com.srcfur.puppycraft.item.diaperbag.DiaperBagData;
import com.srcfur.puppycraft.utility.DataComponentHelper;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public class PuppyCraftDataComponents {
    public static final DataComponentHelper<BabyBottle.BottleData> BabyBottleData = createHelper("baby_bottle",
            ()->new DataComponentType.Builder<BabyBottle.BottleData>()
            .persistent(BabyBottle.BOTTLE_DATA_CODEC)
            .networkSynchronized(BabyBottle.BOTTLE_DATA_STREAM)
            .build());
    public static final DataComponentHelper<DiaperBagData> DiaperBagData = createHelper("diaper_bag",
            ()->new DataComponentType.Builder<DiaperBagData>()
                    .persistent(DiaperBag.CODEC)
                    .networkSynchronized(DiaperBag.STREAM_CODEC)
                    .build());
    public static final DataComponentHelper<DiaperData> UsedDiaperData = createHelper("diaper_data",
            ()->new DataComponentType.Builder<DiaperData>()
                    .persistent(DiaperItem.DIAPER_DATA_CODEC)
                    .networkSynchronized(DiaperItem.DIAPER_DATA_STREAM_CODEC)
                    .build());
    private static <T> DataComponentHelper<T> createHelper(String name, Supplier<DataComponentType<T>> supplier){
        return new DataComponentHelper<>(Identifier.fromNamespaceAndPath(Constants.MOD_ID, name), supplier);
    }
}
