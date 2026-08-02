# Gamma Mod 26.2

Toggle gamma brightness with the G key. State is saved automatically.

## Features

- Press G to toggle gamma brightness on/off
- Gamma value is set to 1000% when enabled
- **New in v2.0**: Mod state is automatically saved and restored on game restart
- Configuration is stored in `.minecraft/config/gammamod/config.json`

## Requirements

- Minecraft 26.2
- Fabric Loader 0.16.0+
- Java 25+
- Fabric API

## Installation

1. Download the mod JAR file
2. Place it in your `.minecraft/mods` folder
3. Launch the game with Fabric Loader

## Usage

- Press **G** to toggle gamma mode on/off
- The mod will remember your preference and restore it on next game launch

## Configuration

The mod stores its configuration in:
```
.minecraft/config/gammamod/config.json
```

You can manually edit this file to adjust settings.

## Building

```bash
./gradlew build
```

The built JAR will be in `build/libs/`.

## License

MIT License
