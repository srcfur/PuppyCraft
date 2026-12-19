package com.srcfur.puppycraft;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.srcfur.puppycraft.api.PuppyPlayer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class PuppyCraftCommands {
    public static void init() {
        CommandRegistrationCallback.EVENT.register(PuppyCraftCommands::onRegister);
    }

    private static void onRegister(CommandDispatcher<CommandSourceStack> dispatcher,
                                   CommandBuildContext registryAccess,
                                   Commands.CommandSelection environment) {
        dispatcher.register(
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
    }

    private static int setBlacklist(CommandSourceStack src, ServerPlayer target, boolean state) throws CommandSyntaxException {
        ServerPlayer self = src.getPlayerOrException();
        self.sendSystemMessage(Component.literal("Currently the blacklist is broken for fabric :<"));
        PuppyCraftCommon.API.getPuppyPlayer(self).setBlacklistedCaretaker(target, state);
        Component component = Component.literal(" can no longer take care of you.");
        if (PuppyCraftCommon.API.getPuppyPlayer(self).canBeTakenCareOf(target)) {
            component = Component.literal(" can now take care of you!");
        }
        self.sendSystemMessage(Component.empty().append(target.getDisplayName()).append(component));
        return 1;
    }

    private static int toggleCaretakerStatus(CommandSourceStack src) throws CommandSyntaxException {
        PuppyPlayer plr = PuppyCraftCommon.API.getPuppyPlayer(src.getPlayerOrException());
        plr.setIsCaretaker(!plr.isCaretaker());
        Component component = Component.literal("You are now a little :3");
        if (plr.isCaretaker())
            component = Component.literal("You are now a caretaker!");
        plr.getPlayer().sendSystemMessage(component);
        return 1;
    }
}