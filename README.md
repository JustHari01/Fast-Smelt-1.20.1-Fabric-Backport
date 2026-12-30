# Fast Smelt (UNOFFICIAL)

Cook a stack of food or process ore without waiting through the usual furnace cycle. This independent Java backport of moonbrooke's Fast Smelt defaults to one tick per item on Minecraft 1.20.1. Furnaces still need fuel. Faster cooking lets the same fuel process more items.

## Set your own pace

Install on a Fabric 1.20.1 server or in a single-player instance with Java 17 and Fabric Loader 0.16.14 or newer. Remote players can join without installing the mod.

After the first cooking recipe is queried, stop the game and edit `config/fastsmelt.properties`. Restart to apply changes. Start with a fresh cooking job as existing ones may keep their saved time.

- Set `furnace`, `blast_furnace`, `smoker` and `campfire` separately. At 20 TPS, 20 ticks equal one second.
- Use 1 to 32767 ticks or 0 to keep the original time. Invalid numbers fall back to the recipe's own time.
- By default only recipes in the minecraft namespace change. Set `include_modded=true` to include other namespaces using the four standard cooking types.

## Alpha testing

The dedicated server test covered stone, sword recycling, raw gold, beef and potatoes. Separate tests checked custom times and fallback behavior. Single-player and third-party cooking mods remain untested.

## Build

Run `gradle build` using Java 21 and Gradle 8.14.3. The compiled JAR targets Java 17.

## Credits

Based on [Fast Smelt by moonbrooke](https://modrinth.com/datapack/fast-smelt) and the [1.21.1 datapack](https://github.com/moonbrooke/fast-smelt-datapack/tree/c404d239cd347f9a6c4c9e189c32904f64faab2d). This MIT backport changes cooking duration directly and keeps the installed recipes. [Port source and issues](https://github.com/JustHari01/Fast-Smelt-1.20.1-Fabric-Backport).

AI tools assisted with porting, testing, icon preparation and documentation.
