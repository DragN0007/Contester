package com.dragn0007.contester.common.event;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static net.minecraft.commands.Commands.literal;


@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ForgeEvent {
    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        //CONTEST
        LiteralArgumentBuilder<CommandSourceStack> contest = literal("contest").executes(context -> {
            ServerPlayer player = context.getSource().getPlayerOrException();
            //contest for the chunk of claim im standing in
            return 0;
        });
        event.getDispatcher().register(contest);

        //FORFEIT
        LiteralArgumentBuilder<CommandSourceStack> forfeit = literal("forfeit").executes(context -> {
            ServerPlayer player = context.getSource().getPlayerOrException();
            //forfeit the chunk of claim the other player is contesting for
            return 0;
        });
        event.getDispatcher().register(forfeit);
    }
}