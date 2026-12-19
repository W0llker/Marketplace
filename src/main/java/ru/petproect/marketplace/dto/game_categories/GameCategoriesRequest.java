package ru.petproect.marketplace.dto.game_categories;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameCategoriesRequest {
    private String nameCategory;
}
