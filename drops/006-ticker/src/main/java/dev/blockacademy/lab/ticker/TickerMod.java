package dev.blockacademy.lab.ticker;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Lab 006: ticks. The game doesn't run on seconds, it runs on ticks: 20 a second. Anything that
 * happens "over time" is code that runs a little every tick.
 */
public class TickerMod implements ModInitializer {
    public static final String MOD_ID = "m101_ticker";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final Countdown COUNTDOWN = new Countdown();

    @Override
    public void onInitialize() {
        // /m101 countdown <seconds>
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("m101")
                        .then(Commands.literal("countdown")
                                .then(Commands.argument("seconds", IntegerArgumentType.integer(1, 60))
                                        .executes(ctx -> {
                                            COUNTDOWN.start(IntegerArgumentType.getInteger(ctx, "seconds"));
                                            return 1;
                                        })))));

        // Runs at the end of every server tick, 20 times a second.
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            String shown = COUNTDOWN.tick();
            if (shown == null) {
                return;
            }
            Component text = Component.literal(shown).withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD);
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                player.displayClientMessage(text, true); // true = the action bar, above the hotbar
            }
            LOGGER.info("Countdown: {}", shown);
        });
    }
}
