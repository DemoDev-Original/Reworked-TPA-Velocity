package com.demodev.reworkedtpa.data;

import com.demodev.reworkedtpa.data.TpaRequest;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class RequestStore {

    private final Map<UUID, UUID> requests = new ConcurrentHashMap<>();

    /**
     * sender -> target
     */
    public void createRequest(UUID sender, UUID target) {
        requests.put(sender, target);
    }

    /**
     * Accept request (target accepts sender)
     */
    public UUID accept(UUID target) {
        UUID sender = findSenderByTarget(target);
        if (sender != null) {
            requests.remove(sender);
        }
        return sender;
    }

    /**
     * Deny request
     */
    public UUID deny(UUID target) {
        UUID sender = findSenderByTarget(target);
        if (sender != null) {
            requests.remove(sender);
        }
        return sender;
    }

    public boolean hasRequest(UUID target) {
        return requests.containsValue(target);
    }

    public UUID getSender(UUID target) {
        return findSenderByTarget(target);
    }

    private UUID findSenderByTarget(UUID target) {
        for (Map.Entry<UUID, UUID> entry : requests.entrySet()) {
            if (entry.getValue().equals(target)) {
                return entry.getKey();
            }
        }
        return null;
    }
}
