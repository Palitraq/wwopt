package com.example.wwopt;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class WWOptCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("wwopt")
            .then(Commands.literal("on")
                .executes(ctx -> set(ctx, true)))
            .then(Commands.literal("off")
                .executes(ctx -> set(ctx, false)))
            .then(Commands.literal("toggle")
                .executes(ctx -> toggle(ctx)))
            .then(Commands.literal("status")
                .executes(ctx -> status(ctx)))
        );
    }

    private static int set(CommandContext<CommandSourceStack> ctx, boolean value) {
        WWOptConfig.setEnabled(value);
        afterChange(ctx);
        return 1;
    }

    private static int toggle(CommandContext<CommandSourceStack> ctx) {
        WWOptConfig.toggle();
        afterChange(ctx);
        return 1;
    }

    private static int status(CommandContext<CommandSourceStack> ctx) {
        boolean on = WWOptConfig.isEnabled();
        ctx.getSource().sendSuccess(() ->
            Component.literal("WWOpt is " + (on ? "§aON" : "§cOFF")), true);
        return 1;
    }

    private static void afterChange(CommandContext<CommandSourceStack> ctx) {
        boolean on = WWOptConfig.isEnabled();
        ctx.getSource().sendSuccess(() ->
            Component.literal("WWOpt " + (on ? "§aON" : "§cOFF")), true);

        ClientRefresh.refresh();
    }
}
