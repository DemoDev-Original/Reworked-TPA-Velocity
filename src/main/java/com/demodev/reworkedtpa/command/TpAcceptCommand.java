package com.demodev.reworkedtpa.command;

import com.demodev.reworkedtpa.data.RequestStore;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import java.util.UUID;
import net.kyori.adventure.text.Component;

public class TpAcceptCommand implements SimpleCommand {

    private final RequestStore store;

    public TpAcceptCommand(RequestStore store) {
        this.store = store;
    }

    @Override
    public void execute(Invocation invocation) {
        CommandSource source = invocation.source();

        if (!(source instanceof Player player)) {
            source.sendMessage(
                Component.text("Only players can use this command.")
            );
            return;
        }

        UUID sender = store.accept(player.getUniqueId());

        if (sender == null) {
            player.sendMessage(
                Component.text("You have no pending teleport requests.")
            );
            return;
        }

        player.sendMessage(Component.text("Teleport request accepted."));

        // Optional: You would normally teleport here if you store player refs
    }
}
