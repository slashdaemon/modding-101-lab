# Lab 006 · Ticks

**Concept.** The game runs on ticks, 20 a second, not on seconds. Anything that happens over time is code
that runs a little every tick: `ServerTickEvents.END_SERVER_TICK` is called after each one.

**In game.** `/m101 countdown 5` shows 5, 4, 3, 2, 1, Go! in gold on the action bar (above the hotbar), for
every player on the server.

**Notes.**
- `Countdown` is plain Java with no Minecraft classes in it, which keeps the tick logic easy to read and to
  test. The mod only connects it to the tick event and the players. A habit worth keeping (it also makes
  porting easier: the plain part never changes between versions).
- The countdown is one shared object, so it's server-wide. Fine for a lab, wrong for a per-player timer
  (Lab 033 stores data per player).
- A tick can be longer than 50 ms when the server is busy; ticks are the game's clock, not the wall's.
- ⤴ From 1.21.2 a dedicated server stops ticking after 60 seconds with nobody online
  (`pause-when-empty-seconds`), so tick-driven timers pause too.

**Change it.** Play a sound on "Go!". (Hint: `player.playNotifySound(SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.MASTER, 1f, 1f)`.)

**Solution** (opens Lab 007): in the player loop, `if (shown.equals("Go!")) player.playNotifySound(...)` with
the call from the hint.
