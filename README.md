# Minecraft Mod

A Minecraft mod for version 1.20.4 using Forge that adds new items, blocks, and features to the game.

## Features

### Items
- **Ruby** - A precious gemstone
- **Raw Ruby** - Uncut ruby found in ore
- **Ruby Sword** - A powerful sword
- **Ruby Pickaxe** - A durable pickaxe
- **Ruby Axe** - A strong axe
- **Ruby Shovel** - An efficient shovel
- **Ruby Hoe** - A sturdy hoe
- **Ruby Helmet** - Protective headgear
- **Ruby Chestplate** - Protective chest armor
- **Ruby Leggings** - Protective leg armor
- **Ruby Boots** - Protective footwear

### Blocks
- **Ruby Block** - A decorative block made of rubies
- **Ruby Ore** - Found in the overworld
- **Deepslate Ruby Ore** - Found in the deepslate layer
- **Ruby Stairs** - Decorative stairs
- **Ruby Slab** - Decorative slab
- **Ruby Wall** - Decorative wall

## Requirements

- **Java 17** or higher
- **Minecraft 1.20.4**
- **Forge 1.20.4 - 49.0.11** or higher

## Setup

### 1. Clone or Download the Project

```bash
git clone <repository-url>
cd minecraftmod
```

### 2. Build the Mod

Run the following command to build the mod:

```bash
./gradlew build
```

On Windows:
```bash
gradlew.bat build
```

### 3. Run the Mod in Development

To run the mod in a development environment:

```bash
./gradlew runClient
```

On Windows:
```bash
gradlew.bat runClient
```

### 4. Install the Mod

After building, the mod JAR file will be located in:
```
build/libs/minecraftmod-1.0.0.jar
```

To install:
1. Copy the JAR file to your Minecraft mods folder:
   - Windows: `%appdata%\.minecraft\mods\`
   - Mac: `~/Library/Application Support/minecraft/mods/`
   - Linux: `~/.minecraft/mods/`
2. Launch Minecraft with Forge 1.20.4 installed

## Project Structure

```
minecraftmod/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/minecraftmod/
│   │   │       ├── MinecraftMod.java          # Main mod class
│   │   │       ├── block/
│   │   │       │   └── ModBlocks.java         # Block registration
│   │   │       └── item/
│   │   │           └── ModItems.java          # Item registration
│   │   └── resources/
│   │       ├── META-INF/
│   │       │   └── mods.toml                  # Mod metadata
│   │       ├── assets/
│   │       │   └── minecraftmod/
│   │       │       ├── lang/
│   │       │       │   └── en_us.json        # English translations
│   │       │       ├── blockstates/          # Block state definitions
│   │       │       ├── models/
│   │       │       │   ├── block/            # Block models
│   │       │       │   └── item/             # Item models
│   │       │       └── textures/             # Textures (to be added)
│   │       └── data/
│   │           └── minecraftmod/
│   │               └── loot_tables/          # Loot tables
│   ├── generated/                             # Auto-generated resources
│   └── test/
├── build.gradle                               # Gradle build configuration
├── gradle.properties                          # Gradle properties
├── settings.gradle                            # Gradle settings
└── README.md                                  # This file
```

## Adding New Items

To add a new item:

1. Open [`ModItems.java`](src/main/java/com/example/minecraftmod/item/ModItems.java)
2. Register the item in the `ITEMS` DeferredRegister
3. Add the item to the creative tab
4. Create the item model JSON in `src/main/resources/assets/minecraftmod/models/item/`
5. Add the translation in `src/main/resources/assets/minecraftmod/lang/en_us.json`

Example:
```java
public static final RegistryObject<Item> MY_ITEM = ITEMS.register("my_item",
        () -> new Item(new Item.Properties()));
```

## Adding New Blocks

To add a new block:

1. Open [`ModBlocks.java`](src/main/java/com/example/minecraftmod/block/ModBlocks.java)
2. Register the block in the `BLOCKS` DeferredRegister
3. Register the block item in `registerBlockItems()`
4. Create the block model JSON in `src/main/resources/assets/minecraftmod/models/block/`
5. Create the blockstate JSON in `src/main/resources/assets/minecraftmod/blockstates/`
6. Create the loot table in `src/main/resources/data/minecraftmod/loot_tables/blocks/`
7. Add the translation in `src/main/resources/assets/minecraftmod/lang/en_us.json`

Example:
```java
public static final RegistryObject<Block> MY_BLOCK = BLOCKS.register("my_block",
        () -> new Block(BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOL)
                .strength(1.0f)));
```

## Textures

This mod includes placeholder model definitions but requires texture files to display properly. To add textures:

1. Create texture PNG files (16x16, 32x32, or 64x64 pixels)
2. Place them in `src/main/resources/assets/minecraftmod/textures/`
   - Item textures: `textures/item/`
   - Block textures: `textures/block/`

## Development Tips

- Use `./gradlew genSources` to generate Minecraft source code for easier debugging
- Use `./gradlew runData` to generate data files
- Check the logs in `run/logs/` for debugging information
- The mod ID is `minecraftmod` - use this for all registry names

## License

MIT License

## Contributing

Feel free to submit issues and pull requests!

## Credits

Built with Minecraft Forge 1.20.4
