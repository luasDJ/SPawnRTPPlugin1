package com.example.spawnplugin.managers;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class AlertManager {
    private final Set<UUID> disabledAlerts = new HashSet<>();

    public void toggleAlerts(UUID playerUUID) {
        if (disabledAlerts.contains(playerUUID)) {
            disabledAlerts.remove(playerUUID);
        } else {
            disabledAlerts.add(playerUUID);
        }
    }

    public boolean areAlertsEnabled(UUID playerUUID) {
        return !disabledAlerts.contains(playerUUID);
    }
}
