# Spider Patoto 🥔🕷️

A Minecraft Java mod where the player becomes a tiny potato, then learns to crawl on walls and swing with webs.

## Target platform

- Minecraft Java Edition: **26.1.2**
- Mod loader: **Minecraft Forge 64.1.7**
- Java: **25**
- ForgeGradle: **7.0.42**

## Stage 1 — Tiny potato body

Implemented:
- Applies Minecraft's built-in **Scale** attribute to players at **0.35x** when they enter a world.
- Uses the vanilla scaled entity dimensions, so the collision box and eye/camera height follow the smaller size.
- Applies on the logical server, so multiplayer players receive the same scale.

Not implemented yet:
- Potato appearance / custom player model or skin.
- Fine camera tuning beyond vanilla scale-derived eye height.
- A dedicated movement or ability system.

## Roadmap

### Stage 2 — Wall and ceiling crawling
- Detect climbable surfaces.
- Attach the player to walls and ceilings.
- Handle orientation, movement, gravity, and collision while attached.

### Stage 3 — Web shooting and grappling
- Shoot a web toward a valid surface.
- Attach the web to the hit point.
- Pull/swing the player using a configurable grapple mechanic.

## Build

Install **JDK 25**. From the project directory, run:

```bash
gradle build
```

The mod jar will be generated in `build/libs/`.

The project has been configured for Forge 64.1.7; it still needs a real Gradle build and in-game test before the prototype can be considered verified.
