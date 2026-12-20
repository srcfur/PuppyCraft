package com.srcfur.puppycraft.block.entity;

import com.srcfur.badhygiene.block.entity.WashingMachineEntity;
import com.srcfur.badhygiene.component.BadHygieneDataComponents;
import com.srcfur.badhygiene.item.BadHygieneItems;
import com.srcfur.puppycraft.block.DiaperPailBlock;
import com.srcfur.puppycraft.client.menus.DiaperPailMenu;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import com.srcfur.puppycraft.item.diaper.DiaperTrash;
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
    public static final int TIME_TO_PROCESS = 20 * 180; //3 minutes per diaper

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
    public boolean canPlaceItem(int slot, ItemStack itemStack) {
        if(slot < 8)
            return itemStack.is(PuppyCraftItems.DiaperTrash.get()) && getSlot(slot).get().isEmpty();
        return super.canPlaceItem(slot, itemStack);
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

    public int getDiaperCount(){
        int x = 0;
        for(int i = 0; i < 8; i++){
            if(!inventory.get(i).isEmpty())
                x++;
        }
        return x;
    }

    public boolean popInDiaper(ItemStack stack){
        if(!stack.is(PuppyCraftItems.DiaperTrash.get()))
            return false;
        for(int i = 0; i < 8; i++){
            if(canPlaceItem(i, stack)){
                setItem(i, stack);
                return true;
            }
        }
        return false;
    }

    public static void Tick(Level level, BlockPos blockPos, BlockState blockState, DiaperPailEntity entity) {
        if(!level.isClientSide() && blockState.getValue(DiaperPailBlock.DIAPERSHELD) != entity.getDiaperCount()){
            level.setBlockAndUpdate(blockPos, blockState.setValue(DiaperPailBlock.DIAPERSHELD, entity.getDiaperCount()));
        }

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
