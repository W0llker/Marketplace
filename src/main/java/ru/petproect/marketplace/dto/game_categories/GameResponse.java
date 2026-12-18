package ru.petproect.marketplace.dto.game_categories;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.service.GameCategoriesType;

import java.util.Set;

public class GameResponse {
    private String nameCategory;

    private Set<GameCategoriesTypeResponse> service;
}
