package me.coblaz.listeners;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.event.EventRegistry;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerInputActionEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import me.coblaz.commands.ArchItemsCommand;
import me.coblaz.commands.ArchLocationsCommand;

import javax.annotation.Nonnull;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Keybinds that open the same windows as /arch-locations and /arch-items.
 * They are declared in Server/InputActions/ (unbound by default) and the player
 * assigns them in Settings > Controls.
 */
public final class KeybindListener {

    // Input action ids: the file names in Server/InputActions/.
    public static final String OPEN_LOCATIONS = "Hytelago_OpenLocations";
    public static final String OPEN_ITEMS     = "Hytelago_OpenItems";

    private static final String HINT =
            "You can assign a keybind to opening this window in Settings > Controls > Hytelago";

    // The server cannot read the player's key settings: it only learns that a
    // keybind is assigned when the player presses it. Holds "<uuid>:<actionId>"
    // for every keybind pressed since the server started.
    private static final Set<String> PRESSED = ConcurrentHashMap.newKeySet();

    private KeybindListener() {
    }

    public static void register(@Nonnull EventRegistry events) {
        register(events, OPEN_LOCATIONS, ArchLocationsCommand::open);
        register(events, OPEN_ITEMS,     ArchItemsCommand::open);
    }

    /** Shown by /arch-locations and /arch-items until the player has used the matching keybind. */
    public static void hintIfNeverPressed(@Nonnull PlayerRef playerRef, @Nonnull String actionId) {
        if (PRESSED.contains(playerRef.getUuid() + ":" + actionId)) {
            return;
        }
        playerRef.sendMessage(Message.raw(HINT));
        System.out.println("[ArchipelagoMod] " + playerRef.getUsername() + ": " + HINT);
    }

    private static void register(@Nonnull EventRegistry events, @Nonnull String actionId, @Nonnull Opener opener) {
        // Runs on the player's world thread, like a command.
        events.register(PlayerInputActionEvent.Started.class, actionId, (PlayerInputActionEvent.Started event) -> {
            PlayerRef        playerRef = event.getPlayerRefComponent();
            Ref<EntityStore> ref       = event.getPlayerRef();
            PRESSED.add(playerRef.getUuid() + ":" + actionId);
            opener.open(playerRef, ref, ref.getStore());
        });
    }

    @FunctionalInterface
    private interface Opener {
        void open(@Nonnull PlayerRef playerRef, @Nonnull Ref<EntityStore> ref, @Nonnull Store<EntityStore> store);
    }
}
