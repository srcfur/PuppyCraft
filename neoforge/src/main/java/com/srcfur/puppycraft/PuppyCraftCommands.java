package com.srcfur.puppycraft;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.srcfur.puppycraft.api.PuppyPlayer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.util.UUID;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class PuppyCraftCommands {
    @SubscribeEvent
    public static void onRegister(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("caretaker")
                        .then(Commands.literal("deny")
                                .then(Commands.argument("target", EntityArgument.player())
                                        .executes(ctx -> setBlacklist(ctx.getSource(),
                                                EntityArgument.getPlayer(ctx, "target"), true))))
                        .then(Commands.literal("allow")
                                .then(Commands.argument("target", EntityArgument.player())
                                        .executes(ctx -> setBlacklist(ctx.getSource(),
                                                EntityArgument.getPlayer(ctx, "target"), false))))
                        .then(Commands.literal("toggle")
                                .executes(ctx -> toggleCaretakerStatus(ctx.getSource())))
        );
        event.getDispatcher().register(
                Commands.literal("pee")
                        .then(Commands.argument("target", EntityArgument.player())
                                .executes(ctx->forcePee(ctx.getSource(), EntityArgument.getPlayer(ctx,"target"), 25)))
        );
    }
    private static int forcePee(CommandSourceStack src, ServerPlayer target, int pee){
        PuppyPlayer puppy = PuppyPlayer.of(target);
        puppy.setBladder(pee);
        puppy.peeSelf();
        return 1;
    }
    private static int setBlacklist(CommandSourceStack src, ServerPlayer target, boolean state) throws CommandSyntaxException {
        ServerPlayer self = src.getPlayerOrException();
        PuppyCraftCommon.API.getPuppyPlayer(self).setBlacklistedCaretaker(target, state);
        Component component = Component.literal(" can no longer take care of you.");
        if(PuppyCraftCommon.API.getPuppyPlayer(self).canBeTakenCareOf(target)){
            component = Component.literal(" can now take care of you!");
        }
        self.sendSystemMessage(Component.empty().append(target.getDisplayName()).append(component));
        return 1;
    }
    private static int toggleCaretakerStatus(CommandSourceStack src) throws CommandSyntaxException {
        PuppyPlayer plr = PuppyCraftCommon.API.getPuppyPlayer(src.getPlayerOrException());
        plr.setIsCaretaker(!plr.isCaretaker());
        Component component = Component.literal("You are now a little :3");
        if(plr.isCaretaker())
            component = Component.literal("You are now a caretaker!");
        plr.getPlayer().sendSystemMessage(component);
        return 1;
    }
}
