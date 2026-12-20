package com.srcfur.puppycraft.block.entity;

import com.srcfur.badhygiene.block.entity.WashingMachineEntity;
import com.srcfur.badhygiene.component.BadHygieneDataComponents;
import com.srcfur.badhygiene.item.BadHygieneItems;
import com.srcfur.puppycraft.client.menus.DiaperPailMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.vehicle.ContainerEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.ArrayList;
import java.util.Optional;

public class DiaperPailEntity extends BaseContainerBlockEntity {
    private NonNullList<ItemStack> inventory = NonNullList.withSize(9, ItemStack.EMPTY);
    public int processingTime = 0;
    public static final int TIME_TO_PROCESS = 20 * 15; //3 minutes per diaper

    ContainerData data = new ContainerData() {
        @Override
        public int get(int i) {
            return processingTime;
        }

        @Override
        public void set(int i, int i1) {

        }

        @Override
        public int getCount() {
            return 1;
        }
    };

    //1-8 Diapers
    //9 is reserved for bonemeal!

    public DiaperPailEntity(BlockPos worldPosition, BlockState blockState) {
        super(PuppyCraftBlockEntities.DiaperPail.getType(), worldPosition, blockState);
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("puppycraft.container.diaperpail");
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> nonNullList) {
        inventory.clear();
        inventory.addAll(nonNullList);
    }

    @Override
    protected AbstractContainerMenu createMenu(int i, Inventory inventory) {
        return new DiaperPailMenu(i, inventory, this, data);
    }

    @Override
    public int getContainerSize() {
        return 9;
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        processingTime = input.getIntOr("processingTime", 0);
        ContainerHelper.loadAllItems(input, inventory);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("processingTime", processingTime);
        ContainerHelper.saveAllItems(output, inventory);
    }

    public Optional<ItemStack> getNextDiaper(){
        for(int i = 0; i < 8; i++){
            if(inventory.get(i).getCount() > 0)
                return Optional.of(inventory.get(i));
        }
        return Optional.empty();
    }

    public static void Tick(Level level, BlockPos blockPos, BlockState blockState, DiaperPailEntity entity) {
        Optional<ItemStack> stack = entity.getNextDiaper();
        if(stack.isEmpty())
            return;
        entity.processingTime++;
        if(entity.processingTime >= TIME_TO_PROCESS){
            stack.get().setCount(stack.get().getCount() - 1);
            SlotAccess bonemealslot = entity.getSlot(8);
            assert bonemealslot != null;
            if(bonemealslot.get().isEmpty())
                bonemealslot.set(new ItemStack(Items.BONE_MEAL, 1));
            else
                bonemealslot.get().setCount(bonemealslot.get().getCount() + 1);
            entity.processingTime = 0;
        }
    }
}
