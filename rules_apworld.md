This file lists every "item" you can receive from others.\
It also lists every "location/achievement/check" (whatever you call it) you can have in your archipelago.\

**Note that the "soft logic" in the end of this file is just information sent to the server during seed generation to make sure your seed is not too difficult for you, you can always skip the requirements and should not care about it at all as a player.**

# Items

## Monster spawn traps

1000 : Golem_Crystal_Earth (2)\
1001 : Golem_Firesteel (2)\
1002 : Skeleton_Frost_Archer2 (2)\
1003 : Outlander_Berserker (2)\
1004 : Eye_Void (2)\
1005 : Zombie2 (6)\
1006 : Scarak_Broodmother (2)\
1007 : Scarak_Seeker (2)\
1008 : Yeti (2)\
1009 : Goblin_Duke\
1010 : Crawler_Void (4)

## Tier Upgraders

2000 : Progressive_Armorer (2)\
2001 : Progressive_Backpack(3)\
2002 : Progressive_Blacksmith (2)\
2003 : Campfire\
2004 : Chef_Stove\
2005 : Progressive_Farmer (3)\
2006 : Progressive_Furnace (2)\
2007 : Salvager\
2008 : Progressive_Tanning (2)\
2009 : Progressive_Workbench (3)

## Random loot

Loot marked "// items table" is not given directly : receiving it unlocks its row in the items table (/arch-items), where it can be collected as many times as the player needs.

3000 : Ore_Copper10 (3)\
3001 : Ore_Iron10 (3)\
3002 : Ore_Cobalt10 (3)\
3003 : Ore_Gold10 (3)\
3004 : Ore_Silver10 (3)\
3005 : Ore_Thorium10 (3)\
3006 : Ingredient_Hide_Soft10 (4)\
3007 : Ingredient_Hide_Light10 (4)\
3008 : Ingredient_Hide_Medium10 (4)\
3009 : Ingredient_Hide_Heavy10 (4)\
3010 : Ingredient_Chitin_Sturdy10 (4)\
3011 : Ingredient_Poop // Filler item\
3012 : Weapon_Flamethrower_Scrap\
3013 : Teleporter3 (10)\
3014 : Armor_Adamantite_Legs // items table\
3015 : Armor_Adamantite_Chest // items table\
3016 : Armor_Adamantite_Head // items table\
3017 : Armor_Adamantite_Hands // items table\
3018 : Weapon_Shield_Adamantite // items table\
3019 : Weapon_Axe_Cobalt\
3020 : Weapon_Sword_Copper\
3021 : Weapon_Shortbow_Combat\
3022 : Weapon_Daggers_Bone\
3023 : Weapon_Arrow_Crude30 (10)\
3024 : Weapon_Deployable_Healing_Totem (2)\
3025 : Repair_Kit2 (10)\
3026 : Plant_Seeds_Corn (2)\
3027 : Plant_Cactus_1 (2) // _1 does not stand for the fact it gives one. The location actually gives one, but Plant_Cactus_1 is the entire id of the item for Hytale\
3028 : Ingredient_Charcoal10 (10)\
3029 : Furniture_Village_Chest_Small2 (5)\
3030 : Plant_Crop_Wheat_Block3 (10)\
3031 : Food_Bread5 (10)\
3032 : Glider_Scrap\
3033 : Weapon_Daggers_Adamantite // items table\
3034 : Potion_Health_Large (10)\
3035 : Potion_Health_Small // items table\
3036 : Ingredient_Powder_Boom (15)\
3037 : Ingredient_Scraps (50)


# Locations

## Goal-only
7000 : complete_x_percent // only exists if goal is reach_x_percent. Needs (percent_goal * number of other locations of the seed / 100) locations collected, rounded down. Collecting it sends the goal to the server

If goal is kill_gobliterator, collecting kill_goblin_gobliterator_phase3 sends the goal to the server instead. In the locations table, the goal location is shown in the Goal tab.

## Monster Kill

