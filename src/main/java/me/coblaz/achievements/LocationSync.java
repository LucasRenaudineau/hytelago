package me.coblaz.achievements;

import com.hypixel.hytale.builtin.adventure.memories.MemoriesPlugin;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.InventoryComponent;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.WorldMapTracker;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import me.coblaz.archipelago.ArchipelagoManager;

import javax.annotation.Nonnull;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Brings a player's locations table up to date and sends every new location
 * check to the Archipelago server.
 *
 * Run every few seconds by PeriodicPlayerTicker, and by /arch-locations right
 * before it opens the table. One run:
 *   1. reads the progress Hytale fires no usable event for (items held,
 *      memories, discovered regions, goblin lab repair flags, goal count)
 *      and writes it into the counts,
 *   2. flips every NOT_DONE location whose count is reached to DONE,
 *   3. collects every DONE location
 *
 * Does nothing while the player is not connected to a seed. All the changes of
 * one run are saved to the player's file at most once, at the end.
 */
public final class LocationSync {

    // itemId (lowercase) -> the property achievements that count it. Built once.
    private static final Map<String, List<LocationsPropertyAchievements.Entry>> PROPERTY_ENTRIES_BY_ITEM =
            LocationsPropertyAchievements.ALL.stream()
                    .collect(Collectors.groupingBy(e -> e.itemId().toLowerCase()));

    public static void run(
            @Nonnull PlayerRef          playerRef,
            @Nonnull Ref<EntityStore>   ref,
            @Nonnull Store<EntityStore> store
    ) {
        // The table only exists once the AP server has confirmed the slot.
        if (!ArchipelagoManager.INSTANCE.isConnected(playerRef)) return;
        if (!ref.isValid()) return;

        AchievementRegistry reg        = Registries.LOCATIONS;
        Set<String>         visibleIds = visibleLocationIds(playerRef);

        reg.runBatched(playerRef, () -> {
            syncItemCounts(reg, playerRef, ref, store);
            syncMemoriesCount(reg, playerRef);
            syncRegions(reg, playerRef, ref, store);
            RepairAchievements.syncRepairFlags(reg, playerRef);
            GoalAchievement.syncCount(reg, playerRef, visibleIds);

            reg.refreshStatuses(playerRef);
            List<AchievementDefinition> collected =
                    reg.collectDoneAchievements(playerRef, ref, store, false, visibleIds);

            // Collecting raised the goal's count: recount now so the goal can
            // complete in this run instead of the next one.
            if (!collected.isEmpty()) {
                GoalAchievement.syncCount(reg, playerRef, visibleIds);
                reg.refreshStatuses(playerRef);
                reg.collectDoneAchievements(playerRef, ref, store, false, visibleIds);
            }
        });
    }

    /**
     * The registered achievement ids whose AP location is part of this player's
     * seed. Every id when the connected seed sent no slot data (legacy
     * "every location is live" fallback), none when not connected.
     */
    @Nonnull
    public static Set<String> visibleLocationIds(@Nonnull PlayerRef playerRef) {
        return Registries.LOCATIONS.getDefinitions().stream()
                .map(AchievementDefinition::getId)
                .filter(id -> ArchipelagoManager.INSTANCE.isLocationActive(playerRef, id))
                .collect(Collectors.toSet());
    }

    /** Sets each property achievement's count to how many of its item the player holds right now. */
    private static void syncItemCounts(
            @Nonnull AchievementRegistry reg,
            @Nonnull PlayerRef           playerRef,
            @Nonnull Ref<EntityStore>    ref,
            @Nonnull Store<EntityStore>  store
    ) {
        InventoryComponent.Hotbar   hotbar   = store.getComponent(ref, InventoryComponent.Hotbar.getComponentType());
        InventoryComponent.Storage  storage  = store.getComponent(ref, InventoryComponent.Storage.getComponentType());
        InventoryComponent.Backpack backpack = store.getComponent(ref, InventoryComponent.Backpack.getComponentType());

        for (Map.Entry<String, List<LocationsPropertyAchievements.Entry>> group : PROPERTY_ENTRIES_BY_ITEM.entrySet()) {
            Predicate<ItemStack> match = item -> group.getKey().equalsIgnoreCase(item.getItemId());

            int count = 0;
            if (hotbar   != null) count += hotbar.getInventory().countItemStacks(match);
            if (storage  != null) count += storage.getInventory().countItemStacks(match);
            if (backpack != null) count += backpack.getInventory().countItemStacks(match);

            for (LocationsPropertyAchievements.Entry entry : group.getValue()) {
                reg.setCount(playerRef, entry.achievementId(), count);
            }
        }
    }

    private static void syncMemoriesCount(@Nonnull AchievementRegistry reg, @Nonnull PlayerRef playerRef) {
        // getMemoriesLevel() returns a stepped *level* (1, 2, 3…) derived from the
        // MemoriesAmountPerLevel thresholds, not the raw memory count. The milestone
        // achievements (memories_1…150) expect the actual count, so use the recorded
        // memory set size directly.
        int count = MemoriesPlugin.get().getRecordedMemories().size();
        MemoriesAchievements.updateMemoriesCount(reg, playerRef, count);
    }

    private static void syncRegions(
            @Nonnull AchievementRegistry reg,
            @Nonnull PlayerRef           playerRef,
            @Nonnull Ref<EntityStore>    ref,
            @Nonnull Store<EntityStore>  store
    ) {
        // Every region the player has ever entered, not just the one they are
        // standing in right now.
        Player player = store.getComponent(ref, Player.getComponentType());
        if (player != null) {
            RegionsAchievements.syncDiscoveredRegions(
                    reg, playerRef, player.getPlayerConfigData().getDiscoveredZones());
        }

        WorldMapTracker.ZoneDiscoveryInfo zone = playerRef.getWorldMapTracker().getCurrentZone();
        if (zone == null) return;
        RegionsAchievements.incrementCurrentRegion(reg, playerRef, zone.regionName());
    }

    private LocationSync() {}
}
