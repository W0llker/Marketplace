package ru.petproect.marketplace.entiry.service;

import java.util.List;

public enum GameCategory {
    DOTA("Dota 2"),
    CS("Counter-Strike 2"),
    WOW("World of Warcraft");

    private final String displayName;

    GameCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public List<ServiceType> getServiceTypes() {
        return ServiceType.byCategory(this);
    }
}
