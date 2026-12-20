package com.srcfur.puppycraft.client;

import com.srcfur.badhygiene.BadHygieneConstants;
import com.srcfur.badhygiene.client.BadHygieneScreens;
import com.srcfur.badhygiene.client.WashingMachineMenu;
import com.srcfur.badhygiene.client.WashingMachineScreen;
import com.srcfur.puppycraft.Constants;
import com.srcfur.puppycraft.client.menus.DiaperPailMenu;
import com.srcfur.puppycraft.client.screens.DiaperPailScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public class PuppyCraftNFScreens {
    private static <T extends AbstractContainerMenu> MenuType<T> registerMenu(RegisterEvent.RegisterHelper<MenuType<?>> registry, String name, MenuType.MenuSupplier<T> supplier){
        MenuType<T> menuType = new MenuType<>(supplier, FeatureFlags.VANILLA_SET);
        registry.register(Identifier.fromNamespaceAndPath(BadHygieneConstants.MOD_ID, name), menuType);
        return menuType;
    }

    @SubscribeEvent
    public static void RegisterScreens(RegisterEvent event){
        event.register(
                BuiltInRegistries.MENU.key(),
                registry -> {
                    PuppyCraftMenus.DiaperPailMenu = registerMenu(registry, "diaperpail", DiaperPailMenu::new);
                }
        );
    }

    @SubscribeEvent
    public static void RegisterScreens(RegisterMenuScreensEvent event){
        event.register(PuppyCraftMenus.DiaperPailMenu, DiaperPailScreen::new);
    }
}
