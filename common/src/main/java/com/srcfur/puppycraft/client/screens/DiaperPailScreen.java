package com.srcfur.puppycraft.client.screens;

import com.srcfur.puppycraft.block.entity.DiaperPailEntity;
import com.srcfur.puppycraft.client.menus.DiaperPailMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class DiaperPailScreen extends AbstractContainerScreen<DiaperPailMenu> {
    private static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath("puppycraft", "textures/gui/diaperpail.png");
    private int variations = 5;
    private int y_start_variations = 144;
    private int bar_height = 16;
    private int bar_width = 143;
    public DiaperPailScreen(DiaperPailMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.titleLabelX = 44;
        this.titleLabelY = -6000;
        this.inventoryLabelX = 44;
        this.inventoryLabelY = -7000;
    }

    public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float a) {
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0.0F, 0.0F, 175, 132, 256, 256);
        float percentage = DiaperPailEntity.TIME_TO_PROCESS / (float)(variations + 0.25f);
        for(int i = 0; i < variations; i++){
            if(percentage * i < this.menu.data.get(0)){
                guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos + 6,  this.topPos + 30, 5, y_start_variations + bar_height * i, bar_width, bar_height, 256, 256);
            }
        }
    }
}
