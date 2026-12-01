# Lab 007 · Crash course

**Concept.** Reading what went wrong. A crash report says *what* broke (the exception and its message),
*where* (the stack trace: the method, file and line, newest call first) and *in what* (the mod list, the
versions, the system). The log (`logs/latest.log`) tells the story up to the crash. Plus one safety habit:
only run jars you can trace to their source, checked by checksum.

**In game.** `/m101 crash` (cheats on). The game crashes on the next tick. Open `crash-reports/` in the
game folder and read the newest file:
- **Description:** `Exception in server tick loop`
- the exception: `IllegalStateException: Lab 007: beaker 2 broke …`
- the stack: `inspectBeaker` (line N) called by `checkTheLab` called by the tick event…
The log shows `Beaker 1 looks fine.` just before: the code got that far.

**Notes.**
- Real reports are longer and messier; the method is the same: find the first line of *your* code in the
  stack trace, then read the lines around it in the log.
- A crash during startup (Lab 004) looks different: the loader wraps it ("Could not execute entrypoint
  stage 'main'…") and the cause is further down, after **Caused by:**.
- Checksums: the post gives each file's SHA-256. On Windows `certutil -hashfile <file> SHA256`; macOS
  `shasum -a 256 <file>`; Linux `sha256sum <file>`. If it doesn't match, don't run it.

**Change it.** Make beaker 3 the broken one, rebuild, crash again. Does the report's line number change?

_The solution opens the next Lab._