1000 : kill_zombie\
1001 : kill_horse_skeleton_armored\
1002 : kill_zombie_burnt\
1003 : kill_golem_crystal_flame\
1004 : kill_golem_crystal_earth\
1005 : kill_golem_firesteel\
1006 : kill_golem_crystal_frost\
1007 : kill_skeleton_frost_archer\
1008 : kill_zombie_frost\
1010 : kill_outlander_berserker\
1011 : kill_outlander_brute\
1012 : kill_outlander_marauder\
1013 : kill_outlander_priest\
1014 : kill_outlander_stalker\
1015 : kill_golem_crystal_sand\
1016 : kill_zombie_sand\
1017 : kill_eye_void\
1018 : kill_scarak_broodmother\
1019 : kill_toad_rhino_magma\
1020 : kill_snake_marsh\
1021 : kill_yeti\
1023 : kill_bear_grizzly\
1024 : kill_skeleton_fighter\
1025 : kill_wolf_black_2\
1026 : kill_horse_skeleton\
1027 : kill_spawn_void\
1028 : kill_larva_void_5\
1029 : kill_spectre_void\
1030 : kill_rat_20\
1031 : kill_dungeon_goblin_scrapper_10\
1032 : kill_dungeon_goblin_mace_2\
1033 : kill_dungeon_goblin_miner_4\
1034 : kill_dungeon_goblin_burner\
1035 : kill_dungeon_goblin_guardian\
1036 : kill_dungeon_goblin_lobber\
1037 : kill_dungeon_goblin_turret\
1038 : kill_dungeon_feastmaster_boss\
1039 : kill_dungeon_goblin_lobber_patrol\
1040 : kill_goblin_gobliterator_phase1\
1041 : kill_goblin_gobliterator_phase2\
1042 : kill_goblin_gobliterator_phase3

## General kills

2000 : first_kill\
2001 : ten_kills\
2002 : thirty_kills\
2003 : fifty_kills\
2004 : seventy_kills\
2005 : hundred_kills

## Death achievements

3000 : death_fall\
3001 : death_drowning\
3002 : death_fire\
3003 : death_projectile

## Item possessed

### Agriculture

4000 : collect_watering_can\
4001 : collect_voidheart\
4002 : collect_fire_essence_5\
4003 : collect_ice_essence_50\
4004 : collect_life_essence_100\
4005 : collect_life_essence_500\
4006 : collect_void_essence_20\
4007 : collect_wheat_100\
4008 : collect_bucket\
4009 : collect_fishing_trap\
4010 : collect_kweebec_plush\
4011 : collect_tankard\
4012 : collect_spike_trap_10\
4013 : collect_corn_5\
4014 : collect_cactus_5\
4015 : collect_food_kebab_vegetable_20\
4016 : collect_furniture_crude_torch_10

### Materials

4017 : smelt_iron\
4018 : smelt_copper\
4019 : smelt_silver\
4020 : smelt_gold\
4021 : smelt_thorium\
4022 : smelt_cobalt

### Combat equipment

4023 : collect_armor_copper_head\
4024 : collect_armor_copper_hands\
4025 : collect_armor_copper_chest\
4026 : collect_armor_copper_legs\
4027 : collect_weapon_mace_copper\
4028 : collect_weapon_sword_copper\
4029 : collect_armor_iron_head\
4030 : collect_armor_iron_hands\
4031 : collect_armor_iron_chest\
4032 : collect_armor_iron_legs\
4033 : collect_weapon_mace_iron\
4034 : collect_weapon_sword_iron

### Kweebec trades

4041 : collect_kweebec_trade1\
4042 : collect_kweebec_trade2\
4043 : collect_kweebec_trade3\
4044 : collect_kweebec_trade4\
4045 : collect_kweebec_trade5\
4046 : collect_kweebec_trade6\
4047 : collect_kweebec_trade7\
4048 : collect_kweebec_trade8\
4049 : collect_kweebec_trade9

## Memories collected

5001 : memories_1\
...\
5150 : memories_150

## Regions explored

6000 : region_drifting_plains\
6001 : region_seedlings_woods\
6002 : region_the_fens\
6003 : region_golden_steppes\
6004 : region_badlands\
6005 : region_desolate_bassin\
6006 : region_crystalline_depths\
6007 : region_frostmarch_tundra\
6008 : region_boreal_reach\
6009 : region_the_everfrost\
6010 : region_cinder_wastes\
6011 : region_charred_woodlands

## Goblins repair

