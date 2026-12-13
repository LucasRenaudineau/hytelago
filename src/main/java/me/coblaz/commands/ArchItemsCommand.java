package me.coblaz.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import me.coblaz.achievements.*;
import me.coblaz.listeners.KeybindListener;
import me.coblaz.ui.AchievementListPage;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class ArchItemsCommand extends AbstractPlayerCommand {

    public ArchItemsCommand() {
        super("arch-items", "Opens your item-collection achievements", false);
    }

    @Override
    protected void execute(
            @NonNullDecl CommandContext ctx,
            @NonNullDecl Store<EntityStore> store,
            @NonNullDecl Ref<EntityStore> ref,
            @NonNullDecl PlayerRef playerRef,
            @NonNullDecl World world
    ) {
        open(playerRef, ref, store);
        KeybindListener.hintIfNeverPressed(playerRef, KeybindListener.OPEN_ITEMS);
    }

    /** Opens the items table. Used by /arch-items and by its keybind. */
    public static void open(
            @NonNullDecl PlayerRef playerRef,
            @NonNullDecl Ref<EntityStore> ref,
            @NonNullDecl Store<EntityStore> store
    ) {
        Registries.ITEMS.refreshStatuses(playerRef);
        Player player = store.getComponent(ref, Player.getComponentType());  // ← this was missing
        player.getPageManager().openCustomPage(ref, store,
                new AchievementListPage(playerRef, Registries.ITEMS, true));
    }
}
