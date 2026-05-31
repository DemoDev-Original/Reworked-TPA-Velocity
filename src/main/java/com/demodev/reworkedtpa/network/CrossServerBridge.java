package com.demodev.reworkedtpa.network;

import com.demodev.reworkedtpa.data.RequestStore;
import com.demodev.reworkedtpa.data.TpaRequest;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import java.util.Optional;
import java.util.UUID;

public class CrossServerBridge {

    private final ProxyServer server;
    private final RequestStore store;

    public CrossServerBridge(ProxyServer server, RequestStore store) {
        this.server = server;
        this.store = store;
    }

    /**
     * Create a TPA request across servers (or same server)
     */
    public void sendTpa(Player from, Player to) {
        store.createRequest(from.getUniqueId(), to.getUniqueId());
    }

    /**
     * Find a player globally on the proxy
     */
    public Optional<Player> findPlayer(UUID uuid) {
        return server.getPlayer(uuid);
    }

    /**
     * Move a player to another player's server
     */
    public void teleport(Player from, Player to) {
        Optional<Player> target = server.getPlayer(to.getUniqueId());

        if (target.isEmpty()) return;

        target
            .get()
            .createConnectionRequest(
                from
                    .getCurrentServer()
                    .map(s -> s.getServer())
                    .orElse(null)
            )
            .fireAndForget();
    }
}
