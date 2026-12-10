from __future__ import annotations

from typing import TYPE_CHECKING

from BaseClasses import Location

if TYPE_CHECKING:
    from .world import HytaleWorld

# IDs are contiguous within each range. If a location is ever removed, renumber the
# rest of its range so no holes remain, and keep this table in sync with
# ArchipelagoLocationMap.java and rules_apworld.md.
LOCATION_NAME_TO_ID: dict[str, int] = {
    # Goal
    "complete_x_percent":            7000,
    # Monster kill
    "kill_zombie":                   1000,
    "kill_horse_skeleton_armored":   1001,
    "kill_zombie_burnt":             1002,
    "kill_golem_crystal_flame":      1003,
    "kill_golem_crystal_earth":      1004,
    "kill_golem_firesteel":          1005,
    "kill_golem_crystal_frost":      1006,
    "kill_skeleton_frost_archer":    1007,
    "kill_zombie_frost":             1008,
    "kill_outlander_berserker":      1010,
    "kill_outlander_brute":          1011,
    "kill_outlander_marauder":       1012,
    "kill_outlander_priest":         1013,
    "kill_outlander_stalker":        1014,
    "kill_golem_crystal_sand":       1015,
    "kill_zombie_sand":              1016,
    "kill_eye_void":                 1017,
    "kill_scarak_broodmother": 1018,
    "kill_toad_rhino_magma":         1019,
    "kill_snake_marsh":              1020,
    "kill_yeti":                     1021,
    "kill_bear_grizzly": 1023,
    "kill_skeleton_fighter": 1024,
    "kill_wolf_black_2": 1025,
    "kill_horse_skeleton": 1026,
    "kill_spawn_void":               1027,
    "kill_larva_void_5":             1028,
    "kill_spectre_void":             1029,
    "kill_rat_20":                   1030,
    "kill_dungeon_goblin_scrapper_10": 1031,
    "kill_dungeon_goblin_mace_2":    1032,
    "kill_dungeon_goblin_miner_4":   1033,
    "kill_dungeon_goblin_burner":    1034,
    "kill_dungeon_goblin_guardian":  1035,
    "kill_dungeon_goblin_lobber":    1036,
    "kill_dungeon_goblin_turret":    1037,
    "kill_dungeon_feastmaster_boss": 1038,
    "kill_dungeon_goblin_lobber_patrol": 1039,
    "kill_goblin_gobliterator_phase1": 1040,
    "kill_goblin_gobliterator_phase2": 1041,
    "kill_goblin_gobliterator_phase3": 1042,
    # General kills
    "first_kill":    2000,
    "ten_kills":     2001,
    "thirty_kills":  2002,
    "fifty_kills":   2003,
    "seventy_kills": 2004,
    "hundred_kills": 2005,
    # Death achievements
    "death_fall":        3000,
    "death_drowning":    3001,
    "death_fire":        3002,
    "death_projectile":  3003,
    # Item possessed
    "collect_watering_can":           4000,
    "collect_voidheart":              4001,
    "collect_fire_essence_5":         4002,
    "collect_ice_essence_50":         4003,
    "collect_life_essence_100":       4004,
    "collect_life_essence_500":       4005,
    "collect_void_essence_20":        4006,
    "collect_wheat_100":              4007,
    "collect_bucket":                 4008,
    "collect_fishing_trap":           4009,
    "collect_kweebec_plush":          4010,
    "collect_tankard":                4011,
    "collect_spike_trap_10":          4012,
    "collect_corn_5":                 4013,
    "collect_cactus_5":               4014,
    "collect_food_kebab_vegetable_20":4015,
    "collect_furniture_crude_torch_10":4016,
    "smelt_iron":                     4017,
    "smelt_copper":                   4018,
    "smelt_silver":                   4019,
    "smelt_gold":                     4020,
    "smelt_thorium":                  4021,
    "smelt_cobalt":                   4022,
    "collect_armor_copper_head":      4023,
    "collect_armor_copper_hands":     4024,
    "collect_armor_copper_chest":     4025,
    "collect_armor_copper_legs":      4026,
    "collect_weapon_mace_copper":     4027,
    "collect_weapon_sword_copper":4028,
    "collect_armor_iron_head":        4029,
    "collect_armor_iron_hands":       4030,
    "collect_armor_iron_chest":       4031,
    "collect_armor_iron_legs":        4032,
    "collect_weapon_mace_iron":       4033,
    "collect_weapon_sword_iron":  4034,
    # Kweebec trades: plushies sold by every Kweebec merchant
    **{f"collect_kweebec_trade{i}": 4040 + i for i in range(1, 10)},
    **{f"memories_{i}": 5000 + i for i in range(1, 151)},
    # Regions explored
    "region_drifting_plains":    6000,
    "region_seedlings_woods":    6001,
    "region_the_fens":           6002,
    "region_golden_steppes":     6003,
    "region_badlands":           6004,
    "region_desolate_bassin":    6005,
    "region_crystalline_depths": 6006,
    "region_frostmarch_tundra":  6007,
    "region_boreal_reach":       6008,
    "region_the_everfrost":      6009,
    "region_cinder_wastes":      6010,
    "region_charred_woodlands":  6011,
    # Goblin lab repairs
    "repair_goblin_lab_generator_found": 8000,
    "repair_goblin_lab_power":           8001,
    "repair_goblin_lab_recipe_a":        8002,
    "repair_goblin_lab_recipe_b":        8003,
    "repair_goblin_lab_recipe_c":        8004,
}

class HytaleLocation(Location):
    game = "hytale"

# Active-location selection
#
# LOCATION_NAME_TO_ID above is the full catalogue of every location the game
# can ever offer. Which of those actually exist in a given seed depends on the
# player's yaml options, so the table is built fresh from the options below.
#
# Location-id ranges:
#   1000-1999  monster kills          (always)
#   2000-2999  general kill milestones (always)
#   3000-3999  death achievements      (death_locations)
#   4000-4999  item-possession         (always)
#   5000-5999  memories                (memories / memories_max / memories_every)
#   6000-6999  regions explored        (regions)
#   7000       goal: complete_x_percent (goal reach_x_percent)
#   8000-8999  goblin lab repairs     (always)

def get_active_location_names(world: HytaleWorld) -> list[str]:
    options = world.options
    active: list[str] = []

    for name, loc_id in LOCATION_NAME_TO_ID.items():
        if loc_id == 7000:
            if options.goal == "kill_gobliterator":
                continue
        elif 3000 <= loc_id <= 3999:
            if not options.death_locations:
                continue
        elif 5000 < loc_id <= 5999:
            if not options.memories:
                continue
            index = loc_id - 5000
            if index > options.memories_max.value:
                continue
            # memories_every == 2 keeps memories_1, memories_3, memories_5, ...
            if (index - 1) % options.memories_every.value != 0:
                continue
        elif 6000 <= loc_id <= 6999:
            if not options.regions:
                continue

        active.append(name)

    return active

# Creation

def create_all_locations(world: HytaleWorld) -> None:
    hytale_region = world.get_region("hytale")
    active = {name: LOCATION_NAME_TO_ID[name] for name in get_active_location_names(world)}
    hytale_region.add_locations(active, HytaleLocation)
