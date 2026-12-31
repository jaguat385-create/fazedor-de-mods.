# Porting status

## Input inspection

| Mod | Input version | Loader | Compiled classes | Notes |
|---|---|---|---:|---|
| CineClima Studio | 0.18.11-alpha18 | Forge 47 / MC 1.20.1 | 143 | Contains mixin configuration and extensive assets |
| Fogo Realista | 13.4.0 | Forge 47 / MC 1.20.1 | 45 | Fire, smoke and gasoline/barrel assets |
| Desabamento | 3.4.0 | Forge 47 / MC 1.20.1 | 38 | Block selection and collapse implementation |
| Wound Editor | 1.2.0 | Forge 47 / MC 1.20.1 | 66 | Wound, blood and first-person effect implementation |
| Wound Editor Expansion | 3.0.0-alpha10 | Forge 47 / MC 1.20.1 | 66 | Requires Wound Editor 1.2.x |

## Current state

- [x] Inspected all five supplied JAR archives and their Forge metadata.
- [x] Confirmed that the files target Minecraft 1.20.1 and Forge 47.
- [x] Created this isolated GitHub branch and migration workspace.
- [ ] Recover/reconstruct readable source for each mod.
- [ ] Replace 1.20.1-only APIs with 1.12.2 equivalents.
- [ ] Implement and compile each mod.
- [ ] Test dependencies and client rendering.
- [ ] Publish tested 1.12.2 JAR artifacts.

## Technical blockers

The archives contain compiled .class bytecode rather than original .java source. Forge 1.12.2 uses substantially different registration, rendering, networking, event and resource-loading APIs. Some newer rendering and Mixin-based features will need redesign, not a metadata edit.

Wound Editor Expansion must be ported after Wound Editor because it declares a hard dependency on it.

A build artifact must not be labelled as a completed conversion until its feature code is implemented and verified.
