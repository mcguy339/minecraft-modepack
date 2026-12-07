# Starfleet Tech (Stage 1)

A Minecraft 1.20.1 Forge mod. **Stage 1 is only the foundation**: it adds a
creative tab with 3 placeholder blocks (Helm Console, Impulse Engine, Warp Core)
and 2 placeholder items (Tricorder, Phaser). Nothing flies yet. Ship logic comes
in later stages. Stage 1 exists to prove the build pipeline works.

This code has NOT been compiled or tested by its author. The first build may
show errors. Send them to Claude to fix.

## Get the .jar without installing Java (GitHub)

1. On a computer, make a free account at github.com.
2. Click "New repository", name it `starfleet-tech`, create it.
3. Unzip this project. On the repo page click "uploading an existing file" and
   drag in EVERYTHING inside the folder (build.gradle, settings.gradle,
   gradle.properties, .gitignore, the `src` folder, the `.github` folder).
   If the `.github` folder doesn't upload (hidden folder), click
   "Add file > Create new file", type `.github/workflows/build.yml` as the name,
   and paste in the contents of that file from this zip.
4. Commit. Open the "Actions" tab. A "Build mod" run starts by itself.
5. When it shows a green check, open the run and download the
   `starfleet-tech-jar` file at the bottom. Unzip it: the .jar inside is the mod.
6. Red X? Open the run, copy the error text, send it to Claude.

## Get the modpack running

1. Install Prism Launcher (prismlauncher.org) or the CurseForge app.
2. Create a new instance: Minecraft 1.20.1, loader Forge 47.x. Use Java 17
   (Prism can download it for you).
3. Add the mods from MODPACK_LIST.md (download from Modrinth or CurseForge,
   pick the 1.20.1 Forge file each time) into the instance's `mods` folder.
4. Put `starfleet_tech-0.1.0.jar` in the same `mods` folder.
5. Launch. Make a creative world and open the "Starfleet Tech" creative tab.
