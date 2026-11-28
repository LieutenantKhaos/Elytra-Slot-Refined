# Elytra Slot! Refined

A fork of Elytra Slot! that fits a dedicated elytra slot into the survival inventory while keeping the chestplate slot available.

## Download

[Download on CurseForge](https://www.curseforge.com/minecraft/mc-mods/elytra-slot-refined/files/9354681)
| [All versions](https://www.curseforge.com/minecraft/mc-mods/elytra-slot-refined/files)
| [Changelog](CHANGELOG.md)

| Minecraft | Mod version | Loader | Source |
|---|---|---|---|
| 26.3 | 1.1.0-beta.1 | Fabric | [minecraft-26.3](https://github.com/LieutenantKhaos/Elytra-Slot-Refined/tree/minecraft-26.3) |
| 26.2 | 1.0.0 | Fabric | [main](https://github.com/LieutenantKhaos/Elytra-Slot-Refined/tree/main) |

## What is refined?

The built-in elytra slot is integrated directly into the survival inventory:

- aligned with the vanilla chestplate row;
- aligned with the offhand/shield column;
- rendered with a vanilla-style slot recess;
- Creative inventory behavior remains separate.

## Core features

The upstream Elytra Slot! 3.0.0 architecture is retained, including:

- vanilla-style flight, durability, Mending, and equipment behavior;
- support for modded gliders;
- optional Curios integration in the NeoForge source.

## Requirements

Minecraft **26.3**, Java **25**, Fabric Loader **0.20.1+**, and Fabric API **0.165.0+26.3**.

Trinkets and Mod Menu are optional. Mod Menu provides access to the configuration UI. The 26.3 beta is available for Fabric.

Build: `gradlew.bat :fabric:build` (Java 25).

Validation: Fabric build, access widener, 23 injection signatures/callsites, and
dedicated-server initialization without accessory mods passed. Client inventory
interaction, flight, save migration, rendering and optional integrations still
need in-game testing.

The mod is designed to be installed on both the client and server because it
changes the player's inventory menu.
