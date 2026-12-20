package com.srcfur.puppycraft;

import com.srcfur.badhygiene.BadHygieneConstants;
import com.srcfur.badhygiene.event.PlayerPeeSelf;
import com.srcfur.badhygiene.event.PlayerPoopSelf;
import com.srcfur.puppycraft.attachment.PuppyCraftAttachments;
import com.srcfur.puppycraft.block.PuppyCraftBlocks;
import com.srcfur.puppycraft.block.entity.PuppyCraftBlockEntities;
import com.srcfur.puppycraft.client.PuppyCraftMenus;
import com.srcfur.puppycraft.client.menus.DiaperPailMenu;
import com.srcfur.puppycraft.datacomponent.PuppyCraftDataComponents;
import com.srcfur.puppycraft.datagen.worldgen.ModPlacedFeatures;
import com.srcfur.puppycraft.fluid.PuppyCraftFluids;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import com.srcfur.puppycraft.utility.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModification;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.GenerationStep;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class PuppyCraftFabric implements ModInitializer {
    
    @Override
    public void onInitialize() {
        
        // This method is invoked by the Fabric mod loader when it is ready
        // to load your mod. You can access Fabric and Common code in this
        // project.

        // Use Fabric to bootstrap the Common mod.
        PuppyCraftCommon.init();

        PuppyCraftAttachments.initialize();
        PuppyCraftCommands.init();
        GenericHelper.registerClass(PuppyCraftDataComponents.class, DataComponentHelper.class, GenericHelper.simpleRegisterHandler(BuiltInRegistries.DATA_COMPONENT_TYPE));
        GenericHelper.registerClass(PuppyCraftFluids.class, FluidHelper.class, GenericHelper.simpleRegisterHandler(BuiltInRegistries.FLUID));
        GenericHelper.registerClass(PuppyCraftBlocks.class, BlockHelper.class, GenericHelper.simpleRegisterHandler(BuiltInRegistries.BLOCK));
        GenericHelper.registerClass(PuppyCraftBlockEntities.class, BlockEntityHelper.class, PuppyCraftFabric::registerBlockEntity);
        GenericHelper.registerClass(PuppyCraftItems.class, ItemHelper.class, GenericHelper.simpleRegisterHandler(BuiltInRegistries.ITEM));

        BiomeModifications.addFeature(
                BiomeSelectors.tag(BiomeTags.IS_OCEAN),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.SEA_SALT_PLACED
        );

        PlayerPeeSelf.EVENT.register(event-> PuppyCraftCommon.API.getPuppyPlayer(event).peeSelf(true) ? InteractionResult.CONSUME : InteractionResult.PASS);
        PlayerPoopSelf.EVENT.register(event-> PuppyCraftCommon.API.getPuppyPlayer(event).poopSelf() ? InteractionResult.CONSUME : InteractionResult.PASS);

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "puppycraft"), FabricCreativeModeTab.builder()
                .icon(() -> new ItemStack(PuppyCraftItems.MegaMaxDiaper.get()))
                .title(Component.literal("Puppy Craft Items"))
                .displayItems((params, output) -> {
                    Arrays.stream(PuppyCraftItems.class.getFields()).filter(x -> x.getType() == ItemHelper.class).forEach(field -> {
                        try {
                            ItemHelper<? extends Item> helper = (ItemHelper<?extends Item>) field.get(null);
                            Item item = helper.get();
                            if(item == PuppyCraftItems.LaxativeCookie.get() || item == PuppyCraftItems.DiaperTrash.get()) return;
                            output.accept(item);
                        } catch (IllegalAccessException e) {
                            throw new RuntimeException(e);
                        }
                    });
                })
                .build());
        UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            if (entity instanceof Player target
                    && PuppyCraftCommon.API.OnPlayerClicked(player, target, hand)) {
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });

        ServerTickEvents.END_SERVER_TICK.register(server ->
                server.getPlayerList().getPlayers().forEach(serverPlayer ->
                        PuppyCraftCommon.API.LittleCarryCheck(serverPlayer)));

        PuppyCraftMenus.DiaperPailMenu = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(BadHygieneConstants.MOD_ID, "diaperpailmenu"), new MenuType<>(DiaperPailMenu::new, FeatureFlags.VANILLA_SET));

    }
    private static BlockEntityProperties<BlockEntity> registerBlockEntity(Identifier id, Supplier<BlockEntityProperties<BlockEntity>> type){
        BlockEntityProperties<BlockEntity> props = type.get();
        props.handle(()-> Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                id,
                FabricBlockEntityTypeBuilder.create(props.supplier::apply, props.blocks.toArray(new Block[0])).build()
        ));
        return props;
    }
}
