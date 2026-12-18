package com.srcfur.puppycraft.mixin;

import com.srcfur.badhygiene.block.entity.WashingMachineEntity;
import com.srcfur.badhygiene.component.BadHygieneDataComponents;
import com.srcfur.badhygiene.item.BadHygieneItems;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(WashingMachineEntity.class)
public class WashingMachineEntityMixin {
    @Inject(method="Tick", at=@At("HEAD"))
    private static void Tick(Level level, BlockPos blockPos, BlockState blockState, WashingMachineEntity entity, CallbackInfo ci) {
        if (entity.getItem(0).is(BadHygieneItems.Detergent.get()) || entity.getItem(0).getCount() != 0) {
            ArrayList<ItemStack> valid = new ArrayList();

            for(int i = 0; i < 8; ++i) {
                if ((Boolean)entity.getItem(i + 1).getOrDefault(BadHygieneDataComponents.Soiled.get(), false)) {
                    valid.add(entity.getItem(i + 1));
                }
            }


            //Dumb extra check for cloth diaper washing :3
            if (valid.isEmpty()) {
                for(int i = 0; i < 8; ++i){
                    ItemStack stack = entity.getItem(i + 1);
                    if(stack.getItem() == PuppyCraftItems.ClothDiaper.get()) {
                        if(stack.getDamageValue() > 0){
                            valid.add(stack);
                        }
                    }
                }
                if(!valid.isEmpty()){
                    ++entity.washing_ticks;
                    if (entity.washing_ticks > 80) {
                        entity.washing_ticks = 0;
                        entity.getItem(0).setCount(entity.getItem(0).getCount() - 1);
                        ((ItemStack)valid.getFirst()).setDamageValue(0);
                    }
                }
            }
        }
    }
}