8000 : repair_goblin_lab_generator_found\
8001 : repair_goblin_lab_power\
8002 : repair_goblin_lab_recipe_a\
8003 : repair_goblin_lab_recipe_b\
8004 : repair_goblin_lab_recipe_c

### Indication :

In game, WorldMapTracker reports these regions as raw translation keys (map.region.* in server.lang), not display names.\
Mapping : Zone1_Tier1 to Zone1_Tier3 = Drifting Plains, Seedling Woods, The Fens ; Zone2_Tier1 to Zone2_Tier3 = Golden Steppes, Badlands, Desolate Basin ; Oceans = Crystalline Depths ; Zone3_Tier1 to Zone3_Tier3 = Frostmarch Tundra, Boreal Reach, The Everfrost ; Zone4_Tier4 and Zone4_Tier5 = Cinder Wastes, Charred Woodlands

# Soft logic
// prefix_* means "every achievement in the form prefix_<something>", it does not mean "one of the achievement in the form prefix_<something>*"

thirty_kills requires 2 Progressive Workbench, Campfire, 2 Progressive Blacksmith, 1 Progressive_Furnace, 1 Progressive Tanning, Weapon_Daggers_Bone, Weapon_Shortbow_Combat, 1 Weapon_Arrow_Crude30, Ingredient_Hide_Soft10, Ore_Iron10\
fifty_kills requires 2 Progressive Workbench, 2 Progressive_Blacksmith, 1 Progressive_Furnace, 1 Progressive Tanning, Ore_Cobalt10, Ingredient_Hide_Light10, Weapon_Daggers_Bone, Ingredient_Hide_Medium10, Ingredient_Chitin_Sturdy10\
seventy_kills and hundred_kills require 3 Progressive Workbench, 2 Progressive Blacksmith, 1 Progressive Furnace, 1 Progressive Tanning, Ore_Thorium10, Ingredient_Hide_Medium10, Ingredient_Hide_Heavy10, Ingredient_Chitin_Sturdy10

kill_bear_grizzly, kill_skeleton_fighter and kill_wolf_black_2 require : 1 Progressive Workbench, 1 Progressive Blacksmith, 1 Progressive Furnace\
kill_zombie_frost, kill_skeleton_frost_archer, kill_yeti require : 2 Progressive Armorer, 2 Progressive Backpack, 2 Progressive Blacksmith, 2 Progressive Furnace, 2 Progressive Tanning, 2 Progressive Workbench, Ore_Cobalt10, Ingredient_Hide_Medium10, Ingredient_Hide_Light10, Teleporter3\
kill_spawn_void, kill_eye_void, kill_larva_void_5, kill_spectre_void, kill_zombie_burnt, kill_zombie_sand, kill_scarak_broodmother, kill_toad_rhino_magma, kill_snake_marsh require : 1 Progressive Armorer, 1 Progressive Backpack, 1 Progressive Blacksmith, 1 Progressive Furnace, 1 Progressive Tanning, 2 Progressive Workbench, Ore_Iron10, Ingredient_Hide_Light10, Ingredient_Chitin_Sturdy10, Teleporter3\
complete_x_percent and all kill golem achievements except kill_golem_crystal_earth require : 2 Progressive_Armorer, 2 Progressive_Backpack, 2 Progressive_Blacksmith, 2 Progressive_Furnace, 2 Progressive_Tanning, 3 Progressive_Workbench, Ore_Thorium10, Ore_Cobalt10, Ingredient_Hide_Soft10, Ingredient_Hide_Light10, Ingredient_Hide_Medium10, Ingredient_Hide_Heavy10, Ingredient_Chitin_Sturdy10, 2 Teleporter3, Repair_Kit2\
All kill outlander, kill_horse_skeleton and kill_horse_skeleton_armored achievements require : 2 Progressive_Armorer, 2 Progressive_Backpack, 2 Progressive_Blacksmith, 2 Progressive_Furnace, 1 Progressive_Tanning, 2 Progressive_Workbench, Ore_Thorium10, Ore_Cobalt10, Ingredient_Hide_Soft10, Ingredient_Hide_Light10, Ingredient_Hide_Medium10, Ingredient_Hide_Heavy10, Ingredient_Chitin_Sturdy10, 1 Teleporter3\
kill_rat_20, kill_dungeon_feastmaster_boss and all kill_dungeon_goblin_* require : 2 Progressive_Armorer, 2 Progressive_Backpack, 2 Progressive_Blacksmith, 2 Progressive_Furnace, 1 Progressive_Tanning, 2 Progressive_Workbench, Ore_Thorium10, Ore_Cobalt10, Ingredient_Hide_Soft10, Ingredient_Hide_Light10, Ingredient_Hide_Medium10, Ingredient_Hide_Heavy10, Ingredient_Chitin_Sturdy10, 1 Teleporter3, Weapon_Daggers_Adamantite, Potion_Health_Small\
kill_goblin_gobliterator_phase* require : 2 Progressive_Armorer, 2 Progressive_Backpack, 2 Progressive_Blacksmith, 2 Progressive_Furnace, 1 Progressive_Tanning, 2 Progressive_Workbench, Ore_Thorium10, Ore_Cobalt10, Ingredient_Hide_Soft10, Ingredient_Hide_Light10, Ingredient_Hide_Medium10, Ingredient_Hide_Heavy10, Ingredient_Chitin_Sturdy10, 1 Teleporter3, Weapon_Daggers_Adamantite, Potion_Health_Small, Armor_Adamantite_*\
kill_golem_crystal_earth requires : Ore_Copper10, 1 Progressive_Workbench, 1 Progressive_Armorer, 1 Progressive_Blacksmith, 1 Progressive_Furnace

