package me.coblaz.achievements;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.entity.ItemUtils;
import com.hypixel.hytale.server.core.inventory.InventoryComponent;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import me.coblaz.archipelago.ArchipelagoManager;
import me.coblaz.items.ItemReward;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class AchievementRegistry {

    private final String name;

    public AchievementRegistry(String name) {
        this.name = name;
    }

    // Internal State
    private final List<AchievementDefinition>                     definitions = new ArrayList<>();
    private final Map<String, Map<String, PlayerAchievementData>> playerData  = new ConcurrentHashMap<>();
    private final List<AchievementListener>                       listeners   = new ArrayList<>();

    private final Map<String, String> loadedSeeds = new ConcurrentHashMap<>();
    private static final String       NO_SEED     = "";

    private final Set<String> batching = ConcurrentHashMap.newKeySet();
    private final Set<String> dirty    = ConcurrentHashMap.newKeySet();

    // Registration (called at plugin startup)

    public void registerAchievement(@Nonnull AchievementDefinition def) {
        boolean duplicate = definitions.stream().anyMatch(d -> d.getId().equals(def.getId()));
        if (duplicate) {
            throw new IllegalArgumentException(
                    "[AchievementMod] Duplicate achievement id: '" + def.getId() + "'"
            );
        }
        definitions.add(def);
    }

    public void addListener(@Nonnull AchievementListener listener) {
        listeners.add(listener);
    }

    // Data access

    @Nonnull
    public List<AchievementDefinition> getDefinitions() {
        return Collections.unmodifiableList(definitions);
    }

    /** Returns (or creates) the mutable state for one player + one achievement. */
    @Nonnull
    public PlayerAchievementData getData(@Nonnull PlayerRef playerRef,
                                         @Nonnull String achievementId) {
        return getOrCreate(playerRef, achievementId);
    }

    @Nullable
    public AchievementDefinition findDefinition(@Nonnull String id) {
        return definitions.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst().orElse(null);
    }

    /**
     * The needed count of an achievement for this player. Equal to the
     * definition's, except for the goal whose count depends on the seed.
     */
    public int getNeededCount(@Nonnull PlayerRef playerRef,
                              @Nonnull AchievementDefinition def) {
        if (GoalAchievement.ID.equals(def.getId())) {
            Integer needed = ArchipelagoManager.INSTANCE.getGoalNeeded(playerKey(playerRef));
            if (needed != null) return needed;
        }
        return def.getNeededCount();
    }

    /**
     * The category (locations table tab) of an achievement for this player.
     * Equal to the definition's, except for the seed's goal location, which is
     * always in the Goal tab.
     */
    @Nonnull
    public String getCategory(@Nonnull PlayerRef playerRef,
                              @Nonnull AchievementDefinition def) {
        return GoalAchievement.isGoal(playerRef, def.getId()) ? Category.GOAL : def.getCategory();
    }

    // Game logic

    /**
     * Increases the progress counter for a player's achievement.
     * Does NOT automatically flip it to DONE; call refreshStatuses() for that
     * (LocationSync does it every few seconds and when /arch-locations opens).
     */
    public void incrementCount(@Nonnull PlayerRef playerRef,
                               @Nonnull String achievementId,
                               int amount) {
        getOrCreate(playerRef, achievementId).incrementCount(amount);
        savePlayer(playerRef);
    }

    /**
     * Directly overrides the status of a player's achievement.
     * Saves only if the status actually changed.
     */
    public void setStatus(@Nonnull PlayerRef playerRef,
                          @Nonnull String achievementId,
                          @Nonnull AchievementStatus status) {
        PlayerAchievementData data = getOrCreate(playerRef, achievementId);
        if (data.getStatus() == status) return;
        data.setStatus(status);
        savePlayer(playerRef);
    }

    /**
     * Scans all NOT_DONE achievements and flips them to DONE
     * if count >= neededCount. Saves only if at least one status changed.
     * Called by LocationSync (periodically and when /arch-locations opens).
     */
    public void refreshStatuses(@Nonnull PlayerRef playerRef) {
        boolean changed = false;
        for (AchievementDefinition def : definitions) {
            PlayerAchievementData data = getOrCreate(playerRef, def.getId());
            if (data.getStatus() == AchievementStatus.NOT_DONE
                    && data.getCount() >= getNeededCount(playerRef, def)) {
                data.setStatus(AchievementStatus.DONE);
                changed = true;
            }
        }
        if (changed) savePlayer(playerRef);
    }

    public void runBatched(@Nonnull PlayerRef playerRef, @Nonnull Runnable work) {
        String key = playerKey(playerRef);
        if (!batching.add(key)) {   // already inside a batch for this player
            work.run();
            return;
        }
        try {
            work.run();
        } finally {
            batching.remove(key);
            if (dirty.remove(key)) savePlayer(playerRef);
        }
    }

    /**
     * Marks every DONE achievement as COLLECTED and fires all listeners.
     * Returns the list of achievements that were just collected (so the UI
     * can display them to the player).
     */
    @Nonnull
    public List<AchievementDefinition> collectDoneAchievements(
            @Nonnull PlayerRef          playerRef,
            @Nonnull Ref<EntityStore>   ref,
            @Nonnull Store<EntityStore> store,
            boolean                     alsoCollectAlreadyCollected
    ) {
        return collectDoneAchievements(playerRef, ref, store, alsoCollectAlreadyCollected, null);
    }

    @Nonnull
    public List<AchievementDefinition> collectDoneAchievements(
            @Nonnull PlayerRef          playerRef,
            @Nonnull Ref<EntityStore>   ref,
            @Nonnull Store<EntityStore> store,
            boolean                     alsoCollectAlreadyCollected,
            @Nullable Set<String>       visibleIds
    ) {
        List<AchievementDefinition> justCollected = new ArrayList<>();

        for (AchievementDefinition def : definitions) {
            if (visibleIds != null && !visibleIds.contains(def.getId())) continue;
            if (collect(playerRef, ref, store, def, alsoCollectAlreadyCollected)) {
                justCollected.add(def);
            }
        }

        if (!justCollected.isEmpty()) savePlayer(playerRef);
        return justCollected;
    }

    /** True when the achievement can be collected right now (DONE, or COLLECTED and re-collectable). */
    public boolean canCollect(@Nonnull PlayerRef playerRef,
                              @Nonnull String    achievementId,
                              boolean            alsoCollectAlreadyCollected) {
        AchievementStatus status = getOrCreate(playerRef, achievementId).getStatus();
        return status == AchievementStatus.DONE
                || (status == AchievementStatus.COLLECTED && alsoCollectAlreadyCollected);
    }

    /**
     * Collects a single achievement (the per-row Collect button).
     * Returns false if the id is unknown or it cannot be collected right now.
     */
    public boolean collectOne(
            @Nonnull PlayerRef          playerRef,
            @Nonnull String             achievementId,
            @Nonnull Ref<EntityStore>   ref,
            @Nonnull Store<EntityStore> store,
            boolean                     alsoCollectAlreadyCollected
    ) {
        AchievementDefinition def = findDefinition(achievementId);
        if (def == null || !collect(playerRef, ref, store, def, alsoCollectAlreadyCollected)) return false;
        savePlayer(playerRef);
        return true;
    }

    /** Collects one achievement if possible, without saving. Returns true if it was collected. */
    private boolean collect(
            @Nonnull PlayerRef             playerRef,
            @Nonnull Ref<EntityStore>      ref,
            @Nonnull Store<EntityStore>    store,
            @Nonnull AchievementDefinition def,
            boolean                        alsoCollectAlreadyCollected
    ) {
        PlayerAchievementData data   = getOrCreate(playerRef, def.getId());
        AchievementStatus     status = data.getStatus();

        if (status == AchievementStatus.DONE) {
            data.setStatus(AchievementStatus.COLLECTED);
            fireListeners(playerRef, def);
            giveRewardItems(ref, store, def);
            return true;
        }
        if (status == AchievementStatus.COLLECTED && alsoCollectAlreadyCollected) {
            giveRewardItems(ref, store, def);
            return true;
        }
        return false;
    }

    /**
     * /arch-collect command: sets count = neededCount and immediately collects.
     * Returns false if the id is unknown or already collected.
     */
    public boolean forceCollect(
            @Nonnull PlayerRef          playerRef,
            @Nonnull String             achievementId,
            @Nonnull Ref<EntityStore>   ref,
            @Nonnull Store<EntityStore> store
    ) {
        AchievementDefinition def = findDefinition(achievementId);
        if (def == null) return false;

        PlayerAchievementData data = getOrCreate(playerRef, achievementId);

        data.setCount(getNeededCount(playerRef, def));
        data.setStatus(AchievementStatus.COLLECTED);
        fireListeners(playerRef, def);
        giveRewardItems(ref, store, def);
        savePlayer(playerRef);
        return true;
    }

    // Internals

    private void fireListeners(@Nonnull PlayerRef playerRef,
                               @Nonnull AchievementDefinition def) {
        for (AchievementListener listener : listeners) {
            try {
                listener.onAchievementCollected(playerRef, def);
            } catch (Exception e) {
                System.err.println("[AchievementMod] Listener error for '"
                        + def.getId() + "': " + e.getMessage());
            }
        }
    }

    @Nonnull
    private PlayerAchievementData getOrCreate(@Nonnull PlayerRef playerRef,
                                              @Nonnull String achievementId) {
        String key = playerKey(playerRef);
        loadIfNeeded(key);
        return playerData
                .computeIfAbsent(key, k -> new ConcurrentHashMap<>())
                .computeIfAbsent(achievementId, k -> new PlayerAchievementData());
    }

    /**
     * Makes sure the in-memory data of this player belongs to the seed they are
     * connected to right now. On the first access, and whenever the seed changed
     * since the last load (a connect to another seed), the in-memory data is
     * dropped and reloaded from that seed's file.
     */
    private void loadIfNeeded(@Nonnull String key) {
        // Save files are scoped to the connected seed. With no seed (player not
        // connected) there is nothing to load — the table starts empty.
        String seedId  = ArchipelagoManager.INSTANCE.getSeedId(key);
        String current = (seedId == null) ? NO_SEED : seedId;
        if (current.equals(loadedSeeds.get(key))) return;

        loadedSeeds.put(key, current);
        playerData.remove(key);
        if (seedId == null) return;
        Map<String, PlayerAchievementData> saved = AchievementSaveManager.load(seedId, name, key);
        if (!saved.isEmpty()) {
            playerData.put(key, new ConcurrentHashMap<>(saved));
        }
    }

    private void savePlayer(@Nonnull PlayerRef playerRef) {
        String key = playerKey(playerRef);
        // Inside runBatched(): just remember a save is due, it happens at the end.
        if (batching.contains(key)) {
            dirty.add(key);
            return;
        }
        // Only persist while connected to a seed; offline progress is not saved.
        String seedId = ArchipelagoManager.INSTANCE.getSeedId(key);
        if (seedId == null) return;
        // Never write data loaded for one seed into another seed's file.
        if (!seedId.equals(loadedSeeds.get(key))) return;

        Map<String, PlayerAchievementData> data = playerData.get(key);
        if (data == null) return;

        // The locations table is persisted with only the rows that exist in this
        // seed's slot data; the items registry is saved in full.
        Map<String, PlayerAchievementData> toSave = data;
        if ("locations".equals(name)) {
            toSave = new HashMap<>();
            for (Map.Entry<String, PlayerAchievementData> e : data.entrySet()) {
                if (ArchipelagoManager.INSTANCE.isLocationActive(key, e.getKey())) {
                    toSave.put(e.getKey(), e.getValue());
                }
            }
        }
        AchievementSaveManager.save(seedId, name, key, toSave);
    }

    /**
     * Drops the cached in-memory data and load flag for one player so the next
     * access reloads from the (now correct) per-seed file. Called on connect so a
     * reconnect to a different seed does not show the previous seed's progress.
     */
    public void invalidatePlayer(@Nonnull PlayerRef playerRef) {
        String key = playerKey(playerRef);
        playerData.remove(key);
        loadedSeeds.remove(key);
    }

    /**
     * Stable string key for the player map.
     */
    @Nonnull
    private String playerKey(@Nonnull PlayerRef playerRef) {
        return playerRef.getUuid().toString();
    }
    public void setCount(@Nonnull PlayerRef playerRef,
                         @Nonnull String achievementId,
                         int count) {
        PlayerAchievementData data = getOrCreate(playerRef, achievementId);
        int before = data.getCount();
        data.setCount(count);
        if (data.getCount() != before) savePlayer(playerRef);
    }

    private void giveRewardItems(
            @Nonnull Ref<EntityStore>      ref,
            @Nonnull Store<EntityStore>    store,
            @Nonnull AchievementDefinition def
    ) {
        if (def.getRewardItems().isEmpty()) return;

        InventoryComponent.Hotbar   hotbar   = store.getComponent(ref, InventoryComponent.Hotbar.getComponentType());
        InventoryComponent.Storage  storage  = store.getComponent(ref, InventoryComponent.Storage.getComponentType());
        InventoryComponent.Backpack backpack = store.getComponent(ref, InventoryComponent.Backpack.getComponentType());

        for (ItemReward reward : def.getRewardItems()) {
            ItemStack stack = new ItemStack(reward.itemId(), reward.quantity());

            if (hotbar   != null && hotbar.getInventory().canAddItemStack(stack)) {
                hotbar.getInventory().addItemStack(stack);
            } else if (storage  != null && storage.getInventory().canAddItemStack(stack)) {
                storage.getInventory().addItemStack(stack);
            } else if (backpack != null && backpack.getInventory().canAddItemStack(stack)) {
                backpack.getInventory().addItemStack(stack);
            }
            else {
                store.getExternalData().getWorld().execute(() -> { ItemUtils.throwItem(ref, stack, 0F /* throw speed */, store); });
            }
        }
    }
}