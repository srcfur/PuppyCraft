package com.srcfur.puppycraft.client.menus;

import com.srcfur.puppycraft.client.PuppyCraftMenus;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class DiaperPailMenu extends AbstractContainerMenu {
    private final Container inventory;
    public final ContainerData data;
    public DiaperPailMenu(int containerId, Inventory playerInventory, Container entity, ContainerData data) {
        super(PuppyCraftMenus.DiaperPailMenu, containerId);
        this.inventory = entity;
        this.addPlayerHotbar(playerInventory);
        this.addPlayerInventory(playerInventory);
        this.data = data;
        for(int i = 0; i < 8; i++){
            this.addSlot(new Slot(entity, i, 7 + 18 * i, 8) {
                @Override
                public boolean mayPlace(ItemStack itemStack) {
                    return itemStack.getItem() == PuppyCraftItems.DiaperTrash.get();
                }
            });
        }
        this.addSlot(new Slot(entity, 8, 152, 28) {
            @Override
            public boolean mayPlace(ItemStack stack) {return false;}
        });
        addDataSlots(data);
    }

    public DiaperPailMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, new SimpleContainer(9), new SimpleContainerData(1));
    }

    @Override
    public ItemStack quickMoveStack(Player player, int i) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for(int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + 18 * (i % 9), 109));
        }

    }

    private void addPlayerInventory(Inventory playerInventory) {
        for(int i = 0; i < 27; ++i) {
            this.addSlot(new Slot(playerInventory, i + 9, 8 + 18 * (i % 9), 51 + 18 * (i / 9)));
        }

    }
}
