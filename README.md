# Spider Patoto 🥔🕷️

A Minecraft Java mod where the player starts as a tiny potato and gains wall-crawling and web-swinging abilities.

## Target
- Minecraft Java Edition: **26.4**
- Mod loader: **Fabric**
- Java: **25**
- Fabric Loader: **0.20.1**
- Fabric API: **0.169.4+26.4**
- Fabric Loom: **1.19**
- Gradle: **9.8**

The project targets the latest stable Java Edition release available when this project was started. Fabric's 26.4 developer notes specify Loom 1.19 and Gradle 9.8. See https://www.fabricmc.net/2026/12/08/264.html.

## Roadmap

### Stage 1 — Potato body
- Shrink the player.
- Match the player's collision dimensions and camera/eye height to the smaller body.
- Replace the visible player appearance with a potato skin/model.

### Stage 2 — Wall and ceiling crawling
- Detect climbable surfaces.
- Attach the player to walls and ceilings.
- Handle orientation, movement, gravity, and collision while attached.

### Stage 3 — Web shooting and grappling
- Shoot a web toward a valid surface.
- Attach the web to the hit point.
- Pull/swing the player using a configurable grapple mechanic.

## Development status

This is the initial project scaffold. Stage 1 currently contains an experimental server-side player scale hook; the potato model/skin, camera tuning, crawling, and web mechanics are not implemented yet. Each feature must be tested in a real 26.4 Fabric client and server before being called complete.

## Build
Use JDK 25 and Gradle 9.8. From the project directory run:

```bash
gradle build
```

The mod jar will be generated in `build/libs/`.
