# Mik Launcher — Minecraft Java engine integration

## Current state
The current Android app is a Jetpack Compose launcher UI. It does not contain a JVM, Minecraft asset/version installer, LWJGL compatibility layer, or native renderer. The Play button is therefore a placeholder.

## Engine base
Evaluate and integrate **AngelAuraMC/Amethyst-Android** as the engine base:
https://github.com/AngelAuraMC/Amethyst-Android

The upstream project documents Android Java runtimes, LWJGL, native rendering components, and a multi-module Gradle build. It is not a single Gradle dependency.

## Integration strategy
1. Keep a clean upstream snapshot/branch and review its full source tree and all third-party licenses.
2. Build the upstream Android app unchanged in CI first, including its recursive submodules and required JRE artifacts.
3. Identify the upstream launcher activity, application setup, game surface, account/session flow, and version installer.
4. Port Mik Launcher branding and Compose screens into the upstream app, rather than trying to embed the current shell as a standalone activity.
5. Connect the Play action to the upstream version installer and launch pipeline.
6. Verify ARM64 Android builds, graphics renderer selection, touch controls, storage permissions, and offline launch of an already-installed game.
7. Publish an APK only after a successful CI build and a real-device launch test.

## Important constraints
- Initial download/install of game files and runtime requires internet. Offline launch is only possible after required files are installed.
- Do not bundle Mojang game assets or account credentials in this repository.
- Preserve upstream and dependency license notices. Amethyst states that it is licensed under LGPLv3 and lists separately licensed components; review each license before redistribution.
- Do not advertise Minecraft launch as working until it has been tested on an Android device.

## Next implementation milestone
Create a reproducible CI build of the upstream engine, then merge the Mik Launcher UI into that engine project.