package me.coblaz.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.protocol.packets.interface_.EventTitleStyle;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import me.coblaz.achievements.LocationSync;
import me.coblaz.achievements.Registries;
import me.coblaz.archipelago.ArchipelagoManager;
import me.coblaz.listeners.KeybindListener;
import me.coblaz.ui.AchievementListPage;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class ArchLocationsCommand extends AbstractPlayerCommand {

    public ArchLocationsCommand() {
        super("arch-locations", "Opens your achievements (locations) list", false);
    }

    @Override
    protected void execute(
            @NonNullDecl CommandContext     ctx,
            @NonNullDecl Store<EntityStore> store,
            @NonNullDecl Ref<EntityStore>   ref,
            @NonNullDecl PlayerRef          playerRef,
            @NonNullDecl World              world
    ) {
        open(playerRef, ref, store);
        KeybindListener.hintIfNeverPressed(playerRef, KeybindListener.OPEN_LOCATIONS);
    }

    /** Opens the locations table. Used by /arch-locations and by its keybind. */
    public static void open(
            @NonNullDecl PlayerRef          playerRef,
            @NonNullDecl Ref<EntityStore>   ref,
            @NonNullDecl Store<EntityStore> store
    ) {
        Player player = store.getComponent(ref, Player.getComponentType());

        // The locations table only exists once the AP server has confirmed the
        // slot and told us which locations this seed contains. Before that there
        // is no seed to mirror, so show nothing rather than the full catalogue.
        if (!ArchipelagoManager.INSTANCE.isConnected(playerRef)) {
            EventTitleUtil.showEventTitleToPlayer(
                    playerRef,
                    Message.raw("Not connected to Archipelago."),
                    Message.raw("Run /arch-connect first to load your locations."),
                    EventTitleStyle.Major);
            return;
        }

        // The same sync PeriodicPlayerTicker runs every few seconds, run once
        // more now so the table is exactly up to date when it opens.
        LocationSync.run(playerRef, ref, store);

        // Only the locations that exist in the connected seed (built from the
        // slot data) are shown and collectable.
        player.getPageManager().openCustomPage(ref, store,
                new AchievementListPage(playerRef, Registries.LOCATIONS, false,
                        LocationSync.visibleLocationIds(playerRef)));
    }
}
