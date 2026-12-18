package ru.petproect.marketplace.dto.game_categories;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import ru.petproect.marketplace.entiry.service.GameCategories;

public class GameCategoriesTypeRequest {

    private String nameType;

    private String description;

    private GameCategoriesRequest gameCategoriesRequest;
}
