# Hytelago mod

# Table of contents

- Description
- Download links
- In-game commands
- Set-up to play the mod
- Compiling the mod and contributing
- Items, locations, and rules logic

# Description

Hytelago is a Hytale mod developped for playing Archipelago, a multiworld randomizer.

# Download links

- hytelago.jar<br>
[Here on CurseForge](https://www.curseforge.com/hytale/mods/hytelago)

- Apworld (To generate it by yourself, zip the ./apworld/hytale folder and rename the output hytale.apworld) <br>
[Here in the github releases](https://github.com/LucasRenaudineau/hytelago/releases)

- .yaml (it is ./game_options.yaml)
[Here in the github releases](https://github.com/LucasRenaudineau/hytelago/releases)

- betterMap mod (recommended mod)<br>
[Here on curseforge](https://www.curseforge.com/hytale/mods/bettermap)

- InfiniteTeleporters (recommended mod)
[Here on curseforge](https://www.curseforge.com/hytale/mods/infinite-teleporters)

# In-game commands

/arch-help : lists the commands of Hytelago mod<br>
/arch-connect <ip address> <port> <player_name> [--password=<password>]: connects yourself to the archipelago server<br>
/arch-items : shows the items table<br>
/arch-locations : shows the locations table<br>
/arch-collect <achievementId> : force-collect an achievement (either from the item table or from the location table)<br>
/arch-set_count <count> <achievementId> : sets the count of an achievement to count<br>
/arch-set_state <achievementId> <NOT_DONE|DONE|COLLECTED> : changes the state of an achievement<br>
/arch-collect_first <n:int> : sets the first n locations of the table (goal excluded) to DONE, for testing<br>
/arch-death_link <on|off> : activate or deactivate death link<br>

# Set-up to play the mod

Mod tested on Hytale version : 0.8.1

Put the .jar of the last version in your Mods folder. Some mods are recommended : betterMap and InfiniteTeleporters.\
*Note : Hytelago overrides the assets of almost all workbenches and of the backpack upgrades to change their crafts and tier upgrades, so a lot of mods won't be compatible with it.*\
Send the hytale.apworld to your archipelago server host.\
In the .yaml, change the player name, and send it to the archipelago server host.\
*Note : If you don't know how to self host a Archipelago server, read [this guide](https://archipelago.gg/tutorial/Archipelago/setup_en).*\

Once in game, do /op self and then you can list the commands with /arch-help\
Once the server is hosted, you can connect using the arch-connect command.\
Always connect to the server when you join the world, as it won't send new locations you would have discovered while disconnected.\
See your advancement with /arch-locations and collect Workbench upgrader items, adamantite gear and small health potions with /arch-items\
The goal is set in the .yaml (Goal tab of /arch-locations):\
- goal: reach_x_percent : To release, complete reach_x_percent % of all your locations (you can see them in /arch-locations)\
- goal: kill_gobliterator : kill the third phase of the Gobliterator\
**TIP: You can add keybinds to /arch-items and /arch-locations in Settings > Controls > Hytelago**

You can safely quit the game, reconnect with /arch-connect and the items other players sent you during this time will be received. You need to reconnect to archipelago every time you reload your world.

# Compiling the mod and contributing/contact

To compile the mod, you'll need the HytaleServer.jar library in the ./libs folder at the root of the project.
In case you would want to contribute, don't bother contact me on Discord as I may not be active on Github, my pseudo is Coblaz.
The Archipelago discord server has a hytale post in future-game-design.

# Items, locations, and rules logic

All items, locations and their IDs are listed in the file rules_apworld.md<br>
