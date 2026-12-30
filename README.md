# BetterLeads (UNOFFICIAL)

Bring a villager home with a lead or guide a panda or turtle without a boat. These groups are enabled by default. Hostile mobs, ambient mobs, extra water creatures and leash chaining are opt-in. Vanilla leash targets stay available.

## Chain leashes

An operator can run `/betterleads chain-leashes true`. Lead a mob, hold a lead, then sneak and right-click another eligible mob nearby. The second mob becomes the holder of your nearby leads. Keep the mobs close so the leads do not snap.

## Configuration

Use `/betterleads merchants false` to disable the merchant extension. The other switches are `pandas`, `turtles`, `hostiles`, `ambients`, `water-creatures` and `chain-leashes`. Use `/betterleads reset` to restore defaults. Commands require permission level 2. You can also edit `config/betterleads.toml` while the game is closed.

## Installation and testing

Install on Fabric 1.21.1 with Fabric Loader 0.16.14 or later, Fabric API and Java 21. Install on the server for multiplayer or locally for singleplayer. Mod Menu is optional for local settings.

Alpha tested on a dedicated server with villagers, pandas, turtles, zombies, bats and cod, including a villager-to-cow leash transfer. The graphical menu, Enderman teleport protection and chains across restarts remain unverified.

## Credits

Unofficial port of [BetterLeads](https://modrinth.com/mod/betterleads) by quaoz, with contributions from solonovamax and emilyastranova. [Upstream](https://github.com/quaoz/BetterLeads) · [Port source](https://github.com/JustHari01/BetterLeads-1.21.1-Fabric-Port) · LGPL-3.0-only.

AI tools assisted with porting, testing, icon preparation and documentation.

## Build and changes

Build with Java 21 and Gradle 8.14.3 using `gradle build`. See NOTICE for the upstream revision. This port replaces the Quilt configuration dependency with a flat boolean TOML file. Save a copy of any customized legacy configuration before upgrading. Saving options writes the seven known settings.
