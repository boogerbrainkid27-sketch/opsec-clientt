# Opsec Client (Fabric, Minecraft 26.4)

Right Shift opens the menu. Click a module to toggle it. Settings are saved.

Visual: Watermark, ArrayList, Coords, ESP, Tracers, Fullbright
Combat: TriggerBot, AutoTotem (totem must be in the hotbar)
Movement: AutoSprint

## Build
Needs JDK 25 and Gradle 9.9.4: run `gradle build`. The jar is in `build/libs/`.

Or without installing anything: upload this folder to a GitHub repo
(including the hidden `.github` folder), open the Actions tab, and download
`opsec-jar` from the finished run.

## Install
Install Fabric Loader 0.20.1 for 26.4, then put the Opsec jar and Fabric API
for 26.4 in your `mods` folder.

## Note
This has not been compiled yet. If the build fails, send back the error text.
Most servers ban ESP, TriggerBot and similar; use it in singleplayer, on your
own server, or where the rules allow it.
