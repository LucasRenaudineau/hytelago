package me.coblaz.listeners;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.event.EventRegistry;
import com.hypixel.hytale.protocol.packets.interface_.EventTitleStyle;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import me.coblaz.archipelago.ArchipelagoManager;

import javax.annotation.Nonnull;
import java.awt.Color;

public final class WelcomeMessage {

    private static final String TEXT = String.join("\n",
            "You are playing Hytelago. Your goal is defined in your .yaml (default: kill the gobliterator).",
            "",
            "To connect to your archipelago host, use /arch-connect",
            "To see your progression, type /arch-locations",
            "To see your received workbench upgrader items, type /arch-items",
            "Tips: you can keybind last two commands in Settings > Controls > Hytelago",
            "For any help with commands, type /arch-help",
            "",
            "For any suggestions/bug reports, go to https://github.com/lucasrenaudineau/hytelago or to custom-games/Hytale in the Archipelago Discord Server.",
            "",
            "Thanks for using this mod!");

    private WelcomeMessage() {
    }

    public static void register(@Nonnull EventRegistry events) {
        events.registerGlobal(PlayerReadyEvent.class, WelcomeMessage::onPlayerReady);
    }

    private static void onPlayerReady(@Nonnull PlayerReadyEvent event) {
        // The client sends "ready" each time it finishes loading a world, also
        // after going through a portal or into an instance. The counter starts at
        // 0 when the player joins and is kept across worlds, so 0 = just joined.
        if (event.getReadyId() != 0) {
            return;
        }
        Ref<EntityStore> ref = event.getPlayerRef();
        if (!ref.isValid()) {
            return;
        }
        Store<EntityStore> store = ref.getStore();
        store.getExternalData().getWorld().execute(() -> {
            if (!ref.isValid()) {
                return;
            }
            PlayerRef playerRef = store.getComponent(ref, PlayerRef.getComponentType());
            if (playerRef != null) {
                playerRef.sendMessage(Message.raw(TEXT).color(Color.YELLOW));
                // On a dedicated server the connection can survive a rejoin.
                if (!ArchipelagoManager.INSTANCE.isConnected(playerRef)) {
                    EventTitleUtil.showEventTitleToPlayer(
                            playerRef,
                            Message.raw("You are not connected to Archipelago."),
                            Message.raw("(Re)Connect with /arch-connect"),
                            EventTitleStyle.Major);
                }
            }
        });
    }
}
