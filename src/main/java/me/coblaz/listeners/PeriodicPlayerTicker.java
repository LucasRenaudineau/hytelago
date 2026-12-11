package me.coblaz.listeners;

import com.hypixel.hytale.component.Archetype;
import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.tick.EntityTickingSystem;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Runs a list of per-player tasks every {@code intervalSeconds}.
 *
 * The system is still called by Hytale on every tick for every player, but it
 * only adds the tick's duration to that player's timer and returns. Once the
 * timer reaches the interval, every task runs once, in order, and the timer
 * restarts. Each player has their own timer (started when they first tick), so
 * the work of several players is spread over different ticks instead of all
 * landing on the same one.
 */
public class PeriodicPlayerTicker extends EntityTickingSystem<EntityStore> {

    /** One piece of periodic work for one player. */
    @FunctionalInterface
    public interface PlayerTask {
        void run(
                @Nonnull PlayerRef          playerRef,
                @Nonnull Ref<EntityStore>   ref,
                @Nonnull Store<EntityStore> store
        );
    }

    private final Query<EntityStore> query =
            Archetype.of(Player.getComponentType(), PlayerRef.getComponentType());

    private final float            intervalSeconds;
    private final List<PlayerTask> tasks;

    // Seconds elapsed since each player's tasks last ran. A float[1] is used as a
    // mutable box so the per-tick update allocates nothing. Concurrent because
    // each world ticks on its own thread.
    private final Map<UUID, float[]> elapsedByPlayer = new ConcurrentHashMap<>();

    public PeriodicPlayerTicker(float intervalSeconds, @Nonnull PlayerTask... tasks) {
        this.intervalSeconds = intervalSeconds;
        this.tasks           = List.of(tasks);
    }

    @Override
    public void tick(
            float dt,
            int index,
            @Nonnull ArchetypeChunk<EntityStore> archetypeChunk,
            @Nonnull Store<EntityStore> store,
            @Nonnull CommandBuffer<EntityStore> commandBuffer
    ) {
        PlayerRef playerRef = archetypeChunk.getComponent(index, PlayerRef.getComponentType());
        if (playerRef == null) return;

        float[] elapsed = elapsedByPlayer.computeIfAbsent(playerRef.getUuid(), k -> new float[1]);
        elapsed[0] += dt;
        if (elapsed[0] < intervalSeconds) return;
        // Restart from zero rather than subtracting the interval: after a lag
        // spike the tasks run once, not several times in a row to catch up.
        elapsed[0] = 0f;

        Ref<EntityStore> ref = archetypeChunk.getReferenceTo(index);
        for (PlayerTask task : tasks) {
            try {
                task.run(playerRef, ref, store);
            } catch (Exception ex) {
                System.err.printf("[ArchipelagoMod] Periodic task failed for %s: %s%n",
                        playerRef.getUuid(), ex.getMessage());
                ex.printStackTrace();
            }
        }
    }

    @Nonnull
    @Override
    public Query<EntityStore> getQuery() {
        return query;
    }
}
