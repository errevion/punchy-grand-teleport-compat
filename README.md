# Punchy Moves + Grand Teleport Compatibility

A small client-side compatibility mod for Minecraft 1.20.1 on Fabric.

When Grand Teleport is performing a cinematic teleport transition, this mod temporarily suppresses Punchy Moves' shoulder-camera calculations without turning off the Punchy camera mode. Normal shoulder-camera behavior resumes after the transition.

## Requirements

- Minecraft 1.20.1
- Fabric Loader 0.16.10 or newer
- Fabric API
- Punchy Moves (`punchy_moves`)
- Grand Teleport (`gtalike_teleport`)

The compatibility mod is client-side. Install it alongside the required mods in your `mods` folder. It does not include or redistribute those dependencies.

## Download

The JAR is available in this repository as [`punchy-grand-teleport-compat-1.0.0.jar`](punchy-grand-teleport-compat-1.0.0.jar).

## Build from source

With Java 17 or newer, run the Gradle Wrapper from the repository root:

```sh
./gradlew build
```

On Windows, use:

```powershell
.\gradlew.bat build
```

The build output will be written to `build/libs/`.

## License

MIT. See [LICENSE](LICENSE).
