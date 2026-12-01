package dev.blockacademy.lab.crashcourse;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Lab 007: a crash on purpose, so you can practise reading a crash report.
 * /m101 crash (operators) breaks the game on the next server tick.
 */
public class CrashCourseMod implements ModInitializer {
    public static final String MOD_ID = "m101_crash_course";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static boolean crashNextTick = false;

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("m101")
                        .then(Commands.literal("crash")
                                .requires(source -> source.hasPermission(2))
                                .executes(ctx -> {
                                    crashNextTick = true;
                                    ctx.getSource().sendSuccess(() -> Component.literal(
                                            "Crashing on the next tick. Then find the crash report!"), true);
                                    return 1;
                                }))));

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (crashNextTick) {
                crashNextTick = false;
                checkTheLab(3);
            }
        });
    }

    private static void checkTheLab(int beakers) {
        for (int beaker = 1; beaker <= beakers; beaker++) {
            inspectBeaker(beaker);
        }
    }

    private static void inspectBeaker(int beaker) {
        if (beaker == 2) {
            throw new IllegalStateException(
                    "Lab 007: beaker " + beaker + " broke (this crash is on purpose; you found the right line)");
        }
        LOGGER.info("Beaker {} looks fine.", beaker);
    }
}
