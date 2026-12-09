# Portfolio Project :)


# SteamLibrary Component ＼(^ ^)／

A custom software component that models a personal video game library, built
from following the **OSU component discipline** (kernel interface →
enhanced interface → secondary abstract class → kernel implementation).

Think of it as a tiny Steam backend: it holds your games, tracks how long you
have played each one

---

## What it does (・ω・)b

`SteamLibrary` models a collection of games, where each game has a title and an
accumulated playtime in minutes. You can:

- Add and remove games from your library
- Log playtime as you play
- Look up any game's playtime
- Get your **total playtime** across everything
- Find your **most played** game
- **Merge** another library into yours (shared games have their hours summed)

---

## Architecture ╰(*°▽°*)╯

The component is layered exactly the way OSU designs its components, so the
design could support multiple representations without changing a single line of
client code.

| SteamLibraryKernel.java | Kernel interface — the minimal method set |
| SteamLibrary.java | Enhanced interface — the client-friendly methods |
| SteamLibrarySecondary.java | Abstract class — secondary + Object methods, written using only kernel methods |
| SteamLibrary1L.java | Kernel implementation — represented as a Map<String, Integer> |

---

## Methods ٩(◕‿◕)۶

Kernel methods
- addGame(String title) — add a game with zero playtime
- removeGame(String title) — remove a game
- addPlaytime(String title, int minutes) — log more playtime
- playtime(String title) — report a game's playtime
- contains(String title) — is this game in the library?
- size() — how many games are owned?
- removeAny() — remove and return some game (enables iteration)

Secondary methods
- totalPlaytime() — sum of all playtime
- mostPlayed() — the game with the greatest playtime
- merge(SteamLibrary other) — fold another library into this one

Object methods — toString(), equals(), hashCode() (all kernel-only)

---

## Representation choice (￣▽￣)ノ

SteamLibrary1L is backed by a Map<String, Integer> from game title to
playtime in minutes. A Map was the natural pick: it enforces unique titles for free, every kernel
method is a single Map call, and its removeAny() already returns the exact
(String, Integer) pair the kernel needs. (๑˃ᴗ˂)ﻭ


## Testing ✧(≖ ◡ ≖✿)

SteamLibraryTest is an abstract JUnit fixture covering all kernel, Standard,
secondary, and Object methods. SteamLibrary1LTest plugs in the concrete
implementation.

Because there is no existing reference component to test against, each test
checks behavior against explicitly computed expected values rather than
comparing to an oracle object. 

---

*A portfolio project for OSU's Software Components course.* (ノ◕ヮ◕)ノ*:･ﾟ✧

*reflection found in 06 doc file*
