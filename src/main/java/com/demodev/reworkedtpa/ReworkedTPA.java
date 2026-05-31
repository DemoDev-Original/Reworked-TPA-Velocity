package com.demodev.reworkedtpa;

import com.demodev.reworkedtpa.command.*;
import com.demodev.reworkedtpa.data.RequestStore;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.proxy.ProxyServer;
import javax.inject.Inject;

public class ReworkedTPA {

    private final ProxyServer server;
    private final RequestStore store;

    @Inject
    public ReworkedTPA(ProxyServer server) {
        this.server = server;
        this.store = new RequestStore();
    }

    @Subscribe
    public void onInit(ProxyInitializeEvent event) {
        server.getCommandManager().register("tpa", new TpaCommand(store));

        server
            .getCommandManager()
            .register("tpaccept", new TpAcceptCommand(store));

        server.getCommandManager().register("tpdeny", new TpDenyCommand(store));
    }
}
