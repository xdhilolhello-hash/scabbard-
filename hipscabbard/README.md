# Hip Scabbard (Fabric, Minecraft 1.21.11)

Shows the first sword in your hotbar (not the selected slot) hanging on your hip.

## Build
1. Easiest: generate a blank project at https://fabricmc.net/develop (1.21.11, Yarn, Java 21),
   then copy `src/` and, if it differs, the versions in `gradle.properties` over it.
   Or use this folder as-is and run `gradle wrapper --gradle-version 9.2.1` once, then `./gradlew build`.
2. Jar is in `build/libs/hipscabbard-1.0.0.jar`. Needs Fabric API.

## Tune the pose
Edit `config/hipscabbard.json` while the game runs (reloads about once a second):
offsetX/Y/Z in model pixels, rotX/Y/Z in degrees, scale, side = "left" | "right".

## Limits
- Local player only (the client doesn't know other players' hotbars).
- Not a literal fork of Not Enough Animations; the feature was removed from it in 1.21.9+, this is a clean reimplementation.
