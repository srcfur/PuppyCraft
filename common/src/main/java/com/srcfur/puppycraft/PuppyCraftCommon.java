package com.srcfur.puppycraft;

import com.google.gson.Gson;
import com.mojang.blaze3d.platform.NativeImage;
import com.srcfur.puppycraft.api.PuppyCraftAPI;
import com.srcfur.puppycraft.datacomponent.PuppyCraftDataComponents;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import com.srcfur.puppycraft.item.diaper.DiaperFamilies;
import com.srcfur.puppycraft.item.diaper.DiaperItem;
import com.srcfur.puppycraft.platform.Services;
import com.srcfur.puppycraft.runtimegen.RuntimeModels;
import com.srcfur.puppycraft.runtimegen.RuntimeSprites;
import com.srcfur.puppycraft.utility.ItemHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// This class is part of the common project meaning it is shared between all supported loaders. Code written here can only
// import and access the vanilla codebase, libraries used by vanilla, and optionally third party libraries that provide
// common compatible binaries. This means common code can not directly use loader specific concepts such as NeoForge events
// however it will be compatible with all supported mod loaders.
public class PuppyCraftCommon {

    static class CustomDiaperJSON {
        String name;
        int urine_capacity;
        int bowel_capacity;
    }

    public static int MaximumGainedContinence = 125;
    public static int MinimumGainedContinence = 60;

    public static int MaximumMaturity = 20000;
    public static int DefaultMaturity = 18000;
    public static int MinimumMaturity = 0;

    public static int DiaperCapacityCheap = 150;
    public static int DiaperCapacityMedical = 350;
    public static int DiaperCapacityMega = 750;

    public static PuppyCraftAPI API = Services.load(PuppyCraftAPI.class);

    // The loader specific projects are able to import and use any code from the common project. This allows you to
    // write the majority of your code here and load it from your loader specific projects. This example has some
    // code that gets invoked by the entry point of the loader specific projects.
    public static void init() {
        if(Files.notExists(Path.of("data/puppycraft/diapers"))) {
            try {
                Files.createDirectories(Path.of("data/puppycraft/diapers"));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        Constants.LOG.info("Hello from Common init on {}! we are currently in a {} environment!", Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());
        Constants.LOG.info("The ID for diamonds is {}", BuiltInRegistries.ITEM.getKey(Items.DIAMOND));

        // It is common for all supported loaders to provide a similar feature that can not be used directly in the
        // common code. A popular way to get around this is using Java's built-in service loader feature to create
        // your own abstraction layer. You can learn more about this in our provided services class. In this example
        // we have an interface in the common code and use a loader specific implementation to delegate our call to
        // the platform specific approach.
        if (Services.PLATFORM.isModLoaded("examplemod")) {

            Constants.LOG.info("Hello to examplemod");
        }
    }
    /// Only call on client!
    public static void registerTrinketRenderers(){
    }

    public static List<ItemHelper<Item>> generateCustomDiapers(){
        ArrayList<ItemHelper<Item>> diapers = new ArrayList<>();
        try {
            List<Path> dirs = Files.list(Path.of("data/puppycraft/diapers")).filter(Files::isDirectory).toList();
            dirs.forEach(path->{
                String item_name = path.getFileName().toString();
                Identifier diapertexture = Identifier.fromNamespaceAndPath("customdiapers", item_name);
                Identifier diaperitemid = Identifier.fromNamespaceAndPath("customdiapers", item_name);
                try(Reader reader = Files.newBufferedReader(path.resolve(Path.of("info.json")), StandardCharsets.UTF_8)){
                    CustomDiaperJSON json = new Gson().fromJson(reader, CustomDiaperJSON.class);
                    Constants.LOG.info("Registering Custom Diaper: " + item_name + " [" + json.name + "]");
                    diapers.add(new ItemHelper<>(diaperitemid,
                            ()->new DiaperItem(diapertexture, DiaperFamilies.Generic, new Item.Properties()
                                    .stacksTo(1)
                                    .component(PuppyCraftDataComponents.DiaperData.get(), new DiaperItem.DiaperData(json.urine_capacity, json.bowel_capacity))
                                    .component(DataComponents.MAX_DAMAGE, json.urine_capacity)
                                    .component(DataComponents.CUSTOM_NAME, Component.literal(json.name))
                                    .equippable(EquipmentSlot.LEGS)
                                    .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), diaperitemid)))));
                } catch (IOException e) {
                    Constants.LOG.error("Failed to register diaper: {}", item_name, e);
                }
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return diapers;
    }
    public static void generateTexturesForCustomDiapers(){
        try {
            List<Path> dirs = Files.list(Path.of("data/puppycraft/diapers")).filter(Files::isDirectory).toList();
            dirs.forEach(path->{
                String item_name = path.getFileName().toString();
                Identifier diaperitemid = Identifier.fromNamespaceAndPath("customdiapers", item_name);
                Identifier diapertexture = Identifier.fromNamespaceAndPath("customdiapers", item_name);
                Identifier diaperitemtexture = Identifier.fromNamespaceAndPath("customdiapers", "textures/item/" + item_name);
                try(InputStream in = Files.newInputStream(path.resolve(Path.of("diaper.png")))){
                    if(in == null){
                        throw new IOException("Missing diaper.png");
                    }
                    NativeImage img = NativeImage.read(in);
                    Minecraft.getInstance().getTextureManager()
                            .register(diapertexture, new DynamicTexture(()->item_name, img));

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                try(InputStream in = Files.newInputStream(path.resolve(Path.of("item.png")))){
                    if(in == null){
                        throw new IOException("Missing item.png");
                    }
                    NativeImage img = NativeImage.read(in);
                    RuntimeSprites.register(diaperitemtexture, ()->img);
                    RuntimeModels.generated(diaperitemid, diaperitemtexture.toString());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}