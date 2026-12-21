package ru.petproect.marketplace.dto.game_categories;

import lombok.Data;

@Data
public class CategoriesResponse {
    private Integer id;

    private String name;

    private String description;

    private GameResponse game;
}
