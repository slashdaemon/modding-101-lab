package dev.blockacademy.lab.ticker;

/**
 * A countdown measured in ticks. The server ticks 20 times a second, so 3 seconds is 60 ticks.
 * No Minecraft classes here: it's plain Java, which makes it easy to test (Lab 073).
 */
public final class Countdown {
    public static final int TICKS_PER_SECOND = 20;

    private int ticksLeft = -1; // -1 means "not running"

    public void start(int seconds) {
        ticksLeft = seconds * TICKS_PER_SECOND;
    }

    public boolean running() {
        return ticksLeft >= 0;
    }

    /** Call once per tick. Returns what to show this tick ("3", "2", "1", "Go!"), or null for nothing new. */
    public String tick() {
        if (ticksLeft < 0) {
            return null;
        }
        if (ticksLeft == 0) {
            ticksLeft = -1;
            return "Go!";
        }
        String shown = ticksLeft % TICKS_PER_SECOND == 0 ? String.valueOf(ticksLeft / TICKS_PER_SECOND) : null;
        ticksLeft--;
        return shown;
    }
}
