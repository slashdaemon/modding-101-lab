package dev.blockacademy.lab.ticker.test;

import dev.blockacademy.lab.ticker.TickerMod;
import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;

public class TickerTests implements FabricGameTest {

    /** A 2-second countdown is still running after 1 second and finished after 2¼. */
    @GameTest(template = EMPTY_STRUCTURE, timeoutTicks = 100)
    public void countsDownThenStops(GameTestHelper helper) {
        var server = helper.getLevel().getServer();
        server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), "m101 countdown 2");
        helper.assertTrue(TickerMod.COUNTDOWN.running(), "the command didn't start a countdown");
        helper.runAtTickTime(20, () -> helper.assertTrue(TickerMod.COUNTDOWN.running(), "stopped too early"));
        helper.runAtTickTime(45, () -> {
            helper.assertFalse(TickerMod.COUNTDOWN.running(), "still running after 2 seconds");
            helper.succeed();
        });
    }
}
