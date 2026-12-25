# Toggleable Night Vision

A small **client-side** NeoForge mod for **Minecraft 1.21.1**.

- Press **Z** to toggle vanilla Night Vision on/off.
- The key can be rebound in **Options → Controls**.
- No custom shaders, shader packs, mixins, or renderer-specific OpenGL calls are used.
- The effect is refreshed locally while enabled and removed when disabled, but an existing Night Vision effect is left alone when the mod did not create it.

## Renderer compatibility

The implementation delegates lighting to Minecraft's built-in Night Vision effect rather than implementing a shader. That makes it renderer-agnostic in design and is intended to work with **HOLY GL4ES**, **Zink**, and **LTW in Mojo Launcher**. Those Android renderer combinations still need real-device testing; this source package does not claim that each combination has been independently tested.

## Build

Requirements: Java 21 and Gradle 8.8 or newer.

From this directory run:

```bash
gradle build
```

The mod jar will be in `build/libs/`. Install that jar in the `mods` folder of a NeoForge 1.21.1 instance. Since this is client-side, install it on the client; it does not need to be installed on a dedicated server.

## Notes

The mod uses a local client effect. It is not intended to grant Night Vision to other players or change server-side gameplay. On a server that continuously overrides player effects, behavior may depend on the server.
