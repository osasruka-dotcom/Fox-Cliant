# FOX CLIENT v1.0 — Fabric starter project

FOX CLIENT is intended to be a legitimate client-side utility and visual-enhancement mod.
It is **not** a hacked client. It contains no KillAura, reach modification, fly, X-ray,
auto-clicking, packet abuse, anti-cheat bypass, or other cheat functionality.

## Target
- Minecraft Java Edition 1.21.11
- Fabric Loader
- Java 21
- Windows 10 / Windows 11 (also usable on other Java-supported platforms)

## Current project contents
- Fabric client entry point
- Lightweight end-of-client-tick hook for future client-side modules
- Persistent `config/fox-client.json` configuration
- Default FOX orange accent values
- Gradle build configuration and mod metadata

## Build the JAR
1. Install a 64-bit JDK 21.
2. Install Git if you want to clone/version the project.
3. Open a terminal in this folder.
4. Run `gradle build` (or import the folder into IntelliJ IDEA and run the Gradle `build` task).
5. Find the output in `build/libs/`.

The first build needs internet access so Gradle can download Minecraft, Fabric and mapping dependencies.

## Install
Copy the built `fox-client-1.0.0.jar` into the `mods` folder of a Minecraft 1.21.11
Fabric installation. Install Fabric API for the same Minecraft version as well.

## Important compatibility note
Fabric/Minecraft artifacts and mappings can change. The dependency versions in
`gradle.properties` are initial targets; if Fabric Maven reports that a version is
unavailable, select the matching stable versions from the official Fabric
documentation for Minecraft 1.21.11. This project has not been compiled or tested
in this environment, so the JAR is not included or represented as verified.

## Planned modules
FPS/CPS/ping/coordinates/keystrokes HUD, armor and potion status, HUD editor,
crosshair options, low-fire visuals, zoom, and launcher integration. These require
their own rendering/UI implementation and compatibility testing; they are not
claimed as implemented in this starter project.
