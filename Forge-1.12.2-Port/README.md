# Forge 1.12.2 Port

Workspace for rebuilding the five supplied Forge 1.20.1 mods for Minecraft Java 1.12.2.

## Important
The supplied files are compiled JARs, not source projects. Their Forge/Minecraft classes and APIs are not binary-compatible with Forge 1.12.2. Changing metadata or renaming the JAR does not convert a mod. A real port requires reconstructing and adapting Java source code.

## Mods in scope
- CineClima Studio — weather, UV flashlight, first-person body and machinima tools.
- Fogo Realista — 3D fire, volumetric smoke, explosive barrel and gasoline puddles.
- Desabamento — selectable block areas and trigger-driven collapses.
- Wound Editor — 3D wound effects, blood particles/stains and first-person lens effects.
- Wound Editor Expansion — mechanical attachments and poseable textured scene bodies; depends on Wound Editor.

## Target
- Minecraft Java 1.12.2
- Forge 1.12.2 (14.23.5.2860)
- Java 8
- Legacy 1.12.2 metadata: mcmod.info

## Porting order
1. Establish a Forge 1.12.2 build for each independent mod.
2. Rebuild registries, event handlers, rendering, particles, models and client/server separation against the 1.12.2 API.
3. Port Wound Editor before its Expansion dependency.
4. Run compile and client checks in GitHub Actions.
5. Publish JARs only after feature implementations compile and are tested.

No converted JAR is claimed by this documentation-only bootstrap.
