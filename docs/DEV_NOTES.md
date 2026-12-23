# Dev notes

## Pinned versions
- Minecraft **1.21.1**, NeoForge **21.1.268**
- ModDevGradle **2.0.151**, Gradle **8.14**, JDK **21**
- Mod id: `meridianheroes`

## Commands
```powershell
# Compile
gradle build

# Dedicated server with the in-game self-check suite (exits non-zero on failure)
gradle runSelfCheck --console=plain

# Normal dev server / client
gradle runServer
gradle runClient
```

## In-game self-check
`com.meridianheroes.selfcheck.SelfCheck` runs inside a real dedicated server
when started with `-Dmeridian.selfcheck=true` (wired to the `runSelfCheck`
Gradle task). Every check logs `MERIDIAN SELF-CHECK [PASS]/[FAIL]` and the
process exits with a non-zero status if anything fails.

Current coverage:
- Registries contain the Rook Emblem item, Hero Archive block, and its BlockItem
- Hero Archive block entity container round-trips an item
- Surge attachment regenerates and caps correctly on a server-side player

## Roadmap
See the mod plan. Next up after the slice: suit JSON registry, power framework,
Hero Drives and the material ladder.
