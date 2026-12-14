package ru.petproect.marketplace.entiry.service;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public enum ServiceType {


    RANKED_MMR(Set.of(GameCategory.DOTA), "Прокачка MMR"),
    CALIBRATION(Set.of(GameCategory.DOTA), "Калибровка"),
    BEHAVIOR_SCORE(Set.of(GameCategory.DOTA), "Behavior Score"),


    PREMIER_RATING(Set.of(GameCategory.CS), "Прокачка Premier"),
    FACEIT_LEVEL(Set.of(GameCategory.CS), "Прокачка FACEIT"),


    MYTHIC_PLUS(Set.of(GameCategory.WOW), "Mythic+"),
    RAID(Set.of(GameCategory.WOW), "Рейд"),
    PVP_RATING(Set.of(GameCategory.WOW), "PvP-рейтинг"),
    LEVELING(Set.of(GameCategory.WOW), "Прокачка уровня"),


    COACHING(Set.of(GameCategory.DOTA, GameCategory.CS, GameCategory.WOW), "Коучинг");

    private final Set<GameCategory> categories;
    private final String displayName;

    ServiceType(Set<GameCategory> categories, String displayName) {
        this.categories = categories;
        this.displayName = displayName;
    }

    public Set<GameCategory> getCategories() {
        return categories;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static List<ServiceType> byCategory(GameCategory category) {
        return Arrays.stream(values())
                .filter(type -> type.getCategories().contains(category))
                .toList();
    }
}
