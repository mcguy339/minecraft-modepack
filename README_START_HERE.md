# Starfleet Tech (Stage 4)

Not compiled or tested by the author. If the GitHub build fails, send the first red error.

## What is new
- PDA (right-click): Missions (27 missions, 5 chapters), Ship checklist, scan Database, Planets, and a
  scripted ship Computer you can type questions to. You get a PDA and Tricorder on first join.
- Tricorder scans now fill the database and unlock Fabricator blueprints.
- Fabricator: right-click cycles unlocked blueprints, sneak + right-click builds. Craft it with
  iron / redstone+glass+redstone / iron (shaped, iron rows top and bottom).
- Power grid: Fusion Reactor (fuel with Dilithium Crystals, 3000 energy each) + Power Conduits.
  Machines that touch the network draw power.
- Sensor Array (100 energy): nearby life signs and dilithium.
- Transporter Pads (300 energy): tricorder sets channel 1-8, empty hand beams to the next pad on the channel.
- 8 new breathable Class M planets: Vulcan, Risa, Bajor, Andoria, Cardassia, Betazed, Ferenginar, Qo'noS.
  They are in the Warp Console destination list.
- New textures, facing consoles, and tooltips on every item.

## Resource pack: starfleet-reskin-pack.zip
Futuristic look for Eureka parts (pilot stations, antigrav cells, thruster cores...).
Put it in the instance's resourcepacks folder and enable it in Options > Resource Packs.

## Updating the repo
Upload this zip's `src` folder (and gradle.properties) next to build.gradle on GitHub, commit, build.
Delete the old starfleet_tech jar before adding starfleet_tech-0.4.0.jar.
New planets only appear in worlds that load the new datapack data; if a planet says unavailable, make a new world.