death_fire requires : Progressive_Workbench, Progressive_Furnace, Progressive_Armorer, Teleporter3

collect_watering_can require : 1 Progressive_Farmer, 1 Progressive_Furnace, Ore_Iron10, 1 Progressive_Workbench\
collect_fire_essence_5 and collect_ice_essence_50 require : 2 Progressive_Armorer, 2 Progressive_Blacksmith, 2 Progressive_Furnace, 2 Progressive_Workbench, Ore_Copper10, Ore_Iron10, Ore_Cobalt10, Ingredient_Hide_Soft10, Ingredient_Hide_Medium10, 2 Teleporter3\
collect_life_essence_100 require : 1 Progressive_Armorer, 1 Progressive_Blacksmith, 1 Progressive_Furnace, 2 Progressive_Workbench, Ore_Copper10, Ingredient_Hide_Soft10, 1 Progressive_Farmer\
collect_life_essence_500 require : 1 Progressive_Armorer, 1 Progressive_Blacksmith, 1 Progressive_Furnace, 1 Progressive_Workbench, Ore_Copper10, Ingredient_Hide_Soft10, 2 Progressive_Farmer, Teleporter3\
collect_voidheart and collect_void_essence_20 require : 2 Progressive_Armorer, 2 Progressive_Blacksmith, 2 Progressive_Furnace, 2 Progressive_Workbench, Ore_Copper10, Ore_Iron10, Ore_Cobalt10, Ingredient_Hide_Soft10, Ingredient_Hide_Medium10, 2 Teleporter3, Repair_Kit2\
collect_wheat_100 requires : 1 Progressive_Armorer, 1 Progressive_Blacksmith, 1 Progressive_Furnace, 1 Progressive_Workbench, Ore_Copper10, Ore_Iron10, Ingredient_Hide_Soft10, Teleporter3, 2 Progressive_Farmer\
collect_bucket requires : 1 Progressive_Workbench, Ore_Iron10, 1 Progressive_Furnace, 1 Progressive_Farmer\
collect_fishing_trap requires : 2 Progressive_Workbench, Ore_Iron10, 2 Progressive_Farmer, 2 Progressive_Armorer, 1 Progressive_Furnace\
collect_kweebec_plush requires : 1 Progressive_Workbench, 1 Progressive_Farmer\
collect_tankard requires : 1 Progressive_Workbench, 1 Progressive_Farmer, Ore_Iron10, Progressive_Furnace\
collect_spike_trap_10 requires : 1 Progressive_Workbench\
collect_corn_5 requires : 1 Progressive_Workbench, 2 Progressive_Farmer, Chef_Stove, Campfire\
collect_cactus_5 requires Teleporter3\
collect_food_kebab_vegetable_20 requires : 1 Progressive_Farmer, 1 Progressive_Workbench, Chef_Stove\
collect_furniture_crude_torch_10 requires : Progressive_Workbench\
smelt_iron requires : Ore_Iron10, Progressive_Furnace\
smelt_copper requires : Ore_Copper10, Progressive_Furnace\
smelt_silver requires : Ore_Silver10, Progressive_Furnace\
smelt_gold requires : Ore_Gold10, Progressive_Furnace\
smelt_thorium requires : Ore_Thorium10, Progressive_Furnace\
smelt_cobalt requires : Ore_Cobalt10, Progressive_Furnace\
collect_armor_copper_head collect_armor_copper_hands collect_armor_copper_chest collect_armor_copper_legs collect_weapon_mace_copper collect_weapon_sword_copper require : Progressive_Workbench, Progressive_Armorer, Progressive_Blacksmith, Progressive_Furnace, Ore_Copper10, Salvager\
collect_armor_iron_head collect_armor_iron_hands collect_armor_iron_chest collect_armor_iron_legs collect_weapon_mace_iron collect_weapon_sword_iron require : Progressive_Workbench, Progressive_Armorer, Progressive_Blacksmith, Progressive_Furnace, Ore_Iron10, Salvager\
collect_kweebec_trade{1,6} requires : 1 Progressive_Workbench, 1 Progressive_Farmer\
collect_kweebec_trade{7,9} requires : 2 Progressive_Workbench, 1 Teleporter3, 2 Progressive_Farmer

