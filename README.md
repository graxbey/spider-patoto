# Spider Patoto 🥔🕷️

A Minecraft Java mod where the player becomes a tiny potato, then learns to crawl on walls and swing with webs.

## Target platform

- Minecraft Java Edition: **26.1.2**
- Mod loader: **Minecraft Forge 64.1.7**
- Java: **25**
- ForgeGradle: **7.0.42**

## Current implementation

- The mod entry point is registered with Forge.
- On the logical server, players receive the vanilla Scale attribute set to **0.35x** when they join a level.
- Vanilla entity dimensions and eye height are expected to follow the scale attribute; this still needs an in-game check on the target version.

## Stage 1 — Tiny potato body

Still to implement:
- Replace the player appearance with a potato-shaped custom model for first- and third-person views.
- Add the potato texture and simple idle/walk animations.
- Check held items, armor, shadows, camera and hitbox at the reduced scale.
- Test respawn, dimension changes and multiplayer synchronization.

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

Install **JDK 25** and Gradle **9.9.3**. From the project directory, run:

```bash
gradle --no-daemon build
```

The mod jar should be generated in `build/libs/`.

A GitHub Actions workflow now attempts this build on pushes and pull requests. The project is not considered verified until that workflow passes and the mod is tested in-game.
