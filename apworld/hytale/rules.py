from __future__ import annotations

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .world import HytaleWorld

# Helpers

def _make_rule(player: int, *requirements: tuple[str, int] | str):
    """Return an access-rule function.

    Each requirement is either a bare item name (count=1) or a (name, count) tuple.
    """
    parsed: list[tuple[str, int]] = []
    for req in requirements:
        if isinstance(req, tuple):
            parsed.append(req)
        else:
            parsed.append((req, 1))

    def rule(state) -> bool:
        return all(state.has(item, player, count) for item, count in parsed)

    return rule

# Main entry point

def set_all_rules(world: HytaleWorld) -> None:
    player = world.player
    multiworld = world.multiworld

    # Only a subset of locations exists in any given seed (see locations.py),
    # so every rule is guarded against missing locations.
    existing = {loc.name for loc in multiworld.get_locations(player)}

    def set_rule(location_name: str, *requirements: tuple[str, int] | str) -> None:
        if location_name not in existing:
            return
        multiworld.get_location(location_name, player).access_rule = _make_rule(
            player, *requirements
        )

    def apply_rule(location_name: str, rule) -> None:
        if location_name in existing:
            multiworld.get_location(location_name, player).access_rule = rule

    # General kill milestones

    set_rule(
        "thirty_kills",
        ("Progressive_Workbench", 2),
        "Campfire",
        ("Progressive_Blacksmith", 2),
        "Progressive_Furnace",
        "Progressive_Tanning",
        "Weapon_Daggers_Bone",
        "Weapon_Shortbow_Combat",
        "Weapon_Arrow_Crude30",
        "Ingredient_Hide_Soft10",
        "Ore_Iron10",
    )

    set_rule(
        "fifty_kills",
        ("Progressive_Workbench", 2),
        ("Progressive_Blacksmith", 2),
        "Progressive_Furnace",
        "Progressive_Tanning",
        "Ore_Cobalt10",
        "Ingredient_Hide_Light10",
        "Weapon_Daggers_Bone",
        "Ingredient_Hide_Medium10",
        "Ingredient_Chitin_Sturdy10",
    )

    _hard_kills = _make_rule(
        player,
        ("Progressive_Workbench", 3),
        ("Progressive_Blacksmith", 2),
        "Progressive_Furnace",
        "Progressive_Tanning",
        "Ore_Thorium10",
        "Ingredient_Hide_Medium10",
        "Ingredient_Hide_Heavy10",
        "Ingredient_Chitin_Sturdy10",
    )
    for loc in ("seventy_kills", "hundred_kills"):
        apply_rule(loc, _hard_kills)

    # Monster kills in cold biome

    _frost_kills = _make_rule(
        player,
        ("Progressive_Armorer", 2),
        ("Progressive_Backpack", 2),
        ("Progressive_Blacksmith", 2),
        ("Progressive_Furnace", 2),
        ("Progressive_Tanning", 2),
        ("Progressive_Workbench", 2),
        "Ore_Cobalt10",
        "Ingredient_Hide_Medium10",
        "Ingredient_Hide_Light10",
        "Teleporter3",
    )
    for loc in ("kill_zombie_frost", "kill_skeleton_frost_archer", "kill_yeti"):
        apply_rule(loc, _frost_kills)

    # Monster kill in sand and magma zones

    _easy_kills = _make_rule(
        player,
        "Progressive_Workbench",
        "Progressive_Blacksmith",
        "Progressive_Furnace"
    )
    for loc in ("kill_bear_grizzly", "kill_skeleton_fighter", "kill_wolf_black_2"):
        apply_rule(loc, _easy_kills)

    _mid_kills = _make_rule(
        player,
        "Progressive_Armorer",
        "Progressive_Backpack",
        "Progressive_Blacksmith",
        "Progressive_Furnace",
        "Progressive_Tanning",
        ("Progressive_Workbench", 2),
        "Ore_Iron10",
        "Ingredient_Hide_Light10",
        "Ingredient_Chitin_Sturdy10",
        "Teleporter3",
    )
    for loc in (
        "kill_spawn_void",
        "kill_eye_void",
        "kill_larva_void_5",
        "kill_spectre_void",
        "kill_zombie_burnt",
        "kill_zombie_sand",
        "kill_scarak_broodmother",
        "kill_toad_rhino_magma",
        "kill_snake_marsh",
    ):
        apply_rule(loc, _mid_kills)

    # Monster kill for high tier golems, and the goal location

    _elite_kills = _make_rule(
        player,
        ("Progressive_Armorer", 2),
        ("Progressive_Backpack", 2),
        ("Progressive_Blacksmith", 2),
        ("Progressive_Furnace", 2),
        ("Progressive_Tanning", 2),
        ("Progressive_Workbench", 3),
        "Ore_Thorium10",
        "Ore_Cobalt10",
        "Ingredient_Hide_Soft10",
        "Ingredient_Hide_Light10",
        "Ingredient_Hide_Medium10",
        "Ingredient_Hide_Heavy10",
        "Ingredient_Chitin_Sturdy10",
        ("Teleporter3", 2),
        "Repair_Kit2",
    )
    for loc in (
        "kill_golem_crystal_flame",
        "kill_golem_firesteel",
        "kill_golem_crystal_frost",
        "kill_golem_crystal_sand",
        "complete_x_percent",
    ):
        apply_rule(loc, _elite_kills)

    # Monster kill for outlanders or rare horses from devastated lands

    _outlander_reqs = (
        ("Progressive_Armorer", 2),
        ("Progressive_Backpack", 2),
        ("Progressive_Blacksmith", 2),
        ("Progressive_Furnace", 2),
        "Progressive_Tanning",
        ("Progressive_Workbench", 2),
        "Ore_Thorium10",
        "Ore_Cobalt10",
        "Ingredient_Hide_Soft10",
        "Ingredient_Hide_Light10",
        "Ingredient_Hide_Medium10",
        "Ingredient_Hide_Heavy10",
        "Ingredient_Chitin_Sturdy10",
        "Teleporter3",
    )
    _outlander_kills = _make_rule(player, *_outlander_reqs)
    for loc in (
        "kill_outlander_berserker",
        "kill_outlander_brute",
        "kill_outlander_marauder",
        "kill_outlander_priest",
        "kill_outlander_stalker",
        "kill_horse_skeleton_armored",
        "kill_horse_skeleton"
    ):
        apply_rule(loc, _outlander_kills)

    # Monster kill for rats and goblin dungeons: outlander requirements plus
    # adamantite daggers and small health potions

    _dungeon_reqs = (
        *_outlander_reqs,
        "Weapon_Daggers_Adamantite",
        "Potion_Health_Small",
    )
    _dungeon_kills = _make_rule(player, *_dungeon_reqs)
    for loc in (
        "kill_rat_20",
        "kill_dungeon_goblin_scrapper_10",
        "kill_dungeon_goblin_mace_2",
        "kill_dungeon_goblin_miner_4",
        "kill_dungeon_goblin_burner",
        "kill_dungeon_goblin_guardian",
        "kill_dungeon_goblin_lobber",
        "kill_dungeon_goblin_turret",
        "kill_dungeon_feastmaster_boss",
        "kill_dungeon_goblin_lobber_patrol",
    ):
        apply_rule(loc, _dungeon_kills)

    # Gobliterator boss: dungeon requirements plus the full adamantite armor

    _gobliterator_kills = _make_rule(
        player,
        *_dungeon_reqs,
        "Armor_Adamantite_Head",
        "Armor_Adamantite_Chest",
        "Armor_Adamantite_Hands",
        "Armor_Adamantite_Legs",
    )
    for loc in (
        "kill_goblin_gobliterator_phase1",
        "kill_goblin_gobliterator_phase2",
        "kill_goblin_gobliterator_phase3",
    ):
        apply_rule(loc, _gobliterator_kills)

    # Monster kill for earth golem

    set_rule(
        "kill_golem_crystal_earth",
        "Ore_Copper10",
        "Progressive_Workbench",
        "Progressive_Armorer",
        "Progressive_Blacksmith",
        "Progressive_Furnace",
    )

    # kill_zombie
    # have no stated requirements – always accessible.

    # Death achievement

    _fire_death = _make_rule(
        player,
        "Progressive_Workbench",
        "Progressive_Furnace",
        "Progressive_Armorer",
        "Teleporter3",
    )
    for loc in ("death_fire",):
        apply_rule(loc, _fire_death)

    # death_fall, death_drowning, death_projectile
    # have no stated requirements.

    # Item possessed

    set_rule(
        "collect_watering_can",
        "Progressive_Farmer",
        "Progressive_Furnace",
        "Ore_Iron10",
        "Progressive_Workbench",
    )

    # collect_fire_essence_5 and collect_ice_essence_50 share the same rule
    _fire_ice_essence = _make_rule(
        player,
        ("Progressive_Armorer", 2),
        ("Progressive_Blacksmith", 2),
        ("Progressive_Furnace", 2),
        ("Progressive_Workbench", 2),
        "Ore_Copper10",
        "Ore_Iron10",
        "Ore_Cobalt10",
        "Ingredient_Hide_Soft10",
        "Ingredient_Hide_Medium10",
        ("Teleporter3", 2),
    )
    for loc in ("collect_fire_essence_5", "collect_ice_essence_50"):
        apply_rule(loc, _fire_ice_essence)

    set_rule(
        "collect_life_essence_100",
        "Progressive_Armorer",
        "Progressive_Blacksmith",
        "Progressive_Furnace",
        ("Progressive_Workbench", 2),
        "Ore_Copper10",
        "Ingredient_Hide_Soft10",
        "Progressive_Farmer",
    )

    set_rule(
        "collect_life_essence_500",
        "Progressive_Armorer",
        "Progressive_Blacksmith",
        "Progressive_Furnace",
        "Progressive_Workbench",
        "Ore_Copper10",
        "Ingredient_Hide_Soft10",
        ("Progressive_Farmer", 2),
        "Teleporter3",
    )

    # collect_voidheart and collect_void_essence_20 share the same rule
    _void_rule = _make_rule(
        player,
        ("Progressive_Armorer", 2),
        ("Progressive_Blacksmith", 2),
        ("Progressive_Furnace", 2),
        ("Progressive_Workbench", 2),
        "Ore_Copper10",
        "Ore_Iron10",
        "Ore_Cobalt10",
        "Ingredient_Hide_Soft10",
        "Ingredient_Hide_Medium10",
        ("Teleporter3", 2),
        "Repair_Kit2",
    )
    for loc in ("collect_voidheart", "collect_void_essence_20"):
        apply_rule(loc, _void_rule)

    set_rule(
        "collect_wheat_100",
        "Progressive_Armorer",
        "Progressive_Blacksmith",
        "Progressive_Furnace",
        "Progressive_Workbench",
        "Ore_Copper10",
        "Ore_Iron10",
        "Ingredient_Hide_Soft10",
        "Teleporter3",
        ("Progressive_Farmer", 2),
    )

    set_rule(
        "collect_bucket",
        "Progressive_Workbench",
        "Ore_Iron10",
        "Progressive_Furnace",
        "Progressive_Farmer",
    )

    set_rule(
        "collect_fishing_trap",
        ("Progressive_Workbench", 2),
        "Ore_Iron10",
        ("Progressive_Farmer", 2),
        ("Progressive_Armorer", 2),
        "Progressive_Furnace",
    )

    set_rule(
        "collect_kweebec_plush",
        "Progressive_Workbench",
        "Progressive_Farmer",
    )

    set_rule(
        "collect_tankard",
        "Progressive_Workbench",
        "Progressive_Farmer",
        "Ore_Iron10",
        "Progressive_Furnace",
    )

    set_rule("collect_spike_trap_10", "Progressive_Workbench")

    _farm_cooking = _make_rule(
        player,
        "Progressive_Workbench",
        ("Progressive_Farmer", 2),
        "Chef_Stove",
        "Campfire",
    )
    apply_rule("collect_corn_5", _farm_cooking)

    set_rule("collect_cactus_5", "Teleporter3")

    set_rule(
        "collect_food_kebab_vegetable_20",
        "Progressive_Farmer",
        "Progressive_Workbench",
        "Chef_Stove",
    )

    set_rule("collect_furniture_crude_torch_10", "Progressive_Workbench")

    # Smelting

    set_rule("smelt_iron",   "Ore_Iron10",   "Progressive_Furnace")
    set_rule("smelt_copper", "Ore_Copper10", "Progressive_Furnace")
    set_rule("smelt_silver", "Ore_Silver10", "Progressive_Furnace")
    set_rule("smelt_gold",   "Ore_Gold10",   "Progressive_Furnace")
    set_rule("smelt_thorium","Ore_Thorium10","Progressive_Furnace")
    set_rule("smelt_cobalt", "Ore_Cobalt10", "Progressive_Furnace")

    # Copper gear

    _copper_gear = _make_rule(
        player,
        "Progressive_Workbench",
        "Progressive_Armorer",
        "Progressive_Blacksmith",
        "Progressive_Furnace",
        "Ore_Copper10",
        "Salvager",
    )
    for loc in (
        "collect_armor_copper_head",
        "collect_armor_copper_hands",
        "collect_armor_copper_chest",
        "collect_armor_copper_legs",
        "collect_weapon_mace_copper",
        "collect_weapon_sword_copper",
    ):
        apply_rule(loc, _copper_gear)

    # Iron gear

    _iron_gear = _make_rule(
        player,
        "Progressive_Workbench",
        "Progressive_Armorer",
        "Progressive_Blacksmith",
        "Progressive_Furnace",
        "Ore_Iron10",
        "Salvager",
    )
    for loc in (
        "collect_armor_iron_head",
        "collect_armor_iron_hands",
        "collect_armor_iron_chest",
        "collect_armor_iron_legs",
        "collect_weapon_mace_iron",
        "collect_weapon_sword_iron",
    ):
        apply_rule(loc, _iron_gear)

    # Kweebec trades: plushies bought with life essence from Kweebec merchants

    _kweebec_trades_cheap = _make_rule(
        player,
        "Progressive_Workbench",
        "Progressive_Farmer",
    )
    for i in range(1, 7):
        apply_rule(f"collect_kweebec_trade{i}", _kweebec_trades_cheap)

    _kweebec_trades_expensive = _make_rule(
        player,
        ("Progressive_Workbench", 2),
        "Teleporter3",
        ("Progressive_Farmer", 2),
    )
    for i in range(7, 10):
        apply_rule(f"collect_kweebec_trade{i}", _kweebec_trades_expensive)

    # Tier 1 — memories_1–10: no requirements (freely accessible by default)

    # Tier 2 — memories_11–30
    _memories_t2 = _make_rule(
        player,
        "Progressive_Workbench",
        "Progressive_Furnace",
    )
    for i in range(11, 31):
        apply_rule(f"memories_{i}", _memories_t2)

    # Tier 3 — memories_31–60
    _memories_t3 = _make_rule(
        player,
        ("Progressive_Workbench", 2),
        "Progressive_Furnace",
        "Campfire",
        "Ore_Copper10",
        "Ore_Iron10",
        "Progressive_Blacksmith",
        "Progressive_Armorer",
        "Teleporter3",
    )
    for i in range(31, 61):
        apply_rule(f"memories_{i}", _memories_t3)

    # Tier 4 — memories_61–100
    _memories_t4 = _make_rule(
        player,
        ("Progressive_Workbench", 2),
        "Progressive_Furnace",
        "Campfire",
        "Ore_Copper10",
        "Ore_Iron10",
        ("Progressive_Blacksmith", 2),
        ("Progressive_Armorer", 2),
        ("Teleporter3", 3),
    )
    for i in range(61, 101):
        apply_rule(f"memories_{i}", _memories_t4)

    # Tier 5 — memories_101–150
    # Note: Ore_Iron10 appeared twice in the spec; kept once (redundant duplicate).
    _memories_t5 = _make_rule(
        player,
        ("Progressive_Workbench", 2),
        "Progressive_Furnace",
        "Campfire",
        "Ore_Copper10",
        "Ore_Iron10",
        ("Progressive_Blacksmith", 2),
        ("Progressive_Armorer", 2),
        ("Teleporter3", 5),
        "Chef_Stove",
    )
    for i in range(101, 151):
        apply_rule(f"memories_{i}", _memories_t5)

    # Regions explored

    # region_drifting_plains, region_seedlings_woods, region_the_fens (6000–6002):
    # no requirements – always accessible.

    # 6003–6006
    _regions_mid = _make_rule(
        player,
        "Progressive_Workbench",
        "Progressive_Furnace",
        "Teleporter3",
    )
    for loc in (
        "region_golden_steppes",
        "region_badlands",
        "region_desolate_bassin",
        "region_crystalline_depths",
    ):
        apply_rule(loc, _regions_mid)

    # 6007–6009 share the same requirements as memories tier 4
    for loc in (
        "region_frostmarch_tundra",
        "region_boreal_reach",
        "region_the_everfrost",
    ):
        apply_rule(loc, _memories_t4)

    # 6010–6011 share the same requirements as memories tier 5
    for loc in ("region_cinder_wastes", "region_charred_woodlands"):
        apply_rule(loc, _memories_t5)

    # Goblin lab repairs

    # repair_goblin_lab_generator_found: no requirements – always accessible.

    set_rule(
        "repair_goblin_lab_power",
        ("Progressive_Workbench", 2),
        "Campfire",
        ("Progressive_Blacksmith", 2),
    )

    # Boiler, Engine and Compressor share the rules of memories_61,
    # memories_101 and kill_rat_20
    apply_rule("repair_goblin_lab_recipe_a", _memories_t4)
    apply_rule("repair_goblin_lab_recipe_b", _memories_t5)
    apply_rule("repair_goblin_lab_recipe_c", _dungeon_kills)


    # Completion condition
    # reach_x_percent: collect complete_x_percent (percent_goal % of the other
    # locations done), it shares the elite rule above.
    # kill_gobliterator: kill the Gobliterator's phase 3.
    if world.options.goal == "kill_gobliterator":
        world.multiworld.completion_condition[player] = _gobliterator_kills
    else:
        world.multiworld.completion_condition[player] = _elite_kills