memories_1 to memories_10 require : nothing\
memories_11 to memories_30 require : Progressive_Workbench and Progressive_Furnace\
memories_31 to memories_60 require : 2 Progressive_Workbench, Progressive_Furnace, Campfire, Ore_Copper10, Ore_Iron10, Progressive_Blacksmith, Progressive_Armorer, Teleporter3\
memories_61 to memories_100 require : 2 Progressive_Workbench, Progressive_Furnace, Campfire, Ore_Copper10, Ore_Iron10, 2 Progressive_Blacksmith, 2 Progressive_Armorer, 3 Teleporter3\
memories_101 to memories_150 require : 2 Progressive_Workbench, Progressive_Furnace, Campfire, Ore_Copper10, Ore_Iron10, 2 Progressive_Blacksmith, 2 Progressive_Armorer, 5 Teleporter3, Ore_Iron10, Chef_Stove

6000 to 6002 require : nothing\
6003 to 6006 require : Progressive_Workbench, Progressive_Furnace and Teleporter3\
6007 to 6009 require : 2 Progressive_Workbench, Progressive_Furnace, Campfire, Ore_Copper10, Ore_Iron10, 2 Progressive_Blacksmith, 2 Progressive_Armorer, 3 Teleporter3\
6010 and 6011 require : 2 Progressive_Workbench, Progressive_Furnace, Campfire, Ore_Copper10, Ore_Iron10, 2 Progressive_Blacksmith, 2 Progressive_Armorer, 5 Teleporter3, Ore_Iron10, Chef_Stove

repair_goblin_lab_generator_found requires : nothing\
repair_goblin_lab_power requires : 2 Progressive Workbench, Campfire, 2 Progressive Blacksmith\
repair_goblin_lab_recipe_a requires : like memories_61\
repair_goblin_lab_recipe_b requires : like memories_101\
repair_goblin_lab_recipe_c requires : like kill_rat_20

# .yaml options :

goal : reach_x_percent or kill_gobliterator (any other value is reach_x_percent) //default : reach_x_percent\
percent_goal : number between 1 and 100, only used if goal is reach_x_percent //default : 80\
death_link : true or false\
traps : true or false\
death_locations : true or false\
memories : true or false\
memories_max : number between 1 and 150 //default : 150\
memories_every : number between 1 and 150 (and it adds for instance memories_1 memories_3... if it equal to 2) //default : 1\
regions : true or false

# How to determine the items pool

There is always all tier upgraders and their max number.\
There is always 5 teleporter3\
There is always all random loots but only one time (not max number).

Once this is given, if the player put death_link on, it gives once every trap (not max number).\
Then, it counts the total number of locations depending on the .yaml options page, and it adds the items in order (with traps only if they are activated), until their max number, until it fills 95% of the number of locations.\
The rest is automatically added as the filler item.
