package com.demodev.reworkedtpa.command;

import com.demodev.reworkedtpa.data.RequestStore;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import java.util.Optional;
import java.util.UUID;
import net.kyori.adventure.text.Component;

public class TpaCommand implements SimpleCommand {

    private final RequestStore store;

    public TpaCommand(RequestStore store) {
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

        String[] args = invocation.arguments();

        if (args.length != 1) {
            player.sendMessage(Component.text("Usage: /tpa <player>"));
            return;
        }

        Optional<Player> targetOpt = player.getCurrentServer().flatMap(server ->
            server
                .getServer()
                .getPlayersConnected()
                .stream()
                .filter(p -> p.getUsername().equalsIgnoreCase(args[0]))
                .findFirst()
        );

        if (targetOpt.isEmpty()) {
            player.sendMessage(Component.text("Player not found."));
            return;
        }

        Player target = targetOpt.get();

        store.createRequest(player.getUniqueId(), target.getUniqueId());

        player.sendMessage(
            Component.text("Teleport request sent to " + target.getUsername())
        );
        target.sendMessage(
            Component.text(
                player.getUsername() + " sent you a teleport request."
            )
        );
    }
}
