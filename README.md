# Villager Override for Minecraft 26.3

Villager Override changes the biome skin displayed for villagers and zombie
villagers in Minecraft Java Edition 26.3. It leaves professions, levels, trades,
and saved villager data alone. It works in single-player and when connecting to
multiplayer servers from a modded client.

## Install

1. Set up Minecraft Java Edition **26.3** with **Fabric Loader 0.20.1+** or
   **NeoForge 26.3.0.119**. The game uses Java 25.
2. Place the matching `VillagerOverride-fabric-1.2.0+26.3.jar` or
   `VillagerOverride-neoforge-1.2.0+26.3.jar` in the client's `mods` folder.
3. Open **Options → Villager Override**, choose a skin, and click **Done**.
   **Use villager biome** restores each villager's original look.

Fabric Loader or NeoForge is the only mod loader you need. The options screen is
also available from NeoForge's Mods screen and from Mod Menu when installed on
Fabric. The port reads the existing `config/villageroverride.json5` setting.

## Build from source

Install a Java 25 JDK and point `JAVA_HOME` to it. Run the included Gradle
wrapper from the repository root.

Windows PowerShell

```powershell
.\gradlew.bat build
```

Linux or macOS

```sh
./gradlew build
```

The installable JARs are in `fabric/build/libs` and `neoforge/build/libs`.
For a development client, run `gradlew :fabric:runClient` or
`gradlew :neoforge:runClient` using the wrapper for your operating system.

## Push to GitHub

Create an empty repository in your GitHub account or organization. From this
local checkout, replace `YOUR-ACCOUNT` with that account or organization and
run the following commands. For a fork, use its existing repository URL.

```sh
git remote add origin https://github.com/YOUR-ACCOUNT/VillagerOverride.git
git push -u origin minecraft-26.3
```

GitHub Actions builds both loader variants on pushes and pull requests. The
workflow run publishes the JARs as the `VillagerOverride-26.3` artifact. For a
GitHub release, tag the port commit and attach the two installable JARs. Keep
the release's corresponding source available under the project's license.

## Credits and license

Original mod by JSDfJ. This port starts from the
[Villager Override 1.1.0 release](https://github.com/JSDforJ/VillagerOverride/releases/tag/1.1.0-1.21.11).
See [LICENSE](LICENSE) and [COPYING](COPYING) for the LGPL 3.0 terms.
